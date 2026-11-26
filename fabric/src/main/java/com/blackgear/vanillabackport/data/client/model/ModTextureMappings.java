package com.blackgear.vanillabackport.data.client.model;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.world.level.block.Block;

import static net.minecraft.data.models.model.TextureMapping.*;

public class ModTextureMappings {
    public static TextureMapping trialSpawner(Block trialSpawnerBlock, String sideSuffix, String topSuffix) {
        return new TextureMapping()
            .put(TextureSlot.SIDE, getBlockTexture(trialSpawnerBlock, sideSuffix))
            .put(TextureSlot.TOP, getBlockTexture(trialSpawnerBlock, topSuffix))
            .put(TextureSlot.BOTTOM, getBlockTexture(trialSpawnerBlock, "_bottom"));
    }
    
    public static TextureMapping side(Block block) {
        return singleSlot(TextureSlot.SIDE, getBlockTexture(block));
    }

    public static TextureMapping driedGhast(String string) {
        return new TextureMapping()
            .put(TextureSlot.PARTICLE, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_north"))
            .put(TextureSlot.BOTTOM, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_bottom"))
            .put(TextureSlot.TOP, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_top"))
            .put(TextureSlot.NORTH, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_north"))
            .put(TextureSlot.SOUTH, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_south"))
            .put(TextureSlot.EAST, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_west"))
            .put(TextureSlot.WEST, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_east"))
            .put(ModTextureSlots.TENTACLES, getBlockTexture(ModBlocks.DRIED_GHAST.get(), string + "_tentacles"));
    }
    
    public static TextureMapping bars(Block block) {
        return new TextureMapping()
            .put(ModTextureSlots.BARS, getBlockTexture(block))
            .put(TextureSlot.EDGE, getBlockTexture(block));
    }
    
    public static TextureMapping vault(Block vaultBlock, String frontSuffix, String sideSuffix, String topSuffix, String bottomSuffix) {
        return new TextureMapping()
            .put(TextureSlot.FRONT, getBlockTexture(vaultBlock, frontSuffix))
            .put(TextureSlot.SIDE, getBlockTexture(vaultBlock, sideSuffix))
            .put(TextureSlot.TOP, getBlockTexture(vaultBlock, topSuffix))
            .put(TextureSlot.BOTTOM, getBlockTexture(vaultBlock, bottomSuffix));
    }
}