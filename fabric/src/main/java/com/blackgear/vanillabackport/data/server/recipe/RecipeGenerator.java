package com.blackgear.vanillabackport.data.server.recipe;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.common.registries.ModRecipeSerializers;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import com.blackgear.vanillabackport.core.data.BlockFamilies;
import com.blackgear.vanillabackport.core.data.tags.fabric.FabricItemTags;
import com.blackgear.vanillabackport.core.data.tags.forge.ForgeItemTags;
import com.google.common.collect.ImmutableMap;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static net.minecraft.data.recipes.RecipeProvider.*;

public class RecipeGenerator extends VanillaRecipeProvider {
    private static final Map<BlockFamily.Variant, FamilyStonecutterRecipeProvider> STONECUTTER_RECIPE_BUILDERS = ImmutableMap.<BlockFamily.Variant, FamilyStonecutterRecipeProvider>builder()
        .put(BlockFamily.Variant.SLAB, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, result, base, 2))
        .put(BlockFamily.Variant.STAIRS, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, result, base, 1))
        .put(BlockFamily.Variant.WALL, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.DECORATIONS, result, base, 1))
        .put(BlockFamily.Variant.CHISELED, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, result, base, 1))
        .put(BlockFamily.Variant.POLISHED, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, result, base, 1))
        .put(BlockFamily.Variant.CUT, (exporter, result, base) -> stonecutterResultFromBase(exporter, RecipeCategory.BUILDING_BLOCKS, result, base, 1))
        .build();

    public RecipeGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> output) {
        BlockFamilies.getAllFamilies()
            .filter(family -> family.shouldGenerateRecipe(FeatureFlagSet.of(FeatureFlags.VANILLA)))
            .forEach(family -> generateRecipes(output, family));

        // Tricky Trials
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, ModBlocks.CRAFTER.get())
            .define('#', Items.IRON_INGOT)
            .define('C', Items.CRAFTING_TABLE)
            .define('R', Items.REDSTONE)
            .define('D', Items.DROPPER)
            .pattern("###")
            .pattern("#C#")
            .pattern("RDR")
            .unlockedBy("has_dropper", has(Items.DROPPER))
            .save(output);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.WIND_CHARGE.get(), 4)
            .requires(ModItems.BREEZE_ROD.get())
            .unlockedBy("has_breeze_rod", has(ModItems.BREEZE_ROD.get()))
            .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.MACE.get(), 1)
            .define('I', ModItems.BREEZE_ROD.get())
            .define('#', ModBlocks.HEAVY_CORE.get())
            .pattern(" # ")
            .pattern(" I ")
            .unlockedBy("has_breeze_rod", has(ModItems.BREEZE_ROD.get()))
            .unlockedBy("has_heavy_core", has(ModBlocks.HEAVY_CORE.get()))
            .save(output);
        
        // The Garden Awakens
        
        planksFromLog(output, ModBlocks.PALE_OAK_PLANKS.get(), ModItemTags.PALE_OAK_LOGS, 4);
        woodFromLogs(output, ModBlocks.PALE_OAK_WOOD.get(), ModBlocks.PALE_OAK_LOG.get());
        woodFromLogs(output, ModBlocks.STRIPPED_PALE_OAK_WOOD.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        woodenBoat(output, ModItems.PALE_OAK_BOAT.get(), ModBlocks.PALE_OAK_PLANKS.get());
        chestBoat(output, ModItems.PALE_OAK_CHEST_BOAT.get(), ModItems.PALE_OAK_BOAT.get());
        hangingSign(output, ModBlocks.PALE_OAK_HANGING_SIGN.getFirst().get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        carpet(output, ModBlocks.PALE_MOSS_CARPET.get(), ModBlocks.PALE_MOSS_BLOCK.get());

        oneToOneConversionRecipe(output, Items.ORANGE_DYE, ModBlocks.OPEN_EYEBLOSSOM.get(), "orange_dye");
        oneToOneConversionRecipe(output, Items.GRAY_DYE, ModBlocks.CLOSED_EYEBLOSSOM.get(), "gray_dye");
        oneToOneConversionRecipe(output, Items.YELLOW_DYE, ModBlocks.WILDFLOWERS.get(), "yellow_dye");

        twoByTwoPacker(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RESIN_BRICKS.get(), ModItems.RESIN_BRICK.get());
        nineBlockStorageRecipes(output, RecipeCategory.MISC, ModBlocks.RESIN_CLUMP.get(), RecipeCategory.BUILDING_BLOCKS, ModBlocks.RESIN_BLOCK.get());
        shaped(RecipeCategory.MISC, ModBlocks.CREAKING_HEART.get())
            .define('R', ModBlocks.RESIN_BLOCK.get())
            .define('L', ModBlocks.PALE_OAK_LOG.get())
            .pattern(" L ")
            .pattern(" R ")
            .pattern(" L ")
            .unlockedBy("has_resin_block", has(ModBlocks.RESIN_BLOCK.get()))
            .save(output);
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModBlocks.RESIN_CLUMP.get()), RecipeCategory.MISC, ModItems.RESIN_BRICK.get(), 0.1f, 200)
            .unlockedBy("has_resin_clump", has(ModBlocks.RESIN_CLUMP.get()))
            .save(output);
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RESIN_BRICK_SLAB.get(), ModBlocks.RESIN_BRICKS.get(), 2);
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RESIN_BRICK_STAIRS.get(), ModBlocks.RESIN_BRICKS.get());
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RESIN_BRICK_WALL.get(), ModBlocks.RESIN_BRICKS.get());
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_RESIN_BRICKS.get(), ModBlocks.RESIN_BRICKS.get());

        this.dryGhast(output, ModBlocks.DRIED_GHAST.get());

        this.harness(output, ModItems.WHITE_HARNESS.get(), Blocks.WHITE_WOOL);
        this.harness(output, ModItems.ORANGE_HARNESS.get(), Blocks.ORANGE_WOOL);
        this.harness(output, ModItems.MAGENTA_HARNESS.get(), Blocks.MAGENTA_WOOL);
        this.harness(output, ModItems.LIGHT_BLUE_HARNESS.get(), Blocks.LIGHT_BLUE_WOOL);
        this.harness(output, ModItems.YELLOW_HARNESS.get(), Blocks.YELLOW_WOOL);
        this.harness(output, ModItems.LIME_HARNESS.get(), Blocks.LIME_WOOL);
        this.harness(output, ModItems.PINK_HARNESS.get(), Blocks.PINK_WOOL);
        this.harness(output, ModItems.GRAY_HARNESS.get(), Blocks.GRAY_WOOL);
        this.harness(output, ModItems.LIGHT_GRAY_HARNESS.get(), Blocks.LIGHT_GRAY_WOOL);
        this.harness(output, ModItems.CYAN_HARNESS.get(), Blocks.CYAN_WOOL);
        this.harness(output, ModItems.PURPLE_HARNESS.get(), Blocks.PURPLE_WOOL);
        this.harness(output, ModItems.BLUE_HARNESS.get(), Blocks.BLUE_WOOL);
        this.harness(output, ModItems.BROWN_HARNESS.get(), Blocks.BROWN_WOOL);
        this.harness(output, ModItems.GREEN_HARNESS.get(), Blocks.GREEN_WOOL);
        this.harness(output, ModItems.RED_HARNESS.get(), Blocks.RED_WOOL);
        this.harness(output, ModItems.BLACK_HARNESS.get(), Blocks.BLACK_WOOL);

        oneToOneConversionRecipe(output, Items.PINK_DYE, ModBlocks.CACTUS_FLOWER.get(), "pink_dye");

        shaped(RecipeCategory.COMBAT, ModItems.WOLF_ARMOR.get())
            .define('X', ModItems.ARMADILLO_SCUTE.get())
            .pattern("X  ")
            .pattern("XXX")
            .pattern("X X")
            .unlockedBy("has_armadillo_scute", has(ModItems.ARMADILLO_SCUTE.get()))
            .save(output);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ItemTags.LEAVES), RecipeCategory.MISC, ModBlocks.LEAF_LITTER.get(), 0.1F, 200)
            .unlockedBy("has_leaves", has(ItemTags.LEAVES))
            .save(output);

        SpecialRecipeBuilder.special(ModRecipeSerializers.BUNDLE_COLORING.get()).save(output, "bundle_coloring");
        
        // Chaos Cubed

        this.generateStonecutterRecipes(output, BlockFamilies.SULFUR, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.POLISHED_SULFUR, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.SULFUR_BRICKS, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.CINNABAR, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.POLISHED_CINNABAR, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.CINNABAR_BRICKS, FeatureFlagSet.of(FeatureFlags.VANILLA));
        bricksBuilder(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR_BRICKS.get(), ModBlocks.POLISHED_SULFUR.get());
        bricksBuilder(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CINNABAR_BRICKS.get(), ModBlocks.POLISHED_CINNABAR.get());
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR_BRICKS.get(), ModBlocks.POLISHED_SULFUR.get(), 1);
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.CINNABAR_BRICKS.get(), ModBlocks.POLISHED_CINNABAR.get(), 1);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SULFUR.get(), 1)
            .define('S', ModBlocks.SULFUR_SPIKE.get())
            .pattern("SS")
            .pattern("SS")
            .unlockedBy("has_sulfur_spike", has(ModBlocks.SULFUR_SPIKE.get()))
            .save(output);
        threeByThreePacker(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.POTENT_SULFUR.get(), ModBlocks.SULFUR.get());
        
        // Copper Age
        this.shelf(output, ModBlocks.ACACIA_SHELF.get(), Items.STRIPPED_ACACIA_LOG);
        this.shelf(output, ModBlocks.BAMBOO_SHELF.get(), Items.STRIPPED_BAMBOO_BLOCK);
        this.shelf(output, ModBlocks.BIRCH_SHELF.get(), Items.STRIPPED_BIRCH_LOG);
        this.shelf(output, ModBlocks.CHERRY_SHELF.get(), Items.STRIPPED_CHERRY_LOG);
        this.shelf(output, ModBlocks.CRIMSON_SHELF.get(), Items.STRIPPED_CRIMSON_STEM);
        this.shelf(output, ModBlocks.DARK_OAK_SHELF.get(), Items.STRIPPED_DARK_OAK_LOG);
        this.shelf(output, ModBlocks.JUNGLE_SHELF.get(), Items.STRIPPED_JUNGLE_LOG);
        this.shelf(output, ModBlocks.MANGROVE_SHELF.get(), Items.STRIPPED_MANGROVE_LOG);
        this.shelf(output, ModBlocks.OAK_SHELF.get(), Items.STRIPPED_OAK_LOG);
        this.shelf(output, ModBlocks.PALE_OAK_SHELF.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        this.shelf(output, ModBlocks.SPRUCE_SHELF.get(), Items.STRIPPED_SPRUCE_LOG);
        this.shelf(output, ModBlocks.WARPED_SHELF.get(), Items.STRIPPED_WARPED_STEM);
        
        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_CHEST.get())
            .define('#', Items.COPPER_INGOT)
            .define('X', Items.CHEST)
            .pattern("###")
            .pattern("#X#")
            .pattern("###")
            .unlockedBy("has_copper_chest", has(ModBlocks.COPPER_CHEST.get()))
            .save(output);
        
        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_TORCH.getFirst().get(), 4)
            .define('X', Ingredient.of(Items.COAL, Items.CHARCOAL))
            .define('#', Items.STICK)
            .define('C', Ingredient.fromValues(Stream.of(new Ingredient.TagValue(FabricItemTags.NUGGETS_COPPER), new Ingredient.TagValue(ForgeItemTags.NUGGETS_COPPER))))
            .pattern("C")
            .pattern("X")
            .pattern("#")
            .unlockedBy("has_copper_nugget", inventoryTrigger(ItemPredicate.Builder.item().of(FabricItemTags.NUGGETS_COPPER).build(), ItemPredicate.Builder.item().of(ForgeItemTags.NUGGETS_COPPER).build()))
            .save(output);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_LANTERN.unaffected().get())
            .define('#', ModBlocks.COPPER_TORCH.getFirst().get())
            .define('X', Ingredient.fromValues(Stream.of(new Ingredient.TagValue(FabricItemTags.NUGGETS_COPPER), new Ingredient.TagValue(ForgeItemTags.NUGGETS_COPPER))))
            .pattern("XXX")
            .pattern("X#X")
            .pattern("XXX")
            .unlockedBy("has_copper_torch", has(ModBlocks.COPPER_TORCH.getFirst().get()))
            .save(output);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_BARS.unaffected().get(), 16)
            .define('#', Items.COPPER_INGOT)
            .pattern("###")
            .pattern("###")
            .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
            .save(output);
        shaped(RecipeCategory.DECORATIONS, ModBlocks.COPPER_CHAIN.unaffected().get())
            .define('I', Items.COPPER_INGOT)
            .define('N', Ingredient.fromValues(Stream.of(new Ingredient.TagValue(FabricItemTags.NUGGETS_COPPER), new Ingredient.TagValue(ForgeItemTags.NUGGETS_COPPER))))
            .pattern("N")
            .pattern("I")
            .pattern("N")
            .unlockedBy("has_copper_nugget", inventoryTrigger(ItemPredicate.Builder.item().of(FabricItemTags.NUGGETS_COPPER).build(), ItemPredicate.Builder.item().of(ForgeItemTags.NUGGETS_COPPER).build()))
            .unlockedBy("has_copper_ingot", has(Items.COPPER_INGOT))
            .save(output);
        
        waxRecipes(output, ModBlocks.COPPER_CHEST.get(), ModBlocks.WAXED_COPPER_CHEST.get());
        waxRecipes(output, ModBlocks.EXPOSED_COPPER_CHEST.get(), ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get());
        waxRecipes(output, ModBlocks.WEATHERED_COPPER_CHEST.get(), ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get());
        waxRecipes(output, ModBlocks.OXIDIZED_COPPER_CHEST.get(), ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get());
        
        waxRecipes(output, ModBlocks.COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_COPPER_GOLEM_STATUE.get());
        waxRecipes(output, ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get());
        waxRecipes(output, ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get());
        waxRecipes(output, ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        waxRecipes(output, Blocks.LIGHTNING_ROD, ModBlocks.WAXED_LIGHTNING_ROD.get());
        waxRecipes(output, ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WAXED_EXPOSED_LIGHTNING_ROD.get());
        waxRecipes(output, ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.WAXED_WEATHERED_LIGHTNING_ROD.get());
        waxRecipes(output, ModBlocks.OXIDIZED_LIGHTNING_ROD.get(), ModBlocks.WAXED_OXIDIZED_LIGHTNING_ROD.get());
        
        // Mounts of Mayhem
        
        netheriteSmithing(output, ModItems.DIAMOND_SPEAR.get(), RecipeCategory.COMBAT, ModItems.NETHERITE_SPEAR.get());
        netheriteSmithing(output, Items.DIAMOND_HORSE_ARMOR, RecipeCategory.COMBAT, ModItems.NETHERITE_HORSE_ARMOR.get());
        netheriteSmithing(output, ModItems.DIAMOND_NAUTILUS_ARMOR.get(), RecipeCategory.COMBAT, ModItems.NETHERITE_NAUTILUS_ARMOR.get());
        
        // Wilderness Bound
        
        planksFromLog(output, ModBlocks.POPLAR_PLANKS.get(), ModItemTags.POPLAR_LOGS, 4);
        woodFromLogs(output, ModBlocks.POPLAR_WOOD.get(), ModBlocks.POPLAR_LOG.get());
        woodFromLogs(output, ModBlocks.STRIPPED_POPLAR_WOOD.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        woodenBoat(output, ModItems.POPLAR_BOAT.get(), ModBlocks.POPLAR_PLANKS.get());
        chestBoat(output, ModItems.POPLAR_CHEST_BOAT.get(), ModItems.POPLAR_BOAT.get());
        hangingSign(output, ModBlocks.POPLAR_HANGING_SIGN.getFirst().get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        this.shelf(output, ModBlocks.POPLAR_SHELF.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        
        List<Item> dyes = List.of(Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE);
        List<Item> wool_stairs = List.of(ModBlocks.BLACK_WOOL_STAIRS.get().asItem(), ModBlocks.BLUE_WOOL_STAIRS.get().asItem(), ModBlocks.BROWN_WOOL_STAIRS.get().asItem(), ModBlocks.CYAN_WOOL_STAIRS.get().asItem(), ModBlocks.GRAY_WOOL_STAIRS.get().asItem(), ModBlocks.GREEN_WOOL_STAIRS.get().asItem(), ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get().asItem(), ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get().asItem(), ModBlocks.LIME_WOOL_STAIRS.get().asItem(), ModBlocks.MAGENTA_WOOL_STAIRS.get().asItem(), ModBlocks.ORANGE_WOOL_STAIRS.get().asItem(), ModBlocks.PINK_WOOL_STAIRS.get().asItem(), ModBlocks.PURPLE_WOOL_STAIRS.get().asItem(), ModBlocks.RED_WOOL_STAIRS.get().asItem(), ModBlocks.YELLOW_WOOL_STAIRS.get().asItem(), ModBlocks.WHITE_WOOL_STAIRS.get().asItem());
        List<Item> wool_slabs = List.of(ModBlocks.BLACK_WOOL_SLAB.get().asItem(), ModBlocks.BLUE_WOOL_SLAB.get().asItem(), ModBlocks.BROWN_WOOL_SLAB.get().asItem(), ModBlocks.CYAN_WOOL_SLAB.get().asItem(), ModBlocks.GRAY_WOOL_SLAB.get().asItem(), ModBlocks.GREEN_WOOL_SLAB.get().asItem(), ModBlocks.LIGHT_BLUE_WOOL_SLAB.get().asItem(), ModBlocks.LIGHT_GRAY_WOOL_SLAB.get().asItem(), ModBlocks.LIME_WOOL_SLAB.get().asItem(), ModBlocks.MAGENTA_WOOL_SLAB.get().asItem(), ModBlocks.ORANGE_WOOL_SLAB.get().asItem(), ModBlocks.PINK_WOOL_SLAB.get().asItem(), ModBlocks.PURPLE_WOOL_SLAB.get().asItem(), ModBlocks.RED_WOOL_SLAB.get().asItem(), ModBlocks.YELLOW_WOOL_SLAB.get().asItem(), ModBlocks.WHITE_WOOL_SLAB.get().asItem());
        List<Item> harness = List.of(ModItems.BLACK_HARNESS.get(), ModItems.BLUE_HARNESS.get(), ModItems.BROWN_HARNESS.get(), ModItems.CYAN_HARNESS.get(), ModItems.GRAY_HARNESS.get(), ModItems.GREEN_HARNESS.get(), ModItems.LIGHT_BLUE_HARNESS.get(), ModItems.LIGHT_GRAY_HARNESS.get(), ModItems.LIME_HARNESS.get(), ModItems.MAGENTA_HARNESS.get(), ModItems.ORANGE_HARNESS.get(), ModItems.PINK_HARNESS.get(), ModItems.PURPLE_HARNESS.get(), ModItems.RED_HARNESS.get(), ModItems.YELLOW_HARNESS.get(), ModItems.WHITE_HARNESS.get());
        List<Item> cushion = List.of(ModItems.BLACK_CUSHION.get(), ModItems.BLUE_CUSHION.get(), ModItems.BROWN_CUSHION.get(), ModItems.CYAN_CUSHION.get(), ModItems.GRAY_CUSHION.get(), ModItems.GREEN_CUSHION.get(), ModItems.LIGHT_BLUE_CUSHION.get(), ModItems.LIGHT_GRAY_CUSHION.get(), ModItems.LIME_CUSHION.get(), ModItems.MAGENTA_CUSHION.get(), ModItems.ORANGE_CUSHION.get(), ModItems.PINK_CUSHION.get(), ModItems.PURPLE_CUSHION.get(), ModItems.RED_CUSHION.get(), ModItems.YELLOW_CUSHION.get(), ModItems.WHITE_CUSHION.get());
        colorBlockWithDye(output, dyes, wool_stairs, ModItemTags.WOOL_STAIRS, "wool_stairs");
        colorBlockWithDye(output, dyes, wool_slabs, ModItemTags.WOOL_SLABS, "wool_slabs");
        colorBlockWithDye(output, dyes, harness, ModItemTags.HARNESSES, "harness_dye");
        colorBlockWithDye(output, dyes, cushion, ModItemTags.CUSHIONS, "cushion_dye");
        
        this.cushionRecipe(output, ModBlocks.WHITE_WOOL_SLAB.get(), ModItems.WHITE_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.ORANGE_WOOL_SLAB.get(), ModItems.ORANGE_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.MAGENTA_WOOL_SLAB.get(), ModItems.MAGENTA_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(), ModItems.LIGHT_BLUE_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.YELLOW_WOOL_SLAB.get(), ModItems.YELLOW_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.LIME_WOOL_SLAB.get(), ModItems.LIME_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.PINK_WOOL_SLAB.get(), ModItems.PINK_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.GRAY_WOOL_SLAB.get(), ModItems.GRAY_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(), ModItems.LIGHT_GRAY_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.CYAN_WOOL_SLAB.get(), ModItems.CYAN_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.PURPLE_WOOL_SLAB.get(), ModItems.PURPLE_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.BLUE_WOOL_SLAB.get(), ModItems.BLUE_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.BROWN_WOOL_SLAB.get(), ModItems.BROWN_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.GREEN_WOOL_SLAB.get(), ModItems.GREEN_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.RED_WOOL_SLAB.get(), ModItems.RED_CUSHION.get());
        this.cushionRecipe(output, ModBlocks.BLACK_WOOL_SLAB.get(), ModItems.BLACK_CUSHION.get());

        List<BlockFamily> concrete_families = List.of(BlockFamilies.BLACK_CONCRETE, BlockFamilies.BLUE_CONCRETE,
            BlockFamilies.BROWN_CONCRETE, BlockFamilies.CYAN_CONCRETE, BlockFamilies.GRAY_CONCRETE,
            BlockFamilies.GREEN_CONCRETE, BlockFamilies.LIGHT_BLUE_CONCRETE, BlockFamilies.LIGHT_GRAY_CONCRETE,
            BlockFamilies.LIME_CONCRETE, BlockFamilies.MAGENTA_CONCRETE, BlockFamilies.ORANGE_CONCRETE,
            BlockFamilies.PINK_CONCRETE, BlockFamilies.PURPLE_CONCRETE, BlockFamilies.RED_CONCRETE,
            BlockFamilies.YELLOW_CONCRETE, BlockFamilies.WHITE_CONCRETE);
        concrete_families.forEach(blockFamily -> this.generateStonecutterRecipes(output, blockFamily, FeatureFlagSet.of(FeatureFlags.VANILLA)));
        
        shaped(RecipeCategory.DECORATIONS, ModBlocks.STRAW_BED.get(), 4)
            .define('X', Items.HAY_BLOCK)
            .pattern("XXX")
            .unlockedBy("has_hay_block", has(Items.HAY_BLOCK))
            .unlockedBy("has_straw_bed", has(ModBlocks.STRAW_BED.get()))
            .save(output);
        
        // Miscellaneous
        this.generateStonecutterRecipes(output, BlockFamilies.PACKED_ICE_BRICKS, FeatureFlagSet.of(FeatureFlags.VANILLA));
        bricksBuilder(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICKS.get(), Blocks.PACKED_ICE);
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_ICE_BRICKS.get(), Blocks.PACKED_ICE, 1);
        bricksBuilder(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SNOW_BRICKS.get(), Blocks.SNOW_BLOCK);
        
        this.generateStonecutterRecipes(output, BlockFamilies.CALCITE, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.POLISHED_CALCITE, FeatureFlagSet.of(FeatureFlags.VANILLA));
        this.generateStonecutterRecipes(output, BlockFamilies.POLISHED_CALCITE_BRICKS, FeatureFlagSet.of(FeatureFlags.VANILLA));
        bricksBuilder(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS.get(), ModBlocks.POLISHED_CALCITE.get());
        stonecutterResultFromBase(output, RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_CALCITE_BRICKS.get(), ModBlocks.POLISHED_CALCITE.get(), 1);
        
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CALCITE_PILLAR.get(), 2)
            .define('#', Blocks.CALCITE)
            .pattern("#")
            .pattern("#")
            .unlockedBy("has_calcite", has(Blocks.CALCITE))
            .unlockedBy("has_calcite_pillar", has(ModBlocks.CALCITE_PILLAR.get()))
            .save(output);
    }
    
    private void bricksBuilder(Consumer<FinishedRecipe> output, RecipeCategory category, ItemLike result, ItemLike base) {
        shaped(category, result, 4)
            .define('#', base)
            .pattern("##")
            .pattern("##")
            .unlockedBy(getHasName(base), has(base))
            .save(output);
    }
    
    public static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike entry) {
        return ShapedRecipeBuilder.shaped(category, entry);
    }

    public static ShapedRecipeBuilder shaped(RecipeCategory category, ItemLike entry, int amount) {
        return ShapedRecipeBuilder.shaped(category, entry, amount);
    }

    private void dryGhast(Consumer<FinishedRecipe> exporter, ItemLike ghast) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ghast)
            .define('#', Items.GHAST_TEAR)
            .define('X', Items.SOUL_SAND)
            .pattern("###")
            .pattern("#X#")
            .pattern("###")
            .group("dry_ghast")
            .unlockedBy(getHasName(Items.GHAST_TEAR), has(Items.GHAST_TEAR))
            .save(exporter);
    }

    private void harness(Consumer<FinishedRecipe> exporter, ItemLike harness, ItemLike carpet) {
        ShapedRecipeBuilder.shaped(RecipeCategory.TRANSPORTATION, harness)
            .define('#', carpet)
            .define('G', Items.GLASS)
            .define('L', Items.LEATHER)
            .pattern("LLL")
            .pattern("G#G")
            .group("harness")
            .unlockedBy("has_dried_ghast", has(ModBlocks.DRIED_GHAST.get()))
            .save(exporter);
    }

    private void generateStonecutterRecipes(Consumer<FinishedRecipe> exporter, BlockFamily family, FeatureFlagSet flagSet) {
        family.getVariants().forEach((variant, result) -> {
            if (result.requiredFeatures().isSubsetOf(flagSet)) {
                Block base = family.getBaseBlock();
                this.generateStonecutterRecipe(exporter, family, variant, base);
            }
        });
    }

    private void generateStonecutterRecipe(Consumer<FinishedRecipe> exporter, BlockFamily family, BlockFamily.Variant variant, Block base) {
        FamilyStonecutterRecipeProvider recipeFunction = STONECUTTER_RECIPE_BUILDERS.get(variant);
        if (recipeFunction != null) {
            recipeFunction.create(exporter, family.get(variant), base);
        }

        if (variant == BlockFamily.Variant.POLISHED || variant == BlockFamily.Variant.CUT) {
            BlockFamily childVariantFamily = BlockFamilies.getFamily(family.get(variant));
            if (childVariantFamily != null) {
                childVariantFamily.getVariants().forEach((childVariant, r) -> this.generateStonecutterRecipe(exporter, childVariantFamily, childVariant, base));
            }
        }
    }
    
    public void shelf(Consumer<FinishedRecipe> output, ItemLike result, ItemLike strippedLogs) {
        shaped(RecipeCategory.DECORATIONS, result, 6)
            .define('#', strippedLogs)
            .pattern("###")
            .pattern("   ")
            .pattern("###")
            .group("shelf")
            .unlockedBy(getHasName(strippedLogs), has(strippedLogs))
            .save(output);
    }
    
    public void cushionRecipe(Consumer<FinishedRecipe> output, ItemLike woolSlab, Item result) {
        shaped(RecipeCategory.DECORATIONS, result, 1)
            .define('#', woolSlab)
            .group("cushion")
            .unlockedBy(getHasName(woolSlab), has(woolSlab))
            .pattern("###")
            .save(output);
    }
    
    public static void waxRecipes(Consumer<FinishedRecipe> output, Block unwaxed, Block waxed) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, waxed)
            .requires(unwaxed)
            .requires(Items.HONEYCOMB)
            .group(getItemName(waxed))
            .unlockedBy(getHasName(unwaxed), has(unwaxed))
            .save(output, getConversionRecipeName(waxed, Items.HONEYCOMB));
    }
    
    protected static void colorBlockWithDye(Consumer<FinishedRecipe> output, List<Item> dyes, List<Item> dyeableItems, TagKey<Item> dyeable, String group) {
        for (int i = 0; i < dyes.size(); i++) {
            Item item = dyes.get(i);
            Item item2 = dyeableItems.get(i);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, item2)
                .requires(item)
                .requires(Ingredient.of(dyeable))
                .group(group)
                .unlockedBy("has_needed_dye", has(item))
                .save(output, "dye_" + getItemName(item2));
        }
    }
    
    @FunctionalInterface
    private interface FamilyStonecutterRecipeProvider {
        void create(Consumer<FinishedRecipe> exporter, ItemLike result, ItemLike base);
    }

    @Override
    public String getName() {
        return "Vanilla Backport recipes";
    }
}