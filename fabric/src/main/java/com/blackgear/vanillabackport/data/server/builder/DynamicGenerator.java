package com.blackgear.vanillabackport.data.server.builder;

import com.blackgear.vanillabackport.common.level.worldgen.structure.AbandonedCampStructurePools;
import com.blackgear.vanillabackport.common.registries.enchantment.ModEnchantments;
import com.blackgear.vanillabackport.common.registries.entities.ModDamageTypes;
import com.blackgear.vanillabackport.common.registries.items.ModJukeboxSongs;
import com.blackgear.vanillabackport.common.registries.items.ModPaintingVariants;
import com.blackgear.vanillabackport.common.registries.items.ModTrimMaterials;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.common.registries.worldgen.ModNoises;
import com.blackgear.vanillabackport.common.worldgen.features.*;
import com.blackgear.vanillabackport.common.worldgen.placements.*;
import com.blackgear.vanillabackport.common.worldgen.structures.WildernessBoundStructureSets;
import com.blackgear.vanillabackport.common.worldgen.structures.WildernessBoundStructures;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.concurrent.CompletableFuture;

public class DynamicGenerator extends FabricDynamicRegistryProvider {
    public DynamicGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider provider, Entries entries) {
        // World Generation
        ModBiomes.REGISTRIES.dynamic(provider, entries::add);
        ModNoises.REGISTRIES.dynamic(provider, entries::add);
        
        TheGardenAwakensFeatures.REGISTRIES.dynamic(provider, entries::add);
        TheGardenAwakensPlacements.REGISTRIES.dynamic(provider, entries::add);
        
        SpringToLifeFeatures.REGISTRIES.dynamic(provider, entries::add);
        SpringToLifePlacements.REGISTRIES.dynamic(provider, entries::add);
        
        ChaosCubedFeatures.REGISTRIES.dynamic(provider, entries::add);
        ChaosCubedPlacements.REGISTRIES.dynamic(provider, entries::add);
        
        WildernessBoundFeatures.REGISTRIES.dynamic(provider, entries::add);
        WildernessBoundPlacements.REGISTRIES.dynamic(provider, entries::add);
        
        DeepFreezeFeatures.REGISTRIES.dynamic(provider, entries::add);
        DeepFreezePlacements.REGISTRIES.dynamic(provider, entries::add);
        
        // Structures
        WildernessBoundStructures.REGISTRIES.dynamic(provider, entries::add);
        WildernessBoundStructureSets.REGISTRIES.dynamic(provider, entries::add);
        
        AbandonedCampStructurePools.BIOME_VARIANTS.forEach(structure -> {
            HolderLookup.RegistryLookup<StructureTemplatePool> pools = provider.lookupOrThrow(Registries.TEMPLATE_POOL);
            entries.add(structure.campStructureDirectory(), pools.getOrThrow(structure.campStructureDirectory()).value());
            entries.add(structure.tentStructureDirectory(), pools.getOrThrow(structure.tentStructureDirectory()).value());
        });
        
        // Item Like
        ModPaintingVariants.REGISTRIES.dynamic(provider, entries::add);
        ModTrimMaterials.REGISTRIES.dynamic(provider, entries::add);
        ModJukeboxSongs.REGISTRIES.dynamic(provider, entries::add);
        ModEnchantments.REGISTRIES.dynamic(provider, entries::add);
        
        // Entity
        ModDamageTypes.REGISTRIES.dynamic(provider, entries::add);
    }

    @Override
    public String getName() {
        return "dynamic";
    }
}