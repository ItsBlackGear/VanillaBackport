package com.blackgear.vanillabackport.data.server.tags;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.core.data.tags.ModBlockTags;
import com.blackgear.vanillabackport.core.data.tags.create.CreateBlockTags;
import com.blackgear.vanillabackport.core.data.tags.fabric.FabricBlockTags;
import com.blackgear.vanillabackport.core.data.tags.forge.ForgeBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class BlockTagGenerator extends FabricTagProvider.BlockTagProvider {
    public BlockTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        new BlockItemTagGenerator() {
            @Override
            protected TagHolder tag(TagKey<Block> block, TagKey<Item> item) {
                return new TagHolder(null, BlockTagGenerator.this.getOrCreateTagBuilder(block));
            }
        }.addTags();
        
        this.getOrCreateTagBuilder(BlockTags.FEATURES_CANNOT_REPLACE)
            .add(ModBlocks.TRIAL_SPAWNER.get(), ModBlocks.VAULT.get());
        
        this.getOrCreateTagBuilder(ModBlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS)
            .add(Blocks.BARRIER, Blocks.BEDROCK);
        
        this.getOrCreateTagBuilder(BlockTags.OVERWORLD_NATURAL_LOGS)
            .add(ModBlocks.PALE_OAK_LOG.get())
            .add(ModBlocks.POPLAR_LOG.get());

        this.getOrCreateTagBuilder(BlockTags.ENDERMAN_HOLDABLE)
            .add(ModBlocks.CACTUS_FLOWER.get());

        this.getOrCreateTagBuilder(BlockTags.FLOWER_POTS)
            .add(
                ModBlocks.POTTED_OPEN_EYEBLOSSOM.get(),
                ModBlocks.POTTED_CLOSED_EYEBLOSSOM.get(),
                ModBlocks.POTTED_PALE_OAK_SAPLING.get(),
                ModBlocks.POTTED_POPLAR_SAPLING.get()
            );

        this.getOrCreateTagBuilder(BlockTags.WALL_SIGNS)
            .add(ModBlocks.PALE_OAK_SIGN.getSecond().get())
            .add(ModBlocks.POPLAR_SIGN.getSecond().get());

        this.getOrCreateTagBuilder(BlockTags.WALL_HANGING_SIGNS)
            .add(ModBlocks.PALE_OAK_HANGING_SIGN.getSecond().get())
            .add(ModBlocks.POPLAR_HANGING_SIGN.getSecond().get());

        this.getOrCreateTagBuilder(BlockTags.WALL_POST_OVERRIDE)
            .add(ModBlocks.CACTUS_FLOWER.get())
            .add(ModBlocks.COPPER_TORCH.getFirst().get());

        this.getOrCreateTagBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
            .add(ModBlocks.WILDFLOWERS.get(), ModBlocks.LEAF_LITTER.get());

        this.getOrCreateTagBuilder(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)
            .add(ModBlocks.PALE_MOSS_CARPET.get(), ModBlocks.RESIN_CLUMP.get());

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
            .add(ModBlocks.CREAKING_HEART.get())
            .addTag(ModBlockTags.WOODEN_SHELVES);

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
            .add(
                ModBlocks.PALE_OAK_LEAVES.get(),
                ModBlocks.PALE_MOSS_BLOCK.get(),
                ModBlocks.PALE_MOSS_CARPET.get(),
                ModBlocks.RED_POPLAR_LEAVES.get(),
                ModBlocks.ORANGE_POPLAR_LEAVES.get(),
                ModBlocks.YELLOW_POPLAR_LEAVES.get(),
                ModBlocks.STRAW_BED.get()
            );

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(
                ModBlocks.RESIN_BRICKS.get(),
                ModBlocks.RESIN_BRICK_SLAB.get(),
                ModBlocks.RESIN_BRICK_WALL.get(),
                ModBlocks.RESIN_BRICK_STAIRS.get(),
                ModBlocks.CHISELED_RESIN_BRICKS.get(),
                ModBlocks.CINNABAR.get(),
                ModBlocks.CINNABAR_SLAB.get(),
                ModBlocks.CINNABAR_STAIRS.get(),
                ModBlocks.CINNABAR_WALL.get(),
                ModBlocks.POLISHED_CINNABAR.get(),
                ModBlocks.POLISHED_CINNABAR_SLAB.get(),
                ModBlocks.POLISHED_CINNABAR_STAIRS.get(),
                ModBlocks.POLISHED_CINNABAR_WALL.get(),
                ModBlocks.CINNABAR_BRICKS.get(),
                ModBlocks.CINNABAR_BRICK_SLAB.get(),
                ModBlocks.CINNABAR_BRICK_STAIRS.get(),
                ModBlocks.CINNABAR_BRICK_WALL.get(),
                ModBlocks.CHISELED_CINNABAR.get(),
                ModBlocks.SULFUR.get(),
                ModBlocks.POTENT_SULFUR.get(),
                ModBlocks.SULFUR_SLAB.get(),
                ModBlocks.SULFUR_STAIRS.get(),
                ModBlocks.SULFUR_WALL.get(),
                ModBlocks.POLISHED_SULFUR.get(),
                ModBlocks.POLISHED_SULFUR_SLAB.get(),
                ModBlocks.POLISHED_SULFUR_STAIRS.get(),
                ModBlocks.POLISHED_SULFUR_WALL.get(),
                ModBlocks.SULFUR_BRICKS.get(),
                ModBlocks.SULFUR_BRICK_SLAB.get(),
                ModBlocks.SULFUR_BRICK_STAIRS.get(),
                ModBlocks.SULFUR_BRICK_WALL.get(),
                ModBlocks.CHISELED_SULFUR.get(),
                ModBlocks.COPPER_BULB.get(),
                ModBlocks.EXPOSED_COPPER_BULB.get(),
                ModBlocks.WEATHERED_COPPER_BULB.get(),
                ModBlocks.OXIDIZED_COPPER_BULB.get(),
                ModBlocks.WAXED_COPPER_BULB.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_BULB.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_BULB.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get(),
                ModBlocks.CHISELED_COPPER.get(),
                ModBlocks.EXPOSED_CHISELED_COPPER.get(),
                ModBlocks.WEATHERED_CHISELED_COPPER.get(),
                ModBlocks.OXIDIZED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_EXPOSED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_WEATHERED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_OXIDIZED_CHISELED_COPPER.get(),
                ModBlocks.COPPER_GRATE.get(),
                ModBlocks.EXPOSED_COPPER_GRATE.get(),
                ModBlocks.WEATHERED_COPPER_GRATE.get(),
                ModBlocks.OXIDIZED_COPPER_GRATE.get(),
                ModBlocks.WAXED_COPPER_GRATE.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get(),
                ModBlocks.COPPER_DOOR.get(),
                ModBlocks.EXPOSED_COPPER_DOOR.get(),
                ModBlocks.WEATHERED_COPPER_DOOR.get(),
                ModBlocks.OXIDIZED_COPPER_DOOR.get(),
                ModBlocks.WAXED_COPPER_DOOR.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get(),
                ModBlocks.COPPER_TRAPDOOR.get(),
                ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(),
                ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(),
                ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get(),
                ModBlocks.TUFF_SLAB.get(),
                ModBlocks.TUFF_STAIRS.get(),
                ModBlocks.TUFF_WALL.get(),
                ModBlocks.CHISELED_TUFF.get(),
                ModBlocks.POLISHED_TUFF.get(),
                ModBlocks.POLISHED_TUFF_SLAB.get(),
                ModBlocks.POLISHED_TUFF_STAIRS.get(),
                ModBlocks.POLISHED_TUFF_WALL.get(),
                ModBlocks.TUFF_BRICKS.get(),
                ModBlocks.TUFF_BRICK_SLAB.get(),
                ModBlocks.TUFF_BRICK_STAIRS.get(),
                ModBlocks.TUFF_BRICK_WALL.get(),
                ModBlocks.CHISELED_TUFF_BRICKS.get(),
                ModBlocks.PACKED_ICE_BRICKS.get(),
                ModBlocks.PACKED_ICE_BRICK_SLAB.get(),
                ModBlocks.PACKED_ICE_BRICK_STAIRS.get(),
                ModBlocks.PACKED_ICE_BRICK_WALL.get(),
                ModBlocks.CHISELED_PACKED_ICE.get(),
                ModBlocks.ICE_CRYSTAL.get(),
                ModBlocks.BRITTLE_ICE.get(),
                ModBlocks.CALCITE_PILLAR.get(),
                ModBlocks.CALCITE_SLAB.get(),
                ModBlocks.CALCITE_STAIRS.get(),
                ModBlocks.CALCITE_WALL.get(),
                ModBlocks.POLISHED_CALCITE.get(),
                ModBlocks.POLISHED_CALCITE_SLAB.get(),
                ModBlocks.POLISHED_CALCITE_STAIRS.get(),
                ModBlocks.POLISHED_CALCITE_WALL.get(),
                ModBlocks.POLISHED_CALCITE_BRICKS.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_SLAB.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_WALL.get(),
                ModBlocks.CHISELED_SOULSHALE.get(),
                ModBlocks.CRAFTER.get(),
                ModBlocks.HEAVY_CORE.get()
            )
            .addTag(ModBlockTags.SPELEOTHEMS)
            .addTag(ModBlockTags.COPPER_CHESTS)
            .addTag(ModBlockTags.COPPER_GOLEM_STATUES)
            .addTag(ModBlockTags.LIGHTNING_RODS)
            .addTag(ModBlockTags.LANTERNS)
            .addTag(ModBlockTags.CHAINS)
            .addTag(ModBlockTags.BARS)
            .addTag(ModBlockTags.CONCRETE_SLABS)
            .addTag(ModBlockTags.CONCRETE_STAIRS);
        
        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
            .add(
                ModBlocks.SNOW_BRICKS.get(),
                ModBlocks.SNOW_BRICK_SLAB.get(),
                ModBlocks.SNOW_BRICK_WALL.get(),
                ModBlocks.SNOW_BRICK_STAIRS.get()
            );
        
        this.getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
            .add(
                ModBlocks.COPPER_BULB.get(),
                ModBlocks.EXPOSED_COPPER_BULB.get(),
                ModBlocks.WEATHERED_COPPER_BULB.get(),
                ModBlocks.OXIDIZED_COPPER_BULB.get(),
                ModBlocks.WAXED_COPPER_BULB.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_BULB.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_BULB.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get(),
                ModBlocks.CHISELED_COPPER.get(),
                ModBlocks.EXPOSED_CHISELED_COPPER.get(),
                ModBlocks.WEATHERED_CHISELED_COPPER.get(),
                ModBlocks.OXIDIZED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_EXPOSED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_WEATHERED_CHISELED_COPPER.get(),
                ModBlocks.WAXED_OXIDIZED_CHISELED_COPPER.get(),
                ModBlocks.COPPER_GRATE.get(),
                ModBlocks.EXPOSED_COPPER_GRATE.get(),
                ModBlocks.WEATHERED_COPPER_GRATE.get(),
                ModBlocks.OXIDIZED_COPPER_GRATE.get(),
                ModBlocks.WAXED_COPPER_GRATE.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get(),
                ModBlocks.COPPER_DOOR.get(),
                ModBlocks.EXPOSED_COPPER_DOOR.get(),
                ModBlocks.WEATHERED_COPPER_DOOR.get(),
                ModBlocks.OXIDIZED_COPPER_DOOR.get(),
                ModBlocks.WAXED_COPPER_DOOR.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get(),
                ModBlocks.COPPER_TRAPDOOR.get(),
                ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(),
                ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(),
                ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get(),
                ModBlocks.TUFF_SLAB.get(),
                ModBlocks.TUFF_STAIRS.get(),
                ModBlocks.TUFF_WALL.get(),
                ModBlocks.CHISELED_TUFF.get(),
                ModBlocks.POLISHED_TUFF.get(),
                ModBlocks.POLISHED_TUFF_SLAB.get(),
                ModBlocks.POLISHED_TUFF_STAIRS.get(),
                ModBlocks.POLISHED_TUFF_WALL.get(),
                ModBlocks.TUFF_BRICKS.get(),
                ModBlocks.TUFF_BRICK_SLAB.get(),
                ModBlocks.TUFF_BRICK_STAIRS.get(),
                ModBlocks.TUFF_BRICK_WALL.get(),
                ModBlocks.CHISELED_TUFF_BRICKS.get()
            )
            .addTag(ModBlockTags.COPPER_CHESTS)
            .addTag(ModBlockTags.LIGHTNING_RODS);
        
        this.getOrCreateTagBuilder(BlockTags.REPLACEABLE_BY_TREES)
            .add(
                ModBlocks.PALE_MOSS_CARPET.get(),
                ModBlocks.BUSH.get(),
                ModBlocks.FIREFLY_BUSH.get(),
                ModBlocks.LEAF_LITTER.get(),
                ModBlocks.SHORT_DRY_GRASS.get(),
                ModBlocks.TALL_DRY_GRASS.get(),
                ModBlocks.RED_SHRUB.get(),
                ModBlocks.SHELF_MUSHROOM.get()
            );
        
        this.getOrCreateTagBuilder(ModBlockTags.REQUIRED_FOR_POPLAR_LEAF_AMBIENCE)
            .forceAddTag(BlockTags.OVERWORLD_NATURAL_LOGS);

        this.getOrCreateTagBuilder(BlockTags.SNIFFER_DIGGABLE_BLOCK)
            .add(ModBlocks.PALE_MOSS_BLOCK.get());

        this.getOrCreateTagBuilder(ModBlockTags.HAPPY_GHAST_AVOIDS)
            .add(
                Blocks.SWEET_BERRY_BUSH,
                Blocks.CACTUS,
                Blocks.WITHER_ROSE,
                Blocks.MAGMA_BLOCK,
                Blocks.FIRE
            )
            .forceAddTag(ModBlockTags.SPELEOTHEMS);

        this.getOrCreateTagBuilder(ModBlockTags.TRIGGERS_AMBIENT_DESERT_SAND_BLOCK_SOUNDS)
            .add(Blocks.SAND, Blocks.RED_SAND);

        this.getOrCreateTagBuilder(ModBlockTags.TRIGGERS_AMBIENT_DESERT_DRY_VEGETATION_BLOCK_SOUNDS)
            .forceAddTag(BlockTags.TERRACOTTA)
            .add(Blocks.SAND, Blocks.RED_SAND);

        this.getOrCreateTagBuilder(ModBlockTags.TRIGGERS_AMBIENT_DRIED_GHAST_BLOCK_SOUNDS)
            .add(Blocks.SOUL_SAND, Blocks.SOUL_SOIL);

        this.getOrCreateTagBuilder(ModBlockTags.SPAWN_FALLING_LEAVES)
            .add(
                Blocks.OAK_LEAVES,
                Blocks.BIRCH_LEAVES,
                Blocks.JUNGLE_LEAVES,
                Blocks.ACACIA_LEAVES,
                Blocks.DARK_OAK_LEAVES,
                Blocks.AZALEA_LEAVES,
                Blocks.FLOWERING_AZALEA_LEAVES
            );

        this.getOrCreateTagBuilder(ModBlockTags.SPAWN_FALLING_NEEDLES)
            .add(Blocks.SPRUCE_LEAVES);

        this.getOrCreateTagBuilder(ModBlockTags.ALLOWS_LEAF_LITTER)
            .add(
                Blocks.OAK_LEAVES,
                Blocks.BIRCH_LEAVES,
                Blocks.DARK_OAK_LEAVES
            )
            .add(ModBlocks.RED_POPLAR_LEAVES.get(), ModBlocks.ORANGE_POPLAR_LEAVES.get(), ModBlocks.YELLOW_POPLAR_LEAVES.get());

        this.getOrCreateTagBuilder(ModBlockTags.SUPPORTS_CACTUS)
            .forceAddTag(BlockTags.SAND);

        this.getOrCreateTagBuilder(ModBlockTags.SUPPORT_OVERRIDE_CACTUS_FLOWER)
            .add(Blocks.CACTUS, Blocks.FARMLAND);

        this.getOrCreateTagBuilder(ModBlockTags.CREAKING_HEART_HOLDERS)
            .forceAddTag(ModBlockTags.PALE_OAK_LOGS);

        this.getOrCreateTagBuilder(ModBlockTags.CAMELS_SPAWNABLE_ON)
            .forceAddTag(BlockTags.SAND);

        this.getOrCreateTagBuilder(ModBlockTags.ARMADILLO_SPAWNABLE_ON)
            .forceAddTag(BlockTags.ANIMALS_SPAWNABLE_ON)
            .forceAddTag(BlockTags.TERRACOTTA)
            .add(Blocks.RED_SAND, Blocks.COARSE_DIRT);

        this.getOrCreateTagBuilder(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
            .add(
                ModBlocks.CINNABAR.get(),
                ModBlocks.SULFUR.get(),
                ModBlocks.POTENT_SULFUR.get()
            );

        this.getOrCreateTagBuilder(BlockTags.SCULK_REPLACEABLE)
            .add(
                ModBlocks.CINNABAR.get(),
                ModBlocks.SULFUR.get()
            );

        this.getOrCreateTagBuilder(ModBlockTags.CAUSES_PERIODIC_GEYSER_ERUPTIONS)
            .add(Blocks.MAGMA_BLOCK);

        this.getOrCreateTagBuilder(ModBlockTags.CAUSES_CONTINUOUS_GEYSER_ERUPTIONS)
            .add(Blocks.LAVA);

        this.getOrCreateTagBuilder(ModBlockTags.SPELEOTHEMS)
            .add(
                Blocks.POINTED_DRIPSTONE,
                ModBlocks.SULFUR_SPIKE.get(),
                ModBlocks.ICICLE.get()
            );

        this.getOrCreateTagBuilder(ModBlockTags.SULFUR_SPIKE_REPLACEABLE)
            .add(
                ModBlocks.SULFUR.get(),
                ModBlocks.CINNABAR.get()
            );

        this.getOrCreateTagBuilder(ModBlockTags.SUPPRESSES_BOUNCE)
            .add(Blocks.HONEY_BLOCK);

        this.getOrCreateTagBuilder(ModBlockTags.COPPER_CHESTS).add(
            ModBlocks.COPPER_CHEST.get(),
            ModBlocks.EXPOSED_COPPER_CHEST.get(),
            ModBlocks.WEATHERED_COPPER_CHEST.get(),
            ModBlocks.OXIDIZED_COPPER_CHEST.get(),
            ModBlocks.WAXED_COPPER_CHEST.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get()
        );
        
        this.getOrCreateTagBuilder(ModBlockTags.TRANSPORT_ITEM_SOURCE_BLOCKS)
            .forceAddTag(ModBlockTags.COPPER_CHESTS);
        
        this.getOrCreateTagBuilder(ModBlockTags.TRANSPORT_ITEM_DESTINATION_BLOCKS)
            .add(Blocks.CHEST)
            .add(Blocks.TRAPPED_CHEST)
            .addOptionalTag(ForgeBlockTags.CHESTS)
            .addOptionalTag(FabricBlockTags.CHESTS);

        this.getOrCreateTagBuilder(ModBlockTags.CUSHION_USES_COLLISION_SHAPE)
            .forceAddTag(BlockTags.CAULDRONS)
            .add(Blocks.HOPPER)
            .add(Blocks.COMPOSTER);
        
        this.getOrCreateTagBuilder(ModBlockTags.ICE_SPIKE_REPLACEABLE)
            .forceAddTag(BlockTags.DIRT)
            .add(Blocks.SNOW_BLOCK, Blocks.ICE);
        
        this.getOrCreateTagBuilder(ModBlockTags.LARGE_ICICLE_REPLACEABLE)
            .add(Blocks.CALCITE, Blocks.STONE, Blocks.DEEPSLATE, Blocks.PACKED_ICE);
        
        this.getOrCreateTagBuilder(ModBlockTags.MELTS_ICICLE_ABOVE)
            .add(Blocks.MAGMA_BLOCK);
        
        this.getOrCreateTagBuilder(ModBlockTags.ICE_CAVE_ORE_REPLACEABLES)
            .add(Blocks.CALCITE, Blocks.PACKED_ICE);
        
        this.getOrCreateTagBuilder(ModBlockTags.ICE_CREVASSE_REPLACEABLES)
            .forceAddTag(BlockTags.STONE_ORE_REPLACEABLES)
            .forceAddTag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
            .forceAddTag(ModBlockTags.ICE_CAVE_ORE_REPLACEABLES);
        
        this.getOrCreateTagBuilder(BlockTags.ICE)
            .add(ModBlocks.PACKED_ICE_BRICKS.get(), ModBlocks.CHISELED_PACKED_ICE.get(), ModBlocks.BRITTLE_ICE.get());
        
        this.getOrCreateTagBuilder(ModBlockTags.JUKEBOX_CONTAINERS)
            .addOptionalTag(ForgeBlockTags.CHESTS_WOODEN)
            .addOptionalTag(FabricBlockTags.CHESTS_WOODEN)
            .forceAddTag(ModBlockTags.COPPER_CHESTS);
        
        this.getOrCreateTagBuilder(CreateBlockTags.TREE_ATTACHMENTS)
            .add(ModBlocks.SHELF_MUSHROOM.get(), ModBlocks.PALE_HANGING_MOSS.get());
        
        this.getOrCreateTagBuilder(CreateBlockTags.ROOTS)
            .add(ModBlocks.CREAKING_HEART.get());
    }

    protected DualTagHolder getDualTagBuilder(TagKey<Block> forge, TagKey<Block> fabric) {
        return new DualTagHolder(this.getOrCreateTagBuilder(fabric), this.getOrCreateTagBuilder(forge));
    }

    protected record DualTagHolder(FabricTagProvider<Block>.FabricTagBuilder forge, FabricTagProvider<Block>.FabricTagBuilder fabric) {
        public DualTagHolder add(Block entry) {
            this.forge.add(entry);
            this.fabric.add(entry);
            return this;
        }

        public DualTagHolder add(Block... toAdd) {
            this.forge.add(toAdd);
            this.fabric.add(toAdd);
            return this;
        }

        public DualTagHolder addOptional(ResourceLocation location) {
            this.forge.addOptional(location);
            this.fabric.addOptional(location);
            return this;
        }

        public DualTagHolder addTag(TagKey<Block> tag) {
            this.forge.addTag(tag);
            this.fabric.addTag(tag);
            return this;
        }

        public DualTagHolder addOptionalTag(TagKey<Block> tag) {
            this.forge.addOptionalTag(tag);
            this.fabric.addOptionalTag(tag);
            return this;
        }
    }
}