package com.blackgear.vanillabackport.common.worldgen.surface;

import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.worldgen.surface.ModNoises;
import com.blackgear.vanillabackport.common.level.worldgen.surface.SpatialNoiseThresholdConditionSource;
import com.google.common.collect.ImmutableList;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;

public class ModSurfaceRuleData {
    private static volatile SurfaceRules.RuleSource cachedRules;
    
    public static SurfaceRules.RuleSource makeRules() {
        SurfaceRules.RuleSource cached = cachedRules;
        if (cached != null) return cached;
        
        SurfaceRules.RuleSource cinnabar = makeStateRule(ModBlocks.CINNABAR.get());
        SurfaceRules.RuleSource sulfur = makeStateRule(ModBlocks.SULFUR.get());
        SurfaceRules.RuleSource stone = makeStateRule(Blocks.STONE);
        SurfaceRules.RuleSource coarse_dirt = makeStateRule(Blocks.COARSE_DIRT);
        SurfaceRules.RuleSource calcite = makeStateRule(Blocks.CALCITE);
        SurfaceRules.RuleSource packed_ice = makeStateRule(Blocks.PACKED_ICE);
        
        SurfaceRules.RuleSource rules = SurfaceRules.sequence(
            SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.DAPPLED_FOREST),
                SurfaceRules.ifTrue(
                    SurfaceRules.abovePreliminarySurface(),
                    SurfaceRules.ifTrue(SurfaceRules.noiseCondition(ModNoises.SMALL_PATCH, 1.2F), coarse_dirt)
                )
            ),
            SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.SULFUR_CAVES),
                SurfaceRules.sequence(
                    bedrock(),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.SULFUR_CAVE_GRADIENT, -0.4F, -0.1F), cinnabar),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.SULFUR_CAVE_GRADIENT, 0.0F, 0.4F), sulfur),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.SULFUR_CAVE_GRADIENT, 0.4F), cinnabar),
                    SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), stone)
                )
            ),
            SurfaceRules.ifTrue(
                SurfaceRules.isBiome(ModBiomes.ICE_CAVES),
                SurfaceRules.sequence(
                    bedrock(),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.ICE_CAVE_GRADIENT, -0.6F, -0.5F), calcite),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.ICE_CAVE_GRADIENT, -0.5F, 0.2F), packed_ice),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.ICE_CAVE_GRADIENT, 0.2F, 0.3F), calcite),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.ICE_CAVE_GRADIENT, 0.3F, 0.5F), packed_ice),
                    SurfaceRules.ifTrue(noiseCondition3d(ModNoises.ICE_CAVE_GRADIENT, 0.5F, 0.7F), calcite),
                    SurfaceRules.ifTrue(SurfaceRules.abovePreliminarySurface(), stone)
                )
            )
        );
        cachedRules = rules;
        return rules;
    }

    public static SurfaceRules.ConditionSource noiseCondition3d(ResourceKey<NormalNoise.NoiseParameters> noise, double minRange, double maxRange) {
        return new SpatialNoiseThresholdConditionSource(noise, minRange, maxRange);
    }

    public static SurfaceRules.ConditionSource noiseCondition3d(ResourceKey<NormalNoise.NoiseParameters> noise, double minRange) {
        return noiseCondition3d(noise, minRange, Double.MAX_VALUE);
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
    
    private static SurfaceRules.RuleSource bedrock() {
        SurfaceRules.RuleSource bedrock = SurfaceRules.state(Blocks.BEDROCK.defaultBlockState());
        SurfaceRules.ConditionSource bedrockCondition = SurfaceRules.verticalGradient("bedrock", VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(5));
        return SurfaceRules.ifTrue(bedrockCondition, bedrock);
    }
    
    public static SurfaceRules.RuleSource merge(SurfaceRules.RuleSource original, List<SurfaceRules.RuleSource> rules) {
        ImmutableList.Builder<SurfaceRules.RuleSource> builder = ImmutableList.builder();
        builder.addAll(rules);
        builder.add(original);
        return SurfaceRules.sequence(builder.build().toArray(SurfaceRules.RuleSource[]::new));
    }
}