package com.blackgear.vanillabackport.common.integrations.worldgen;

import com.blackgear.platform.common.worldgen.placement.BiomePlacement;
import com.blackgear.platform.common.worldgen.placement.Placement;
import com.blackgear.platform.common.worldgen.placement.parameters.Continentalness;
import com.blackgear.platform.common.worldgen.placement.parameters.Erosion;
import com.blackgear.platform.common.worldgen.placement.parameters.Humidity;
import com.blackgear.platform.common.worldgen.placement.parameters.Temperature;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.core.VanillaBackport;

import java.util.function.BooleanSupplier;

import static net.minecraft.world.level.biome.Climate.*;

public class BiomeGeneration {
    // Continentalness
    private static final Parameter COAST = Continentalness.COAST.parameter();
    private static final Parameter NEAR_INLAND = Continentalness.NEAR_INLAND.parameter();
    private static final Parameter MID_INLAND = Continentalness.MID_INLAND.parameter();
    private static final Parameter FAR_INLAND = Continentalness.FAR_INLAND.parameter();
    private static final Parameter COAST_TO_NEAR = Continentalness.span(Continentalness.COAST, Continentalness.NEAR_INLAND);
    private static final Parameter COAST_TO_FAR = Continentalness.span(Continentalness.COAST, Continentalness.FAR_INLAND);
    private static final Parameter NEAR_TO_MID = Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.MID_INLAND);
    private static final Parameter NEAR_TO_FAR = Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.FAR_INLAND);
    private static final Parameter MID_TO_FAR = Continentalness.span(Continentalness.MID_INLAND, Continentalness.FAR_INLAND);
    
    // Erosion
    private static final Parameter EROSION_1 = Erosion.EROSION_1.parameter();
    private static final Parameter EROSION_2 = Erosion.EROSION_2.parameter();
    private static final Parameter EROSION_3 = Erosion.EROSION_3.parameter();
    private static final Parameter EROSION_4 = Erosion.EROSION_4.parameter();
    private static final Parameter EROSION_5 = Erosion.EROSION_5.parameter();
    private static final Parameter EROSION_6 = Erosion.EROSION_6.parameter();
    private static final Parameter EROSION_0TO1 = Erosion.span(Erosion.EROSION_0, Erosion.EROSION_1);
    private static final Parameter EROSION_2TO3 = Erosion.span(Erosion.EROSION_2, Erosion.EROSION_3);
    
    //TODO: probably redesign the parameters on platform...
    
    public static void bootstrap(BiomePlacement.Event event) {
        ifEnabled(VanillaBackport.COMMON_CONFIG.hasPaleGarden::get, () -> addPaleGarden(event));
        ifEnabled(VanillaBackport.COMMON_CONFIG.hasSulfurCaves::get, () -> addSulfurCaves(event));
        ifEnabled(VanillaBackport.COMMON_CONFIG.hasDappledForest::get, () -> addDappledForest(event));
        ifEnabled(VanillaBackport.COMMON_CONFIG.hasIceCaves::get, () -> addIceCaves(event));
    }
    
    private static void ifEnabled(BooleanSupplier condition, Runnable action) {
        if (condition.getAsBoolean()) action.run();
    }
    
    private static void addDappledForest(BiomePlacement.Event event) {
        BiomePlacementBuilder builder = new BiomePlacementBuilder(event, ModBiomes.DAPPLED_FOREST).set(Temperature.COOL).set(Humidity.ARID);
        
        builder.placement(Placement.PEAK_VARIANT)
            .add(COAST_TO_NEAR, EROSION_1, EROSION_2TO3)
            .add(MID_INLAND, EROSION_3)
            .add(COAST_TO_FAR, EROSION_4, EROSION_6);
        
        builder.placement(Placement.HIGH_SLICE_VARIANT)
            .add(COAST, EROSION_0TO1)
            .add(NEAR_INLAND, EROSION_1)
            .add(COAST_TO_NEAR, EROSION_2TO3, EROSION_5)
            .add(MID_INLAND, EROSION_3)
            .add(COAST_TO_FAR, EROSION_4, EROSION_6);
        
        builder.placement(Placement.MID_SLICE_VARIANT)
            .add(NEAR_TO_MID, EROSION_1)
            .add(NEAR_INLAND, EROSION_2, EROSION_5)
            .add(MID_INLAND, EROSION_2)
            .add(COAST_TO_NEAR, EROSION_3)
            .add(MID_TO_FAR, EROSION_3)
            .add(COAST_TO_FAR, EROSION_4)
            .add(COAST, EROSION_5, EROSION_6);
        
        builder.placement(Placement.LOW_SLICE_VARIANT)
            .add(NEAR_INLAND, EROSION_0TO1, EROSION_2TO3, EROSION_5)
            .add(MID_TO_FAR, EROSION_0TO1, EROSION_2TO3, EROSION_5)
            .add(NEAR_TO_FAR, EROSION_4)
            .add(COAST, EROSION_5);
        
        builder.placement(Placement.VALLEY)
            .add(MID_TO_FAR, EROSION_0TO1);
    }
    
    private static void addPaleGarden(BiomePlacement.Event event) {
        BiomePlacementBuilder builder = new BiomePlacementBuilder(event, ModBiomes.PALE_GARDEN).set(Temperature.NEUTRAL).set(Humidity.HUMID);
        
        for (Placement placement : new Placement[]{Placement.PEAK, Placement.HIGH_SLICE}) {
            builder.placement(placement)
                .add(MID_TO_FAR, EROSION_2)
                .add(FAR_INLAND, EROSION_3);
        }
        
        builder.placement(Placement.MID_SLICE)
            .add(FAR_INLAND, EROSION_1, EROSION_2);
    }
    
    private static void addSulfurCaves(BiomePlacement.Event event) {
        event.addUndergroundBiome(
            Temperature.FULL_RANGE.parameter(),
            Humidity.FULL_RANGE.parameter(),
            Continentalness.span(Continentalness.COAST, Continentalness.INLAND),
            Erosion.span(Erosion.EROSION_5, Erosion.EROSION_6),
            Parameter.span(-1.1F, -0.85F),
            0.0F,
            ModBiomes.SULFUR_CAVES
        );
    }
    
    private static void addIceCaves(BiomePlacement.Event event) {
        event.addUndergroundBiome(
            Parameter.span(-1.0F, -0.8F),
            Parameter.span(-1.0F, -0.7F),
            Continentalness.span(Continentalness.DEEP_OCEAN, Continentalness.OCEAN),
            Erosion.FULL_RANGE.parameter(),
            Parameter.span(0.5F, 1.1F),
            0.0F,
            ModBiomes.ICE_CAVES
        );
    }
}