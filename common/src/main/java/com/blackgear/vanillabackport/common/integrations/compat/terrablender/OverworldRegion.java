package com.blackgear.vanillabackport.common.integrations.compat.terrablender;

import com.blackgear.vanillabackport.common.integrations.worldgen.BiomeGeneration;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class OverworldRegion extends Region {
    public OverworldRegion(ResourceLocation name, RegionType type, int weight) {
        super(name, type, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        boolean hasPaleGarden = VanillaBackport.COMMON_CONFIG.hasPaleGarden.get();
        boolean hasSulfurCaves = VanillaBackport.COMMON_CONFIG.hasSulfurCaves.get();
        boolean hasDappledForest = VanillaBackport.COMMON_CONFIG.hasDappledForest.get();

        if (hasPaleGarden)
            BiomeGeneration.PALE_GARDEN.forEach(pair -> builder.add(pair.getFirst(), pair.getSecond()));

        if (hasSulfurCaves)
            builder.add(BiomeGeneration.SULFUR_CAVES.getFirst(), BiomeGeneration.SULFUR_CAVES.getSecond());

        if (hasDappledForest)
            BiomeGeneration.DAPPLED_FOREST.forEach(pair -> builder.add(pair.getFirst(), pair.getSecond()));

        // VanillaParameterOverlayBuilder.build() throws "Need at least one entry to permute!"
        // when no biomes have been added (e.g. pale_garden = false with the other region
        // biomes also disabled). TerraBlender filters out regions that add no biomes, so
        // simply don't build when the region would be empty.
        if (hasPaleGarden || hasSulfurCaves || hasDappledForest)
            builder.build().forEach(mapper);
    }
}