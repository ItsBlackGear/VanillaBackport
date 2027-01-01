package com.blackgear.vanillabackport.common.integrations.compat.terrablender;

import com.blackgear.platform.common.worldgen.placement.Placement;
import com.blackgear.platform.common.worldgen.placement.parameters.*;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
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
    private static final Climate.Parameter FULL = Climate.Parameter.span(-1.0F, 1.0F);
    
    // Continentalness spans
    private static final Climate.Parameter COAST = Continentalness.COAST.parameter();
    private static final Climate.Parameter NEAR_INLAND = Continentalness.NEAR_INLAND.parameter();
    private static final Climate.Parameter MID_INLAND = Continentalness.MID_INLAND.parameter();
    private static final Climate.Parameter FAR_INLAND = Continentalness.FAR_INLAND.parameter();
    private static final Climate.Parameter COAST_TO_NEAR = Continentalness.span(Continentalness.COAST, Continentalness.NEAR_INLAND);
    private static final Climate.Parameter COAST_TO_FAR = Continentalness.span(Continentalness.COAST, Continentalness.FAR_INLAND);
    private static final Climate.Parameter NEAR_TO_MID = Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.MID_INLAND);
    private static final Climate.Parameter NEAR_TO_FAR = Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.FAR_INLAND);
    private static final Climate.Parameter MID_TO_FAR = Continentalness.span(Continentalness.MID_INLAND, Continentalness.FAR_INLAND);
    
    // Erosion spans
    private static final Climate.Parameter EROSION_1 = Erosion.EROSION_1.parameter();
    private static final Climate.Parameter EROSION_2 = Erosion.EROSION_2.parameter();
    private static final Climate.Parameter EROSION_3 = Erosion.EROSION_3.parameter();
    private static final Climate.Parameter EROSION_4 = Erosion.EROSION_4.parameter();
    private static final Climate.Parameter EROSION_5 = Erosion.EROSION_5.parameter();
    private static final Climate.Parameter EROSION_6 = Erosion.EROSION_6.parameter();
    private static final Climate.Parameter EROSION_0TO1 = Erosion.span(Erosion.EROSION_0, Erosion.EROSION_1);
    private static final Climate.Parameter EROSION_2TO3 = Erosion.span(Erosion.EROSION_2, Erosion.EROSION_3);
    
    public OverworldRegion(ResourceLocation name, RegionType type, int weight) {
        super(name, type, weight);
    }
    
    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();
        
        if (VanillaBackport.COMMON_CONFIG.hasPaleGarden.get()) addPaleGarden(builder);
        if (VanillaBackport.COMMON_CONFIG.hasSulfurCaves.get()) addSulfurCaves(builder);
        if (VanillaBackport.COMMON_CONFIG.hasDappledForest.get()) addDappledForest(builder);
        if (VanillaBackport.COMMON_CONFIG.hasIceCaves.get()) addIceCaves(builder);
        
        if (!builder.build().isEmpty()) {
            builder.build().forEach(mapper);
        }
    }
    
    private static void addDappledForest(VanillaParameterOverlayBuilder event) {
        var biome = ModBiomes.DAPPLED_FOREST;
        var temperature = Temperature.COOL.parameter();
        var humidity = Humidity.ARID.parameter();
        
        addSurface(event, biome, Placement.PEAK_VARIANT, temperature, humidity, COAST_TO_NEAR, EROSION_1, EROSION_2TO3);
        addSurface(event, biome, Placement.PEAK_VARIANT, temperature, humidity, MID_INLAND, EROSION_3);
        addSurface(event, biome, Placement.PEAK_VARIANT, temperature, humidity, COAST_TO_FAR, EROSION_4, EROSION_6);
        
        addSurface(event, biome, Placement.HIGH_SLICE_VARIANT, temperature, humidity, COAST, EROSION_0TO1);
        addSurface(event, biome, Placement.HIGH_SLICE_VARIANT, temperature, humidity, NEAR_INLAND, EROSION_1);
        addSurface(event, biome, Placement.HIGH_SLICE_VARIANT, temperature, humidity, COAST_TO_NEAR, EROSION_2TO3, EROSION_5);
        addSurface(event, biome, Placement.HIGH_SLICE_VARIANT, temperature, humidity, MID_INLAND, EROSION_3);
        addSurface(event, biome, Placement.HIGH_SLICE_VARIANT, temperature, humidity, COAST_TO_FAR, EROSION_4, EROSION_6);
        
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, NEAR_TO_MID, EROSION_1);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, NEAR_INLAND, EROSION_2, EROSION_5);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, MID_INLAND, EROSION_2);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, COAST_TO_NEAR, EROSION_3);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, MID_TO_FAR, EROSION_3);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, COAST_TO_FAR, EROSION_4);
        addSurface(event, biome, Placement.MID_SLICE_VARIANT, temperature, humidity, COAST, EROSION_5, EROSION_6);
        
        addSurface(event, biome, Placement.LOW_SLICE_VARIANT, temperature, humidity, NEAR_INLAND, EROSION_0TO1, EROSION_2TO3, EROSION_5);
        addSurface(event, biome, Placement.LOW_SLICE_VARIANT, temperature, humidity, MID_TO_FAR, EROSION_0TO1, EROSION_2TO3, EROSION_5);
        addSurface(event, biome, Placement.LOW_SLICE_VARIANT, temperature, humidity, NEAR_TO_FAR, EROSION_4);
        addSurface(event, biome, Placement.LOW_SLICE_VARIANT, temperature, humidity, COAST, EROSION_5);
        
        addSurface(event, biome, Placement.VALLEY, temperature, humidity, MID_TO_FAR, EROSION_0TO1);
    }
    
    private static void addPaleGarden(VanillaParameterOverlayBuilder event) {
        var biome = ModBiomes.PALE_GARDEN;
        var temperature = Temperature.NEUTRAL.parameter();
        var humidity = Humidity.HUMID.parameter();
        
        for (Placement placement : new Placement[]{Placement.PEAK, Placement.HIGH_SLICE}) {
            addSurface(event, biome, placement, temperature, humidity, MID_TO_FAR, EROSION_2);
            addSurface(event, biome, placement, temperature, humidity, FAR_INLAND, EROSION_3);
        }
        
        addSurface(event, biome, Placement.MID_SLICE, temperature, humidity, FAR_INLAND, EROSION_1, EROSION_2);
    }
    
    private static void addSulfurCaves(VanillaParameterOverlayBuilder event) {
        event.add(new Climate.ParameterPoint(
            FULL,
            FULL,
            Continentalness.span(Continentalness.COAST, Continentalness.INLAND),
            Erosion.span(Erosion.EROSION_5, Erosion.EROSION_6),
            Depth.UNDERGROUND.parameter(),
            Climate.Parameter.span(-1.1F, -0.85F),
            0L
        ), ModBiomes.SULFUR_CAVES);
    }
    
    private static void addIceCaves(VanillaParameterOverlayBuilder event) {
        event.add(new Climate.ParameterPoint(
            Climate.Parameter.span(-1.0F, -0.8F),
            Climate.Parameter.span(-1.0F, -0.7F),
            Continentalness.span(Continentalness.DEEP_OCEAN, Continentalness.OCEAN),
            FULL,
            Depth.UNDERGROUND.parameter(),
            Climate.Parameter.span(0.5F, 1.1F),
            0L
        ), ModBiomes.ICE_CAVES);
    }
    
    private static void addSurface(
        VanillaParameterOverlayBuilder event,
        ResourceKey<Biome> biome,
        Placement placement,
        Climate.Parameter temperature,
        Climate.Parameter humidity,
        Climate.Parameter continentalness,
        Climate.Parameter... erosions
    ) {
        for (Climate.Parameter erosion : erosions) {
            for (Weirdness weirdness : placement.getWeirdnesses()) {
                event.add(new Climate.ParameterPoint(temperature, humidity, continentalness, erosion, Depth.SURFACE.parameter(), weirdness.parameter(), 0L), biome);
                event.add(new Climate.ParameterPoint(temperature, humidity, continentalness, erosion, Depth.FLOOR.parameter(), weirdness.parameter(), 0L), biome);
            }
        }
    }
}