package com.blackgear.vanillabackport.data.server.tags;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.core.data.tags.ModBlockTags;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import com.blackgear.vanillabackport.core.data.tags.fabric.FabricBlockTags;
import com.blackgear.vanillabackport.core.data.tags.fabric.FabricItemTags;
import com.blackgear.vanillabackport.core.data.tags.forge.ForgeBlockTags;
import com.blackgear.vanillabackport.core.data.tags.forge.ForgeItemTags;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Collection;
import java.util.function.Supplier;

public abstract class BlockItemTagGenerator {
    protected void addTags() {
        this.handleConventionalTags();

        this.tag(BlockTags.PLANKS, ItemTags.PLANKS)
            .add(ModBlocks.PALE_OAK_PLANKS.get())
            .add(ModBlocks.POPLAR_PLANKS.get());

        this.tag(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS)
            .add(ModBlocks.PALE_OAK_BUTTON.get())
            .add(ModBlocks.POPLAR_BUTTON.get());

        this.tag(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS)
            .add(ModBlocks.PALE_OAK_DOOR.get())
            .add(ModBlocks.POPLAR_DOOR.get());

        this.tag(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS)
            .add(ModBlocks.PALE_OAK_STAIRS.get())
            .add(ModBlocks.POPLAR_STAIRS.get());

        this.tag(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS)
            .add(ModBlocks.PALE_OAK_SLAB.get())
            .add(ModBlocks.POPLAR_SLAB.get());

        this.tag(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES)
            .add(ModBlocks.PALE_OAK_FENCE.get())
            .add(ModBlocks.POPLAR_FENCE.get());

        this.tag(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES)
            .add(ModBlocks.PALE_OAK_FENCE_GATE.get())
            .add(ModBlocks.POPLAR_FENCE_GATE.get());

        this.tag(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES)
            .add(ModBlocks.PALE_OAK_PRESSURE_PLATE.get())
            .add(ModBlocks.POPLAR_PRESSURE_PLATE.get());

        this.tag(BlockTags.SAPLINGS, ItemTags.SAPLINGS)
            .add(ModBlocks.PALE_OAK_SAPLING.get())
            .add(ModBlocks.POPLAR_SAPLING.get());

        this.tag(ModBlockTags.PALE_OAK_LOGS, ModItemTags.PALE_OAK_LOGS)
            .add(ModBlocks.PALE_OAK_LOG.get(), ModBlocks.PALE_OAK_WOOD.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get(), ModBlocks.STRIPPED_PALE_OAK_WOOD.get());
            
        this.tag(ModBlockTags.POPLAR_LOGS, ModItemTags.POPLAR_LOGS)
            .add(ModBlocks.POPLAR_LOG.get(), ModBlocks.POPLAR_WOOD.get(), ModBlocks.STRIPPED_POPLAR_LOG.get(), ModBlocks.STRIPPED_POPLAR_WOOD.get());

        this.tag(BlockTags.LOGS_THAT_BURN, ItemTags.LOGS_THAT_BURN)
            .addTag(ModBlockTags.PALE_OAK_LOGS)
            .addTag(ModBlockTags.POPLAR_LOGS);

        this.tag(BlockTags.SLABS, ItemTags.SLABS)
            .add(
                ModBlocks.RESIN_BRICK_SLAB.get(),
                ModBlocks.CINNABAR_SLAB.get(),
                ModBlocks.POLISHED_CINNABAR_SLAB.get(),
                ModBlocks.CINNABAR_BRICK_SLAB.get(),
                ModBlocks.SULFUR_SLAB.get(),
                ModBlocks.POLISHED_SULFUR_SLAB.get(),
                ModBlocks.SULFUR_BRICK_SLAB.get(),
                ModBlocks.TUFF_SLAB.get(),
                ModBlocks.POLISHED_TUFF_SLAB.get(),
                ModBlocks.TUFF_BRICK_SLAB.get(),
                ModBlocks.PACKED_ICE_BRICK_SLAB.get(),
                ModBlocks.SNOW_BRICK_SLAB.get(),
                ModBlocks.CALCITE_SLAB.get(),
                ModBlocks.POLISHED_CALCITE_SLAB.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_SLAB.get()
            )
            .addTag(ModBlockTags.WOOL_SLABS);

        this.tag(BlockTags.WALLS, ItemTags.WALLS)
            .add(
                ModBlocks.RESIN_BRICK_WALL.get(),
                ModBlocks.CINNABAR_WALL.get(),
                ModBlocks.POLISHED_CINNABAR_WALL.get(),
                ModBlocks.CINNABAR_BRICK_WALL.get(),
                ModBlocks.SULFUR_WALL.get(),
                ModBlocks.POLISHED_SULFUR_WALL.get(),
                ModBlocks.SULFUR_BRICK_WALL.get(),
                ModBlocks.TUFF_WALL.get(),
                ModBlocks.POLISHED_TUFF_WALL.get(),
                ModBlocks.TUFF_BRICK_WALL.get(),
                ModBlocks.PACKED_ICE_BRICK_WALL.get(),
                ModBlocks.SNOW_BRICK_WALL.get(),
                ModBlocks.CALCITE_WALL.get(),
                ModBlocks.POLISHED_CALCITE_WALL.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_WALL.get()
            );

        this.tag(BlockTags.STAIRS, ItemTags.STAIRS)
            .add(
                ModBlocks.RESIN_BRICK_STAIRS.get(),
                ModBlocks.CINNABAR_STAIRS.get(),
                ModBlocks.POLISHED_CINNABAR_STAIRS.get(),
                ModBlocks.CINNABAR_BRICK_STAIRS.get(),
                ModBlocks.SULFUR_STAIRS.get(),
                ModBlocks.POLISHED_SULFUR_STAIRS.get(),
                ModBlocks.SULFUR_BRICK_STAIRS.get(),
                ModBlocks.TUFF_STAIRS.get(),
                ModBlocks.POLISHED_TUFF_STAIRS.get(),
                ModBlocks.TUFF_BRICK_STAIRS.get(),
                ModBlocks.PACKED_ICE_BRICK_STAIRS.get(),
                ModBlocks.SNOW_BRICK_STAIRS.get(),
                ModBlocks.CALCITE_STAIRS.get(),
                ModBlocks.POLISHED_CALCITE_STAIRS.get(),
                ModBlocks.POLISHED_CALCITE_BRICK_STAIRS.get()
            )
            .addTag(ModBlockTags.WOOL_STAIRS);

        this.tag(BlockTags.LEAVES, ItemTags.LEAVES)
            .add(ModBlocks.PALE_OAK_LEAVES.get())
            .add(ModBlocks.RED_POPLAR_LEAVES.get())
            .add(ModBlocks.ORANGE_POPLAR_LEAVES.get())
            .add(ModBlocks.YELLOW_POPLAR_LEAVES.get());

        this.tag(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS)
            .add(ModBlocks.PALE_OAK_TRAPDOOR.get())
            .add(ModBlocks.POPLAR_TRAPDOOR.get());

        this.tag(BlockTags.SMALL_FLOWERS, ItemTags.SMALL_FLOWERS)
            .add(ModBlocks.OPEN_EYEBLOSSOM.get(), ModBlocks.CLOSED_EYEBLOSSOM.get(), ModBlocks.GOLDEN_DANDELION.get());

        this.tag(BlockTags.FLOWERS, ItemTags.FLOWERS)
            .add(ModBlocks.WILDFLOWERS.get(), ModBlocks.CACTUS_FLOWER.get());

        this.tag(BlockTags.DIRT, ItemTags.DIRT)
            .add(ModBlocks.PALE_MOSS_BLOCK.get());

        this.tag(BlockTags.STANDING_SIGNS, ItemTags.SIGNS)
            .add(ModBlocks.PALE_OAK_SIGN.getFirst().get())
            .add(ModBlocks.POPLAR_SIGN.getFirst().get());

        this.tag(BlockTags.CEILING_HANGING_SIGNS, ItemTags.HANGING_SIGNS)
            .add(ModBlocks.PALE_OAK_HANGING_SIGN.getFirst().get())
            .add(ModBlocks.POPLAR_HANGING_SIGN.getFirst().get());
        
        this.tag(BlockTags.DOORS, ItemTags.DOORS).add(
            ModBlocks.COPPER_DOOR.get(),
            ModBlocks.EXPOSED_COPPER_DOOR.get(),
            ModBlocks.WEATHERED_COPPER_DOOR.get(),
            ModBlocks.OXIDIZED_COPPER_DOOR.get(),
            ModBlocks.WAXED_COPPER_DOOR.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get());
        
        this.tag(BlockTags.TRAPDOORS, ItemTags.TRAPDOORS).add(
            ModBlocks.COPPER_TRAPDOOR.get(),
            ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(),
            ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(),
            ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get(),
            ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get());
        
        
        this.tag(ModBlockTags.COPPER, ModItemTags.COPPER) //TODO: check for conventional tag
            .add(Blocks.COPPER_BLOCK)
            .add(Blocks.EXPOSED_COPPER)
            .add(Blocks.WEATHERED_COPPER)
            .add(Blocks.OXIDIZED_COPPER)
            .add(Blocks.WAXED_COPPER_BLOCK)
            .add(Blocks.WAXED_EXPOSED_COPPER)
            .add(Blocks.WAXED_WEATHERED_COPPER)
            .add(Blocks.WAXED_OXIDIZED_COPPER);
        
        this.tag(ModBlockTags.COPPER_GOLEM_STATUES, ModItemTags.COPPER_GOLEM_STATUES)
            .add(ModBlocks.COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.WAXED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get())
            .add(ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        this.tag(ModBlockTags.LANTERNS, ModItemTags.LANTERNS)
            .add(Blocks.LANTERN, Blocks.SOUL_LANTERN)
            .addAll(ModBlocks.COPPER_LANTERN.asList().stream().map(Supplier::get).toList());
        
        this.tag(ModBlockTags.BARS, ModItemTags.BARS)
            .add(Blocks.IRON_BARS)
            .addAll(ModBlocks.COPPER_BARS.asList().stream().map(Supplier::get).toList());
        
        this.tag(ModBlockTags.CHAINS, ModItemTags.CHAINS)
            .add(Blocks.CHAIN)
            .addAll(ModBlocks.COPPER_CHAIN.asList().stream().map(Supplier::get).toList());
        
        this.tag(ModBlockTags.LIGHTNING_RODS, ModItemTags.LIGHTNING_RODS)
            .add(Blocks.LIGHTNING_ROD)
            .add(ModBlocks.EXPOSED_LIGHTNING_ROD.get())
            .add(ModBlocks.WEATHERED_LIGHTNING_ROD.get())
            .add(ModBlocks.OXIDIZED_LIGHTNING_ROD.get())
            .add(ModBlocks.WAXED_LIGHTNING_ROD.get())
            .add(ModBlocks.WAXED_EXPOSED_LIGHTNING_ROD.get())
            .add(ModBlocks.WAXED_WEATHERED_LIGHTNING_ROD.get())
            .add(ModBlocks.WAXED_OXIDIZED_LIGHTNING_ROD.get());

        this.tag(ModBlockTags.COPPER_CHESTS, ModItemTags.COPPER_CHESTS)
            .add(
                ModBlocks.COPPER_CHEST.get(),
                ModBlocks.EXPOSED_COPPER_CHEST.get(),
                ModBlocks.WEATHERED_COPPER_CHEST.get(),
                ModBlocks.OXIDIZED_COPPER_CHEST.get(),
                ModBlocks.WAXED_COPPER_CHEST.get(),
                ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get(),
                ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get(),
                ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get()
            );

        this.tag(ModBlockTags.WOODEN_SHELVES, ModItemTags.WOODEN_SHELVES)
            .add(ModBlocks.ACACIA_SHELF.get())
            .add(ModBlocks.BAMBOO_SHELF.get())
            .add(ModBlocks.BIRCH_SHELF.get())
            .add(ModBlocks.CHERRY_SHELF.get())
            .add(ModBlocks.CRIMSON_SHELF.get())
            .add(ModBlocks.DARK_OAK_SHELF.get())
            .add(ModBlocks.JUNGLE_SHELF.get())
            .add(ModBlocks.MANGROVE_SHELF.get())
            .add(ModBlocks.OAK_SHELF.get())
            .add(ModBlocks.PALE_OAK_SHELF.get())
            .add(ModBlocks.SPRUCE_SHELF.get())
            .add(ModBlocks.WARPED_SHELF.get())
            .add(ModBlocks.POPLAR_SHELF.get());
        
        this.tag(ModBlockTags.WOOL_STAIRS, ModItemTags.WOOL_STAIRS)
            .add(
                ModBlocks.BLACK_WOOL_STAIRS.get(),
                ModBlocks.BLUE_WOOL_STAIRS.get(),
                ModBlocks.BROWN_WOOL_STAIRS.get(),
                ModBlocks.CYAN_WOOL_STAIRS.get(),
                ModBlocks.GRAY_WOOL_STAIRS.get(),
                ModBlocks.GREEN_WOOL_STAIRS.get(),
                ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get(),
                ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get(),
                ModBlocks.LIME_WOOL_STAIRS.get(),
                ModBlocks.MAGENTA_WOOL_STAIRS.get(),
                ModBlocks.ORANGE_WOOL_STAIRS.get(),
                ModBlocks.PINK_WOOL_STAIRS.get(),
                ModBlocks.PURPLE_WOOL_STAIRS.get(),
                ModBlocks.RED_WOOL_STAIRS.get(),
                ModBlocks.YELLOW_WOOL_STAIRS.get(),
                ModBlocks.WHITE_WOOL_STAIRS.get()
            );
        
        this.tag(ModBlockTags.WOOL_SLABS, ModItemTags.WOOL_SLABS)
            .add(
                ModBlocks.BLACK_WOOL_SLAB.get(),
                ModBlocks.BLUE_WOOL_SLAB.get(),
                ModBlocks.BROWN_WOOL_SLAB.get(),
                ModBlocks.CYAN_WOOL_SLAB.get(),
                ModBlocks.GRAY_WOOL_SLAB.get(),
                ModBlocks.GREEN_WOOL_SLAB.get(),
                ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(),
                ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(),
                ModBlocks.LIME_WOOL_SLAB.get(),
                ModBlocks.MAGENTA_WOOL_SLAB.get(),
                ModBlocks.ORANGE_WOOL_SLAB.get(),
                ModBlocks.PINK_WOOL_SLAB.get(),
                ModBlocks.PURPLE_WOOL_SLAB.get(),
                ModBlocks.RED_WOOL_SLAB.get(),
                ModBlocks.YELLOW_WOOL_SLAB.get(),
                ModBlocks.WHITE_WOOL_SLAB.get()
            );
        
        this.tag(BlockTags.DAMPENS_VIBRATIONS, ItemTags.DAMPENS_VIBRATIONS)
            .addTag(ModBlockTags.WOOL_STAIRS)
            .addTag(ModBlockTags.WOOL_SLABS);

        this.tag(ModBlockTags.CONCRETE_STAIRS, ModItemTags.CONCRETE_STAIRS)
            .add(ModBlocks.BLACK_CONCRETE_STAIRS.get())
            .add(ModBlocks.BLUE_CONCRETE_STAIRS.get())
            .add(ModBlocks.BROWN_CONCRETE_STAIRS.get())
            .add(ModBlocks.CYAN_CONCRETE_STAIRS.get())
            .add(ModBlocks.GRAY_CONCRETE_STAIRS.get())
            .add(ModBlocks.GREEN_CONCRETE_STAIRS.get())
            .add(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get())
            .add(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get())
            .add(ModBlocks.LIME_CONCRETE_STAIRS.get())
            .add(ModBlocks.MAGENTA_CONCRETE_STAIRS.get())
            .add(ModBlocks.ORANGE_CONCRETE_STAIRS.get())
            .add(ModBlocks.PINK_CONCRETE_STAIRS.get())
            .add(ModBlocks.PURPLE_CONCRETE_STAIRS.get())
            .add(ModBlocks.RED_CONCRETE_STAIRS.get())
            .add(ModBlocks.YELLOW_CONCRETE_STAIRS.get())
            .add(ModBlocks.WHITE_CONCRETE_STAIRS.get());

        this.tag(ModBlockTags.CONCRETE_SLABS, ModItemTags.CONCRETE_SLABS)
            .add(ModBlocks.BLACK_CONCRETE_SLAB.get())
            .add(ModBlocks.BLUE_CONCRETE_SLAB.get())
            .add(ModBlocks.BROWN_CONCRETE_SLAB.get())
            .add(ModBlocks.CYAN_CONCRETE_SLAB.get())
            .add(ModBlocks.GRAY_CONCRETE_SLAB.get())
            .add(ModBlocks.GREEN_CONCRETE_SLAB.get())
            .add(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get())
            .add(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get())
            .add(ModBlocks.LIME_CONCRETE_SLAB.get())
            .add(ModBlocks.MAGENTA_CONCRETE_SLAB.get())
            .add(ModBlocks.ORANGE_CONCRETE_SLAB.get())
            .add(ModBlocks.PINK_CONCRETE_SLAB.get())
            .add(ModBlocks.PURPLE_CONCRETE_SLAB.get())
            .add(ModBlocks.RED_CONCRETE_SLAB.get())
            .add(ModBlocks.YELLOW_CONCRETE_SLAB.get())
            .add(ModBlocks.WHITE_CONCRETE_SLAB.get());
    }

    private void handleConventionalTags() {
        // Forge
        this.tag(ForgeBlockTags.STRIPPED_LOGS, ForgeItemTags.STRIPPED_LOGS)
            .add(ModBlocks.STRIPPED_PALE_OAK_LOG.get())
            .add(ModBlocks.STRIPPED_POPLAR_LOG.get());

        this.tag(ForgeBlockTags.STRIPPED_WOODS, ForgeItemTags.STRIPPED_WOODS)
            .add(ModBlocks.STRIPPED_PALE_OAK_WOOD.get())
            .add(ModBlocks.STRIPPED_POPLAR_WOOD.get());

        this.tag(ForgeBlockTags.FENCE_GATES_WOODEN, ForgeItemTags.FENCE_GATES_WOODEN)
            .add(ModBlocks.PALE_OAK_FENCE_GATE.get())
            .add(ModBlocks.POPLAR_FENCE_GATE.get());

        this.tag(ForgeBlockTags.CHESTS, ForgeItemTags.CHESTS)
            .addTag(ModBlockTags.COPPER_CHESTS);

        this.tag(ForgeBlockTags.STORAGE_BLOCKS_RESIN, ForgeItemTags.STORAGE_BLOCKS_RESIN)
            .add(ModBlocks.RESIN_BLOCK.get());

        this.tag(ForgeBlockTags.DYED_BLACK, ForgeItemTags.DYED_BLACK)
            .add(ModBlocks.BLACK_WOOL_STAIRS.get(), ModBlocks.BLACK_WOOL_SLAB.get(),
                ModBlocks.BLACK_CONCRETE_STAIRS.get(), ModBlocks.BLACK_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_BLUE, ForgeItemTags.DYED_BLUE)
            .add(ModBlocks.BLUE_WOOL_STAIRS.get(), ModBlocks.BLUE_WOOL_SLAB.get(),
                ModBlocks.BLUE_CONCRETE_STAIRS.get(), ModBlocks.BLUE_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_BROWN, ForgeItemTags.DYED_BROWN)
            .add(ModBlocks.BROWN_WOOL_STAIRS.get(), ModBlocks.BROWN_WOOL_SLAB.get(),
                ModBlocks.BROWN_CONCRETE_STAIRS.get(), ModBlocks.BROWN_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_CYAN, ForgeItemTags.DYED_CYAN)
            .add(ModBlocks.CYAN_WOOL_STAIRS.get(), ModBlocks.CYAN_WOOL_SLAB.get(),
                ModBlocks.CYAN_CONCRETE_STAIRS.get(), ModBlocks.CYAN_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_GRAY, ForgeItemTags.DYED_GRAY)
            .add(ModBlocks.GRAY_WOOL_STAIRS.get(), ModBlocks.GRAY_WOOL_SLAB.get(),
                ModBlocks.GRAY_CONCRETE_STAIRS.get(), ModBlocks.GRAY_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_GREEN, ForgeItemTags.DYED_GREEN)
            .add(ModBlocks.GREEN_WOOL_STAIRS.get(), ModBlocks.GREEN_WOOL_SLAB.get(),
                ModBlocks.GREEN_CONCRETE_STAIRS.get(), ModBlocks.GREEN_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_LIGHT_BLUE, ForgeItemTags.DYED_LIGHT_BLUE)
            .add(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get(), ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(),
                ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get(), ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_LIGHT_GRAY, ForgeItemTags.DYED_LIGHT_GRAY)
            .add(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get(), ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(),
                ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get(), ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_LIME, ForgeItemTags.DYED_LIME)
            .add(ModBlocks.LIME_WOOL_STAIRS.get(), ModBlocks.LIME_WOOL_SLAB.get(),
                ModBlocks.LIME_CONCRETE_STAIRS.get(), ModBlocks.LIME_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_MAGENTA, ForgeItemTags.DYED_MAGENTA)
            .add(ModBlocks.MAGENTA_WOOL_STAIRS.get(), ModBlocks.MAGENTA_WOOL_SLAB.get(),
                ModBlocks.MAGENTA_CONCRETE_STAIRS.get(), ModBlocks.MAGENTA_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_ORANGE, ForgeItemTags.DYED_ORANGE)
            .add(ModBlocks.ORANGE_WOOL_STAIRS.get(), ModBlocks.ORANGE_WOOL_SLAB.get(),
                ModBlocks.ORANGE_CONCRETE_STAIRS.get(), ModBlocks.ORANGE_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_PINK, ForgeItemTags.DYED_PINK)
            .add(ModBlocks.PINK_WOOL_STAIRS.get(), ModBlocks.PINK_WOOL_SLAB.get(),
                ModBlocks.PINK_CONCRETE_STAIRS.get(), ModBlocks.PINK_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_PURPLE, ForgeItemTags.DYED_PURPLE)
            .add(ModBlocks.PURPLE_WOOL_STAIRS.get(), ModBlocks.PURPLE_WOOL_SLAB.get(),
                ModBlocks.PURPLE_CONCRETE_STAIRS.get(), ModBlocks.PURPLE_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_RED, ForgeItemTags.DYED_RED)
            .add(ModBlocks.RED_WOOL_STAIRS.get(), ModBlocks.RED_WOOL_SLAB.get(),
                ModBlocks.RED_CONCRETE_STAIRS.get(), ModBlocks.RED_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_WHITE, ForgeItemTags.DYED_WHITE)
            .add(ModBlocks.WHITE_WOOL_STAIRS.get(), ModBlocks.WHITE_WOOL_SLAB.get(),
                ModBlocks.WHITE_CONCRETE_STAIRS.get(), ModBlocks.WHITE_CONCRETE_SLAB.get());

        this.tag(ForgeBlockTags.DYED_YELLOW, ForgeItemTags.DYED_YELLOW)
            .add(ModBlocks.YELLOW_WOOL_STAIRS.get(), ModBlocks.YELLOW_WOOL_SLAB.get(),
                ModBlocks.YELLOW_CONCRETE_STAIRS.get(), ModBlocks.YELLOW_CONCRETE_SLAB.get());

        // Fabric
        this.tag(FabricBlockTags.STRIPPED_LOGS, FabricItemTags.STRIPPED_LOGS)
            .add(ModBlocks.STRIPPED_PALE_OAK_LOG.get())
            .add(ModBlocks.STRIPPED_POPLAR_LOG.get());

        this.tag(FabricBlockTags.STRIPPED_WOODS, FabricItemTags.STRIPPED_WOODS)
            .add(ModBlocks.STRIPPED_PALE_OAK_WOOD.get())
            .add(ModBlocks.STRIPPED_POPLAR_WOOD.get());

        this.tag(FabricBlockTags.FENCE_GATES_WOODEN, FabricItemTags.FENCE_GATES_WOODEN)
            .add(ModBlocks.PALE_OAK_FENCE_GATE.get())
            .add(ModBlocks.POPLAR_FENCE_GATE.get());

        this.tag(FabricBlockTags.CHESTS, FabricItemTags.CHESTS)
            .addTag(ModBlockTags.COPPER_CHESTS);

        this.tag(FabricBlockTags.STORAGE_BLOCKS_RESIN, FabricItemTags.STORAGE_BLOCKS_RESIN)
            .add(ModBlocks.RESIN_BLOCK.get());

        this.tag(FabricBlockTags.DYED_BLACK, FabricItemTags.DYED_BLACK)
            .add(ModBlocks.BLACK_WOOL_STAIRS.get(), ModBlocks.BLACK_WOOL_SLAB.get(),
                ModBlocks.BLACK_CONCRETE_STAIRS.get(), ModBlocks.BLACK_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_BLUE, FabricItemTags.DYED_BLUE)
            .add(ModBlocks.BLUE_WOOL_STAIRS.get(), ModBlocks.BLUE_WOOL_SLAB.get(),
                ModBlocks.BLUE_CONCRETE_STAIRS.get(), ModBlocks.BLUE_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_BROWN, FabricItemTags.DYED_BROWN)
            .add(ModBlocks.BROWN_WOOL_STAIRS.get(), ModBlocks.BROWN_WOOL_SLAB.get(),
                ModBlocks.BROWN_CONCRETE_STAIRS.get(), ModBlocks.BROWN_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_CYAN, FabricItemTags.DYED_CYAN)
            .add(ModBlocks.CYAN_WOOL_STAIRS.get(), ModBlocks.CYAN_WOOL_SLAB.get(),
                ModBlocks.CYAN_CONCRETE_STAIRS.get(), ModBlocks.CYAN_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_GRAY, FabricItemTags.DYED_GRAY)
            .add(ModBlocks.GRAY_WOOL_STAIRS.get(), ModBlocks.GRAY_WOOL_SLAB.get(),
                ModBlocks.GRAY_CONCRETE_STAIRS.get(), ModBlocks.GRAY_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_GREEN, FabricItemTags.DYED_GREEN)
            .add(ModBlocks.GREEN_WOOL_STAIRS.get(), ModBlocks.GREEN_WOOL_SLAB.get(),
                ModBlocks.GREEN_CONCRETE_STAIRS.get(), ModBlocks.GREEN_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_LIGHT_BLUE, FabricItemTags.DYED_LIGHT_BLUE)
            .add(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get(), ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(),
                ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS.get(), ModBlocks.LIGHT_BLUE_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_LIGHT_GRAY, FabricItemTags.DYED_LIGHT_GRAY)
            .add(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get(), ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(),
                ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS.get(), ModBlocks.LIGHT_GRAY_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_LIME, FabricItemTags.DYED_LIME)
            .add(ModBlocks.LIME_WOOL_STAIRS.get(), ModBlocks.LIME_WOOL_SLAB.get(),
                ModBlocks.LIME_CONCRETE_STAIRS.get(), ModBlocks.LIME_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_MAGENTA, FabricItemTags.DYED_MAGENTA)
            .add(ModBlocks.MAGENTA_WOOL_STAIRS.get(), ModBlocks.MAGENTA_WOOL_SLAB.get(),
                ModBlocks.MAGENTA_CONCRETE_STAIRS.get(), ModBlocks.MAGENTA_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_ORANGE, FabricItemTags.DYED_ORANGE)
            .add(ModBlocks.ORANGE_WOOL_STAIRS.get(), ModBlocks.ORANGE_WOOL_SLAB.get(),
                ModBlocks.ORANGE_CONCRETE_STAIRS.get(), ModBlocks.ORANGE_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_PINK, FabricItemTags.DYED_PINK)
            .add(ModBlocks.PINK_WOOL_STAIRS.get(), ModBlocks.PINK_WOOL_SLAB.get(),
                ModBlocks.PINK_CONCRETE_STAIRS.get(), ModBlocks.PINK_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_PURPLE, FabricItemTags.DYED_PURPLE)
            .add(ModBlocks.PURPLE_WOOL_STAIRS.get(), ModBlocks.PURPLE_WOOL_SLAB.get(),
                ModBlocks.PURPLE_CONCRETE_STAIRS.get(), ModBlocks.PURPLE_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_RED, FabricItemTags.DYED_RED)
            .add(ModBlocks.RED_WOOL_STAIRS.get(), ModBlocks.RED_WOOL_SLAB.get(),
                ModBlocks.RED_CONCRETE_STAIRS.get(), ModBlocks.RED_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_WHITE, FabricItemTags.DYED_WHITE)
            .add(ModBlocks.WHITE_WOOL_STAIRS.get(), ModBlocks.WHITE_WOOL_SLAB.get(),
                ModBlocks.WHITE_CONCRETE_STAIRS.get(), ModBlocks.WHITE_CONCRETE_SLAB.get());

        this.tag(FabricBlockTags.DYED_YELLOW, FabricItemTags.DYED_YELLOW)
            .add(ModBlocks.YELLOW_WOOL_STAIRS.get(), ModBlocks.YELLOW_WOOL_SLAB.get(),
                ModBlocks.YELLOW_CONCRETE_STAIRS.get(), ModBlocks.YELLOW_CONCRETE_SLAB.get());
    }

    protected abstract TagHolder tag(TagKey<Block> block, TagKey<Item> item);

    protected static class TagHolder {
        private final FabricTagProvider<Item>.FabricTagBuilder item;
        private final FabricTagProvider<Block>.FabricTagBuilder block;

        public TagHolder(FabricTagProvider<Item>.FabricTagBuilder item, FabricTagProvider<Block>.FabricTagBuilder block) {
            this.item = item;
            this.block = block;
        }

        public TagHolder add(Block block) {
            if (this.item != null) {
                this.item.add(block.asItem());
            } else {
                this.block.add(block);
            }

            return this;
        }

        public TagHolder add(Block... toAdd) {
            if (this.item != null) {
                for (Block block : toAdd) {
                    this.item.add(block.asItem());
                }
            } else {
                this.block.add(toAdd);
            }

            return this;
        }
        
        public TagHolder addAll(Collection<Block> elements) {
            elements.forEach(this::add);
            return this;
        }

        private static TagKey<Item> blockTagToItemTag(TagKey<Block> tagKey) {
            return TagKey.create(Registries.ITEM, tagKey.location());
        }

        public TagHolder addOptional(ResourceLocation location) {
            if (this.item != null) {
                this.item.addOptional(location);
            } else {
                this.block.addOptional(location);
            }

            return this;
        }

        public TagHolder addTag(TagKey<Block> tag) {
            if (this.item != null) {
                this.item.addTag(blockTagToItemTag(tag));
            } else {
                this.block.addTag(tag);
            }

            return this;
        }

        public TagHolder addOptionalTag(TagKey<Block> tag) {
            if (this.item != null) {
                this.item.addOptionalTag(blockTagToItemTag(tag));
            } else {
                this.block.addOptionalTag(tag);
            }

            return this;
        }
    }
}