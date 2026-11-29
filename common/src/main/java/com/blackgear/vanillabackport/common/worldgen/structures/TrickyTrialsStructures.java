package com.blackgear.vanillabackport.common.worldgen.structures;

import com.blackgear.platform.core.api.registrar.bootstrap.BootstrapRegistrar;
import com.blackgear.vanillabackport.common.level.worldgen.structure.TrialChambersStructurePools;
import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.DimensionPadding;
import com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw.JigsawStructure;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModBiomeTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedRandomList;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSpawnOverride;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrickyTrialsStructures {
    public static final BootstrapRegistrar<Structure> REGISTRIES = BootstrapRegistrar.create(Registries.STRUCTURE, VanillaBackport.NAMESPACE);
    
    public static final ResourceKey<Structure> TRIAL_CHAMBERS = REGISTRIES.register("trial_chambers", context -> {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<StructureTemplatePool> templates = context.lookup(Registries.TEMPLATE_POOL);
        return new JigsawStructure(
            new Structure.StructureSettings(
                biomes.getOrThrow(ModBiomeTags.HAS_TRIAL_CHAMBERS),
                Arrays.stream(MobCategory.values()).collect(Collectors.toMap(c -> c, c -> new StructureSpawnOverride(StructureSpawnOverride.BoundingBoxType.PIECE, WeightedRandomList.create()))),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES,
                TerrainAdjustment.BURY
            ),
            templates.getOrThrow(TrialChambersStructurePools.START),
            Optional.empty(),
            20,
            UniformHeight.of(VerticalAnchor.absolute(-40), VerticalAnchor.absolute(-20)),
            false,
            Optional.empty(),
            new JigsawStructure.MaxDistance(116),
            TrialChambersStructurePools.ALIAS_BINDINGS,
            new DimensionPadding(10)
        );
    });
}