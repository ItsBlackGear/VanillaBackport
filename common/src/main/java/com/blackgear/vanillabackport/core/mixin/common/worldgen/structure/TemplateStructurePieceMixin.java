package com.blackgear.vanillabackport.core.mixin.common.worldgen.structure;

import com.blackgear.vanillabackport.common.api.modules.structure.StructureLiquidHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TemplateStructurePiece.class)
public abstract class TemplateStructurePieceMixin {
    @Shadow protected StructurePlaceSettings placeSettings;

    @Inject(method = "postProcess", at = @At("HEAD"))
    private void vb$ignoreLiquids(WorldGenLevel level, StructureManager manager, ChunkGenerator gen, RandomSource random, BoundingBox box, ChunkPos chunkPos, BlockPos pos, CallbackInfo ci) {
        if (((StructureLiquidHandler) manager).vb$shouldIgnoreLiquids()) {
            this.placeSettings.setKeepLiquids(false);
        }
    }
}