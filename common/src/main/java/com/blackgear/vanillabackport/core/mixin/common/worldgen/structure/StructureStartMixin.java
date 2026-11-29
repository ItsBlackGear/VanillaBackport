package com.blackgear.vanillabackport.core.mixin.common.worldgen.structure;

import com.blackgear.vanillabackport.common.api.modules.structure.StructureLiquidHandler;
import com.blackgear.vanillabackport.core.data.tags.ModStructureTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(StructureStart.class)
public abstract class StructureStartMixin {
    @Shadow @Final private Structure structure;

    @Inject(method = "placeInChunk", at = @At("HEAD"))
    private void vb$ignoreLiquids(WorldGenLevel level, StructureManager manager, ChunkGenerator gen, RandomSource random, BoundingBox box, ChunkPos chunkPos, CallbackInfo ci) {
        boolean shouldIgnoreLiquids = level.registryAccess()
            .registryOrThrow(Registries.STRUCTURE)
            .wrapAsHolder(this.structure)
            .is(ModStructureTags.IGNORE_LIQUIDS);

        ((StructureLiquidHandler) manager).vb$ignoreLiquids(shouldIgnoreLiquids);
    }
}