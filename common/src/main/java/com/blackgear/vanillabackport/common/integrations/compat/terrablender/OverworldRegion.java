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

    public static boolean hasEnabledBiomes() {
        return VanillaBackport.COMMON_CONFIG.hasPaleGarden.get()
            || VanillaBackport.COMMON_CONFIG.hasSulfurCaves.get()
            || VanillaBackport.COMMON_CONFIG.hasDappledForest.get();
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        if (!hasEnabledBiomes()) {
            return;
        }

        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();
        boolean hasEntries = false;

        if (VanillaBackport.COMMON_CONFIG.hasPaleGarden.get()) {
            for (Pair<Climate.ParameterPoint, ResourceKey<Biome>> pair : BiomeGeneration.PALE_GARDEN) {
                builder.add(pair.getFirst(), pair.getSecond());
                hasEntries = true;
            }
        }

        if (VanillaBackport.COMMON_CONFIG.hasSulfurCaves.get()) {
            builder.add(BiomeGeneration.SULFUR_CAVES.getFirst(), BiomeGeneration.SULFUR_CAVES.getSecond());
            hasEntries = true;
        }

        if (VanillaBackport.COMMON_CONFIG.hasDappledForest.get()) {
            for (Pair<Climate.ParameterPoint, ResourceKey<Biome>> pair : BiomeGeneration.DAPPLED_FOREST) {
                builder.add(pair.getFirst(), pair.getSecond());
                hasEntries = true;
            }
        }

        if (hasEntries) {
            builder.build().forEach(mapper);
        }
    }
}