package com.blackgear.vanillabackport.core.mixin.common.worldgen;

import com.blackgear.vanillabackport.common.api.modules.structure.BeardifierWrapper;
import com.blackgear.vanillabackport.core.data.tags.ModStructureTags;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.Consumer;

@Mixin(Beardifier.class)
public abstract class BeardifierMixin {
    @WrapOperation(
        method = "forStructuresInChunk",
        at = @At(value = "INVOKE", target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V")
    )
    private static void vb$markEncapsulated(
        List<StructureStart> starts,
        Consumer<StructureStart> consumer,
        Operation<Void> original,
        @Local(argsOnly = true) StructureManager manager,
        @Local(ordinal = 0) ObjectList<Beardifier.Rigid> rigids
    ) {
        Registry<Structure> registry = manager.registryAccess().registryOrThrow(Registries.STRUCTURE);
        
        original.call(starts, (Consumer<StructureStart>) start -> {
            int before = rigids.size();
            consumer.accept(start);
            
            Structure structure = start.getStructure();
            if (structure.terrainAdaptation() == TerrainAdjustment.BURY && registry.wrapAsHolder(structure).is(ModStructureTags.ENCAPSULATED)) {
                rigids.subList(before, rigids.size()).replaceAll(rigid -> new Beardifier.Rigid(new BeardifierWrapper(rigid.box()), rigid.terrainAdjustment(), rigid.groundLevelDelta()));
            }
        });
    }
    
    @WrapOperation(
        method = "compute",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/levelgen/Beardifier;getBuryContribution(III)D"),
        require = 1
    )
    private double vb$compute(
        int x,
        int y,
        int z,
        Operation<Double> original,
        @Local(argsOnly = true) DensityFunction.FunctionContext context,
        @Local Beardifier.Rigid rigid
    ) {
        if (!(rigid.box() instanceof BeardifierWrapper box)) return original.call(x, y, z);
        
        int blockY = context.blockY();
        int yOffset = Math.max(0, Math.max(box.minY() - blockY, blockY - box.maxY()));
        return Mth.clampedMap(Mth.length(x / 2.0, yOffset / 2.0, z / 2.0), 0.0, 6.0, 1.0, 0.0) * 0.8;
    }
}