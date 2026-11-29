package com.blackgear.vanillabackport.common.worldgen.structures;

import com.blackgear.platform.core.api.registrar.bootstrap.BootstrapRegistrar;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

import java.util.List;

public class TrickyTrialsStructureSets {
    public static final BootstrapRegistrar<StructureSet> REGISTRIES = BootstrapRegistrar.create(Registries.STRUCTURE_SET, VanillaBackport.NAMESPACE);
    
    public static final ResourceKey<StructureSet> TRIAL_CHAMBERS = REGISTRIES.register("trial_chambers", context -> {
        HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        return new StructureSet(
            structures.getOrThrow(TrickyTrialsStructures.TRIAL_CHAMBERS),
            new RandomSpreadStructurePlacement(32, 12, RandomSpreadType.LINEAR, 94251327)
        );
    });
}