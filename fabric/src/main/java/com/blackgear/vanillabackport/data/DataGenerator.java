package com.blackgear.vanillabackport.data;

import com.blackgear.vanillabackport.common.level.worldgen.structure.AbandonedCampStructurePools;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.common.registries.entities.ModDamageTypes;
import com.blackgear.vanillabackport.common.registries.worldgen.surface.ModNoises;
import com.blackgear.vanillabackport.common.registries.items.ModTrimMaterials;
import com.blackgear.vanillabackport.common.worldgen.features.*;
import com.blackgear.vanillabackport.common.worldgen.placements.*;
import com.blackgear.vanillabackport.common.worldgen.structures.*;
import com.blackgear.vanillabackport.data.client.LangGenerator;
import com.blackgear.vanillabackport.data.client.ModelGenerator;
import com.blackgear.vanillabackport.data.client.WaypointStyleProvider;
import com.blackgear.vanillabackport.data.server.advancement.AdvancementGenerator;
import com.blackgear.vanillabackport.data.server.builder.*;
import com.blackgear.vanillabackport.data.server.loot.*;
import com.blackgear.vanillabackport.data.server.recipe.RecipeGenerator;
import com.blackgear.vanillabackport.data.server.tags.*;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class DataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        // CLIENT SIDE
        pack.addProvider(ModelGenerator::new);
        pack.addProvider(LangGenerator::new);
        pack.addProvider(WaypointStyleProvider::new);

        // SERVER SIDE
        pack.addProvider(AdvancementGenerator::new);

        pack.addProvider(GiftLootGenerator::new);
        pack.addProvider(BlockLootGenerator::new);
        pack.addProvider(EntityLootGenerator::new);
        pack.addProvider(ChestLootGenerator::new);
        pack.addProvider(EquipmentLootGenerator::new);
        pack.addProvider(ShearingLootGenerator::new);

        pack.addProvider(RecipeGenerator::new);

        pack.addProvider(BiomeTagGenerator::new);
        pack.addProvider(BlockTagGenerator::new);
        pack.addProvider(ItemTagGenerator::new);
        pack.addProvider(EntityTypeTagGenerator::new);
        pack.addProvider(DamageTypeTagGenerator::new);
        pack.addProvider(PaintingVariantTagGenerator::new);
        pack.addProvider(StructureTagGenerator::new);

        pack.addProvider(TrimMaterialGenerator::new);
        pack.addProvider(BiomeGenerator::new);
        pack.addProvider(NoiseGenerator::new);
        pack.addProvider(DamageTypeGenerator::new);
        pack.addProvider(ConfiguredFeatureGenerator::new);
        pack.addProvider(PlacedFeatureGenerator::new);
        pack.addProvider(StructureGenerator::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder builder) {
        builder.add(Registries.TRIM_MATERIAL, ModTrimMaterials.REGISTRIES::bootstrap);
        builder.add(Registries.BIOME, ModBiomes.REGISTRIES::bootstrap);
        builder.add(Registries.NOISE, ModNoises.REGISTRIES::bootstrap);
        builder.add(Registries.DAMAGE_TYPE, ModDamageTypes.REGISTRIES::bootstrap);
        builder.add(Registries.CONFIGURED_FEATURE, TheGardenAwakensFeatures.REGISTRIES::bootstrap);
        builder.add(Registries.CONFIGURED_FEATURE, SpringToLifeFeatures.REGISTRIES::bootstrap);
        builder.add(Registries.CONFIGURED_FEATURE, ChaosCubedFeatures.REGISTRIES::bootstrap);
        builder.add(Registries.CONFIGURED_FEATURE, WildernessBoundFeatures.REGISTRIES::bootstrap);
        builder.add(Registries.CONFIGURED_FEATURE, DeepFreezeFeatures.REGISTRIES::bootstrap);
        builder.add(Registries.PLACED_FEATURE, TheGardenAwakensPlacements.REGISTRIES::bootstrap);
        builder.add(Registries.PLACED_FEATURE, SpringToLifePlacements.REGISTRIES::bootstrap);
        builder.add(Registries.PLACED_FEATURE, ChaosCubedPlacements.REGISTRIES::bootstrap);
        builder.add(Registries.PLACED_FEATURE, WildernessBoundPlacements.REGISTRIES::bootstrap);
        builder.add(Registries.PLACED_FEATURE, DeepFreezePlacements.REGISTRIES::bootstrap);
        builder.add(Registries.STRUCTURE, TrickyTrialsStructures.REGISTRIES::bootstrap);
        builder.add(Registries.STRUCTURE, WildernessBoundStructures.REGISTRIES::bootstrap);
//        builder.add(Registries.STRUCTURE_SET, TrickyTrialsStructureSets.REGISTRIES::bootstrap);
        builder.add(Registries.STRUCTURE_SET, WildernessBoundStructureSets.REGISTRIES::bootstrap);
//        builder.add(Registries.PROCESSOR_LIST, TrickyTrialsProcessorLists.REGISTRIES::bootstrap);
//        builder.add(Registries.TEMPLATE_POOL, TrialChambersStructurePools::bootstrap);
        builder.add(Registries.TEMPLATE_POOL, AbandonedCampStructurePools::bootstrap);
    }
}