package com.blackgear.vanillabackport.data.server.tags;

import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.core.data.tags.ModBiomeTags;
import com.blackgear.vanillabackport.core.data.tags.fabric.FabricBiomeTags;
import com.blackgear.vanillabackport.core.data.tags.forge.ForgeBiomeTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MultiNoiseBiomeSourceParameterList;

import java.util.concurrent.CompletableFuture;

public class BiomeTagGenerator extends FabricTagProvider<Biome> {
    public BiomeTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, Registries.BIOME, provider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.addEntityPlacementTags(provider);
        this.addFeaturePlacementTags(provider);
        this.addStructureTags(provider);
        this.addBiomeConventionalTags(provider);

        this.getOrCreateTagBuilder(BiomeTags.IS_FOREST)
            .add(ModBiomes.PALE_GARDEN)
            .add(ModBiomes.DAPPLED_FOREST);

        this.getOrCreateTagBuilder(BiomeTags.IS_OVERWORLD)
            .add(ModBiomes.PALE_GARDEN)
            .add(ModBiomes.SULFUR_CAVES)
            .add(ModBiomes.DAPPLED_FOREST)
            .add(ModBiomes.ICE_CAVES);

        this.getOrCreateTagBuilder(BiomeTags.HAS_WOODLAND_MANSION)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(BiomeTags.STRONGHOLD_BIASED_TO)
            .add(ModBiomes.PALE_GARDEN)
            .add(ModBiomes.SULFUR_CAVES);
    }

    protected void addEntityPlacementTags(HolderLookup.Provider provider) {
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_COLD_VARIANT_FARM_ANIMALS)
            .add(Biomes.SNOWY_PLAINS)
            .add(Biomes.ICE_SPIKES)
            .add(Biomes.FROZEN_PEAKS)
            .add(Biomes.JAGGED_PEAKS)
            .add(Biomes.SNOWY_SLOPES)
            .add(Biomes.FROZEN_OCEAN)
            .add(Biomes.DEEP_FROZEN_OCEAN)
            .add(Biomes.GROVE)
            .add(Biomes.DEEP_DARK)
            .add(Biomes.FROZEN_RIVER)
            .add(Biomes.SNOWY_TAIGA)
            .add(Biomes.SNOWY_BEACH)
            .add(Biomes.COLD_OCEAN)
            .add(Biomes.DEEP_COLD_OCEAN)
            .add(Biomes.OLD_GROWTH_PINE_TAIGA)
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA)
            .add(Biomes.TAIGA)
            .add(Biomes.WINDSWEPT_FOREST)
            .add(Biomes.WINDSWEPT_GRAVELLY_HILLS)
            .add(Biomes.STONY_PEAKS)
            .add(ModBiomes.DAPPLED_FOREST)
            .add(ModBiomes.ICE_CAVES)
            .forceAddTag(BiomeTags.IS_END)
            .addOptionalTag(ForgeBiomeTags.IS_COLD)
            .addOptionalTag(ForgeBiomeTags.IS_SNOWY)
            .addOptionalTag(FabricBiomeTags.CLIMATE_COLD)
            .addOptionalTag(FabricBiomeTags.SNOWY)
            .addOptionalTag(FabricBiomeTags.ICY);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_WARM_VARIANT_FARM_ANIMALS)
            .add(Biomes.DESERT)
            .add(Biomes.WARM_OCEAN)
            .add(Biomes.MANGROVE_SWAMP)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .forceAddTag(BiomeTags.IS_NETHER)
            .forceAddTag(BiomeTags.IS_SAVANNA)
            .forceAddTag(BiomeTags.IS_JUNGLE)
            .forceAddTag(BiomeTags.IS_BADLANDS)
            .addOptionalTag(ForgeBiomeTags.IS_HOT)
            .addOptionalTag(FabricBiomeTags.CLIMATE_HOT);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_CAMELS)
            .addOptionalTag(FabricBiomeTags.DESERT)
            .addOptionalTag(ForgeBiomeTags.IS_DESERT);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_ZOMBIE_HORSES)
            .add(Biomes.PLAINS)
            .add(Biomes.SNOWY_PLAINS)
            .forceAddTag(BiomeTags.IS_SAVANNA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_NAUTILUS)
            .add(Biomes.COLD_OCEAN)
            .add(Biomes.DEEP_COLD_OCEAN)
            .add(Biomes.FROZEN_OCEAN)
            .add(Biomes.DEEP_FROZEN_OCEAN);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_NAUTILUS_FREQUENTLY)
            .add(Biomes.OCEAN)
            .add(Biomes.DEEP_OCEAN)
            .add(Biomes.LUKEWARM_OCEAN)
            .add(Biomes.DEEP_LUKEWARM_OCEAN)
            .add(Biomes.WARM_OCEAN);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_CORAL_VARIANT_ZOMBIE_NAUTILUS)
            .add(Biomes.WARM_OCEAN);
        
        this.getOrCreateTagBuilder(BiomeTags.SPAWNS_COLD_VARIANT_FROGS)
            .add(ModBiomes.ICE_CAVES);
        
        this.getOrCreateTagBuilder(BiomeTags.SPAWNS_WHITE_RABBITS)
            .add(ModBiomes.ICE_CAVES);
        
        this.getOrCreateTagBuilder(BiomeTags.SPAWNS_SNOW_FOXES)
            .add(ModBiomes.ICE_CAVES);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_COLD_VARIANTS_UNDERGROUND)
            .add(ModBiomes.ICE_CAVES);
        
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_ARMADILLOS_FREQUENTLY)
            .forceAddTag(BiomeTags.IS_SAVANNA)
            .addOptionalTag(FabricBiomeTags.SAVANNA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_ARMADILLOS)
            .forceAddTag(BiomeTags.IS_BADLANDS);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_SPOTTED_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/spotted"))
            .forceAddTag(BiomeTags.IS_SAVANNA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_SNOWY_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/snowy"))
            .add(Biomes.GROVE);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_BLACK_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/black"))
            .add(Biomes.OLD_GROWTH_PINE_TAIGA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_ASHEN_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/ashen"))
            .add(Biomes.SNOWY_TAIGA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_RUSTY_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/rusty"))
            .forceAddTag(BiomeTags.IS_JUNGLE);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_WOOD_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/woods"))
            .add(Biomes.FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_CHESTNUT_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/chestnut"))
            .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_STRIPED_WOLVES)
            .addOptionalTag(new ResourceLocation("has_wolf/striped"))
            .forceAddTag(BiomeTags.IS_BADLANDS);
    }

    protected void addFeaturePlacementTags(HolderLookup.Provider provider) {
        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_BUSHES)
            .forceAddTag(BiomeTags.IS_HILL)
            .forceAddTag(BiomeTags.IS_RIVER)
            .add(Biomes.FOREST)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
            .addOptionalTag(ForgeBiomeTags.IS_PLAINS)
            .addOptionalTag(FabricBiomeTags.PLAINS);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FIREFLY_BUSHES)
            .forceAddTag(BiomeTags.IS_BEACH)
            .forceAddTag(BiomeTags.IS_RIVER)
            .forceAddTag(BiomeTags.IS_TAIGA)
            .forceAddTag(BiomeTags.IS_FOREST)
            .forceAddTag(BiomeTags.IS_OCEAN)
            .forceAddTag(BiomeTags.IS_SAVANNA)
            .forceAddTag(BiomeTags.IS_HILL)
            .forceAddTag(BiomeTags.IS_JUNGLE)
            .forceAddTag(BiomeTags.IS_BADLANDS)
            .addOptionalTag(ForgeBiomeTags.IS_PLAINS)
            .addOptionalTag(FabricBiomeTags.PLAINS)
            .addOptionalTag(ForgeBiomeTags.IS_MUSHROOM)
            .addOptionalTag(FabricBiomeTags.MUSHROOM)
            .add(Biomes.MANGROVE_SWAMP);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FIREFLY_BUSHES_SWAMP)
            .addOptionalTag(ForgeBiomeTags.IS_SWAMP)
            .addOptionalTag(FabricBiomeTags.SWAMP);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_WILDFLOWERS)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
            .addOptionalTag(FabricBiomeTags.BIRCH_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_NOISE_BASED_WILDFLOWERS)
            .add(Biomes.MEADOW);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_DRY_GRASS)
            .addOptionalTag(FabricBiomeTags.DESERT)
            .addOptionalTag(ForgeBiomeTags.IS_DESERT);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_DRY_GRASS_RARELY)
            .forceAddTag(BiomeTags.IS_BADLANDS);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_OAK_TREES)
            .add(Biomes.DARK_FOREST)
            .forceAddTag(BiomeTags.IS_BADLANDS)
            .forceAddTag(BiomeTags.IS_SAVANNA)
            .forceAddTag(BiomeTags.IS_HILL)
            .add(Biomes.FOREST)
            .add(Biomes.FLOWER_FOREST)
            .addOptionalTag(FabricBiomeTags.PLAINS)
            .addOptionalTag(ForgeBiomeTags.IS_PLAINS);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_BIRCH_TREES_RARELY)
            .forceAddTag(BiomeTags.IS_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_BIRCH_TREES)
            .add(Biomes.BIRCH_FOREST)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
            .addOptionalTag(FabricBiomeTags.BIRCH_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_SUPER_BIRCH_TREES)
            .add(Biomes.OLD_GROWTH_BIRCH_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_JUNGLE_TREES)
            .forceAddTag(BiomeTags.IS_JUNGLE);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_SPRUCE_TREES)
            .forceAddTag(BiomeTags.IS_TAIGA);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_FALLEN_SPRUCE_TREES_RARELY)
            .forceAddTag(BiomeTags.IS_HILL);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_LEAF_LITTER_PATCHES)
            .add(Biomes.DARK_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.SPAWNS_LEAF_LITTER)
            .add(
                Biomes.FOREST,
                Biomes.DARK_FOREST,
                Biomes.WOODED_BADLANDS
            )
            .add(ModBiomes.DAPPLED_FOREST);

        this.getOrCreateTagBuilder(ModBiomeTags.HAS_DARK_LEAF_LITTER)
            .add(
                Biomes.DARK_FOREST,
                Biomes.SWAMP,
                Biomes.MANGROVE_SWAMP
            );

        this.getOrCreateTagBuilder(ModBiomeTags.HAS_PALE_LEAF_LITTER)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(ModBiomeTags.HAS_RED_LEAF_LITTER)
            .add(ModBiomes.DAPPLED_FOREST);
    }

    protected void addStructureTags(HolderLookup.Provider provider) {
        this.getOrCreateTagBuilder(BiomeTags.HAS_MINESHAFT)
            .add(ModBiomes.SULFUR_CAVES)
            .add(ModBiomes.ICE_CAVES);

        this.getOrCreateTagBuilder(BiomeTags.HAS_RUINED_PORTAL_STANDARD)
            .add(ModBiomes.SULFUR_CAVES)
            .add(ModBiomes.ICE_CAVES);
        
        MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD.usedBiomes()
            .filter(key -> key != Biomes.DEEP_DARK)
            .forEach(key -> this.getOrCreateTagBuilder(ModBiomeTags.HAS_TRIAL_CHAMBERS).add(key));
        
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_TRIAL_CHAMBERS).add(
            ModBiomes.PALE_GARDEN,
            ModBiomes.SULFUR_CAVES,
            ModBiomes.DAPPLED_FOREST,
            ModBiomes.ICE_CAVES
        );
        
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_BAMBOO_JUNGLE).add(Biomes.BAMBOO_JUNGLE);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_BIRCH_FOREST).add(Biomes.BIRCH_FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_CHERRY_GROVE).add(Biomes.CHERRY_GROVE);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_DAPPLED_FOREST).add(ModBiomes.DAPPLED_FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_FLOWER_FOREST).add(Biomes.FLOWER_FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_FOREST).add(Biomes.FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_MEADOW).add(Biomes.MEADOW);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_OLD_GROWTH_BIRCH_FOREST).add(Biomes.OLD_GROWTH_BIRCH_FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_OLD_GROWTH_PINE_TAIGA).add(Biomes.OLD_GROWTH_PINE_TAIGA);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_OLD_GROWTH_SPRUCE_TAIGA).add(Biomes.OLD_GROWTH_SPRUCE_TAIGA);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_PALE_GARDEN).add(ModBiomes.PALE_GARDEN);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_SAVANNA).add(Biomes.SAVANNA);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_SNOWY_TAIGA).add(Biomes.SNOWY_TAIGA);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_SPARSE_JUNGLE).add(Biomes.SPARSE_JUNGLE);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_SWAMP).add(Biomes.SWAMP);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_TAIGA).add(Biomes.TAIGA);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_WINDSWEPT_FOREST).add(Biomes.WINDSWEPT_FOREST);
        this.getOrCreateTagBuilder(ModBiomeTags.HAS_ABANDONED_CAMP_WOODED_BADLANDS).add(Biomes.WOODED_BADLANDS);
    }

    protected void addBiomeConventionalTags(HolderLookup.Provider provider) {
        this.getOrCreateTagBuilder(ForgeBiomeTags.IS_SPOOKY)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(ForgeBiomeTags.IS_DARK_FOREST)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(ForgeBiomeTags.IS_RARE)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(ForgeBiomeTags.IS_TREE_DECIDUOUS)
            .add(ModBiomes.PALE_GARDEN);

        this.getOrCreateTagBuilder(ForgeBiomeTags.IS_CAVE)
            .add(ModBiomes.SULFUR_CAVES)
            .add(ModBiomes.ICE_CAVES);

        this.getOrCreateTagBuilder(FabricBiomeTags.CAVES)
            .add(ModBiomes.SULFUR_CAVES)
            .add(ModBiomes.ICE_CAVES);
    }
}