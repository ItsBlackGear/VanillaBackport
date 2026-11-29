package com.blackgear.vanillabackport.common.worldgen.structures;

import com.blackgear.platform.core.api.registrar.bootstrap.BootstrapRegistrar;
import com.blackgear.vanillabackport.common.level.blocks.CopperBulbBlock;
import com.blackgear.vanillabackport.common.level.worldgen.structure.TrialChambersStructurePools;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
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
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.minecraft.world.level.levelgen.structure.templatesystem.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrickyTrialsProcessorLists {
    public static final BootstrapRegistrar<StructureProcessorList> REGISTRIES = BootstrapRegistrar.create(Registries.PROCESSOR_LIST, VanillaBackport.NAMESPACE);
    
    public static final ResourceKey<StructureProcessorList> TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION = REGISTRIES.register("trial_chambers_copper_bulb_degradation", context -> {
        return new StructureProcessorList(List.of(
            new RuleProcessor(
                List.of(
                    new ProcessorRule(
                        new RandomBlockMatchTest(ModBlocks.WAXED_COPPER_BULB.get(), 0.1F),
                        AlwaysTrueTest.INSTANCE,
                        ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get().defaultBlockState().setValue(CopperBulbBlock.LIT, true)
                    ),
                    new ProcessorRule(
                        new RandomBlockMatchTest(ModBlocks.WAXED_COPPER_BULB.get(), 0.33333334F),
                        AlwaysTrueTest.INSTANCE,
                        ModBlocks.WAXED_WEATHERED_COPPER_BULB.get().defaultBlockState().setValue(CopperBulbBlock.LIT, true)
                    ),
                    new ProcessorRule(
                        new RandomBlockMatchTest(ModBlocks.WAXED_COPPER_BULB.get(), 0.5F),
                        AlwaysTrueTest.INSTANCE,
                        ModBlocks.WAXED_EXPOSED_COPPER_BULB.get().defaultBlockState().setValue(CopperBulbBlock.LIT, true)
                    )
                )
            ),
            new ProtectedBlockProcessor(BlockTags.FEATURES_CANNOT_REPLACE)
        ));
    });
}