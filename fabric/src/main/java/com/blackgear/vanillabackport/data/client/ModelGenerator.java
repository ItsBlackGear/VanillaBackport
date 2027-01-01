package com.blackgear.vanillabackport.data.client;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.core.data.BlockFamilies;
import com.blackgear.vanillabackport.data.client.model.ModModelTemplates;
import com.blackgear.vanillabackport.data.client.model.provider.VanillaBlockModels;
import com.blackgear.vanillabackport.data.client.model.provider.VanillaItemModels;
import com.blackgear.vanillabackport.data.client.model.provider.VanillaModelGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.level.block.Blocks;

public class ModelGenerator extends VanillaModelGenerator {
    public ModelGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(VanillaBlockModels gen) {
        BlockFamilies.getAllFamilies()
            .filter(BlockFamily::shouldGenerateModel)
            .forEach(family -> gen.familyBuilder(family.getBaseBlock()).generateFor(family));

        // Miscellaneous
        gen.createCrafterBlock();
        gen.createCopperBulb(ModBlocks.COPPER_BULB.get());
        gen.createCopperBulb(ModBlocks.EXPOSED_COPPER_BULB.get());
        gen.createCopperBulb(ModBlocks.WEATHERED_COPPER_BULB.get());
        gen.createCopperBulb(ModBlocks.OXIDIZED_COPPER_BULB.get());
        gen.copyCopperBulbModel(ModBlocks.COPPER_BULB.get(), ModBlocks.WAXED_COPPER_BULB.get());
        gen.copyCopperBulbModel(ModBlocks.EXPOSED_COPPER_BULB.get(), ModBlocks.WAXED_EXPOSED_COPPER_BULB.get());
        gen.copyCopperBulbModel(ModBlocks.WEATHERED_COPPER_BULB.get(), ModBlocks.WAXED_WEATHERED_COPPER_BULB.get());
        gen.copyCopperBulbModel(ModBlocks.OXIDIZED_COPPER_BULB.get(), ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get());
        
        gen.createTrivialCube(ModBlocks.CHISELED_COPPER.get());
        gen.createTrivialCube(ModBlocks.EXPOSED_CHISELED_COPPER.get());
        gen.createTrivialCube(ModBlocks.WEATHERED_CHISELED_COPPER.get());
        gen.createTrivialCube(ModBlocks.OXIDIZED_CHISELED_COPPER.get());
        gen.copyModel(ModBlocks.CHISELED_COPPER.get(), ModBlocks.WAXED_CHISELED_COPPER.get());
        gen.copyModel(ModBlocks.EXPOSED_CHISELED_COPPER.get(), ModBlocks.WAXED_EXPOSED_CHISELED_COPPER.get());
        gen.copyModel(ModBlocks.WEATHERED_CHISELED_COPPER.get(), ModBlocks.WAXED_WEATHERED_CHISELED_COPPER.get());
        gen.copyModel(ModBlocks.OXIDIZED_CHISELED_COPPER.get(), ModBlocks.WAXED_OXIDIZED_CHISELED_COPPER.get());
        
        gen.createTrivialCube(ModBlocks.COPPER_GRATE.get());
        gen.createTrivialCube(ModBlocks.EXPOSED_COPPER_GRATE.get());
        gen.createTrivialCube(ModBlocks.WEATHERED_COPPER_GRATE.get());
        gen.createTrivialCube(ModBlocks.OXIDIZED_COPPER_GRATE.get());
        gen.copyModel(ModBlocks.COPPER_GRATE.get(), ModBlocks.WAXED_COPPER_GRATE.get());
        gen.copyModel(ModBlocks.EXPOSED_COPPER_GRATE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get());
        gen.copyModel(ModBlocks.WEATHERED_COPPER_GRATE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get());
        gen.copyModel(ModBlocks.OXIDIZED_COPPER_GRATE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get());
        
        gen.createDoor(ModBlocks.COPPER_DOOR.get());
        gen.createDoor(ModBlocks.EXPOSED_COPPER_DOOR.get());
        gen.createDoor(ModBlocks.WEATHERED_COPPER_DOOR.get());
        gen.createDoor(ModBlocks.OXIDIZED_COPPER_DOOR.get());
        gen.copyDoorModel(ModBlocks.COPPER_DOOR.get(), ModBlocks.WAXED_COPPER_DOOR.get());
        gen.copyDoorModel(ModBlocks.EXPOSED_COPPER_DOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get());
        gen.copyDoorModel(ModBlocks.WEATHERED_COPPER_DOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get());
        gen.copyDoorModel(ModBlocks.OXIDIZED_COPPER_DOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get());
        
        gen.createTrapdoor(ModBlocks.COPPER_TRAPDOOR.get());
        gen.createTrapdoor(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get());
        gen.createTrapdoor(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get());
        gen.createTrapdoor(ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get());
        gen.copyTrapdoorModel(ModBlocks.COPPER_TRAPDOOR.get(), ModBlocks.WAXED_COPPER_TRAPDOOR.get());
        gen.copyTrapdoorModel(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get());
        gen.copyTrapdoorModel(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get());
        gen.copyTrapdoorModel(ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get());
        
        gen.createTrialSpawner();
        gen.createVault();
        gen.createNonTemplateModelBlock(ModBlocks.HEAVY_CORE.get());
        
        gen.createSpawnEgg(ModItems.BOGGED_SPAWN_EGG.get());
        gen.createSpawnEgg(ModItems.BREEZE_SPAWN_EGG.get());
        
        // The Garden Awakens
        gen.createHangingSign(ModBlocks.STRIPPED_PALE_OAK_LOG.get(), ModBlocks.PALE_OAK_HANGING_SIGN.getFirst().get(), ModBlocks.PALE_OAK_HANGING_SIGN.getSecond().get());
        gen.createTrivialCube(ModBlocks.PALE_MOSS_BLOCK.get());
        gen.createTrivialBlock(ModBlocks.PALE_OAK_LEAVES.get(), TexturedModel.LEAVES);
        gen.woodProvider(ModBlocks.PALE_OAK_LOG.get())
            .logWithHorizontal(ModBlocks.PALE_OAK_LOG.get())
            .wood(ModBlocks.PALE_OAK_WOOD.get());
        gen.woodProvider(ModBlocks.STRIPPED_PALE_OAK_LOG.get())
            .logWithHorizontal(ModBlocks.STRIPPED_PALE_OAK_LOG.get())
            .wood(ModBlocks.STRIPPED_PALE_OAK_WOOD.get());
        gen.createPlant(ModBlocks.PALE_OAK_SAPLING.get(), ModBlocks.POTTED_PALE_OAK_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createPlant(ModBlocks.OPEN_EYEBLOSSOM.get(), ModBlocks.POTTED_OPEN_EYEBLOSSOM.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createPlant(ModBlocks.CLOSED_EYEBLOSSOM.get(), ModBlocks.POTTED_CLOSED_EYEBLOSSOM.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createMossyCarpet(ModBlocks.PALE_MOSS_CARPET.get());
        gen.createHangingMoss(ModBlocks.PALE_HANGING_MOSS.get());
        gen.createCreakingHeart(ModBlocks.CREAKING_HEART.get());
        gen.createMultiface(ModBlocks.RESIN_CLUMP.get(), ModBlocks.RESIN_CLUMP.get().asItem());
        gen.createTrivialCube(ModBlocks.RESIN_BLOCK.get());
        gen.createSpawnEgg(ModItems.CREAKING_SPAWN_EGG.get());

        // Chase the Skies
        gen.createDriedGhastBlock();
        gen.createSpawnEgg(ModItems.HAPPY_GHAST_SPAWN_EGG.get());

        // Spring to Life
        gen.createCrossBlockWithDefaultItem(ModBlocks.BUSH.get(), BlockModelGenerators.TintState.TINTED);
        gen.createCrossBlock(ModBlocks.FIREFLY_BUSH.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createSimpleFlatItemModel(ModBlocks.FIREFLY_BUSH.get().asItem());
        gen.createLeafLitter(ModBlocks.LEAF_LITTER.get());
        gen.createFlowerBed(ModBlocks.WILDFLOWERS.get());
        gen.createCrossBlockWithDefaultItem(ModBlocks.CACTUS_FLOWER.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createCrossBlockWithDefaultItem(ModBlocks.SHORT_DRY_GRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createCrossBlockWithDefaultItem(ModBlocks.TALL_DRY_GRASS.get(), BlockModelGenerators.TintState.NOT_TINTED);

        // ARMORED PAWS
        gen.createSpawnEgg(ModItems.ARMADILLO_SPAWN_EGG.get());
        
        // Tiny Takeover
        gen.createPlant(ModBlocks.GOLDEN_DANDELION.get(), ModBlocks.POTTED_GOLDEN_DANDELION.get(), BlockModelGenerators.TintState.NOT_TINTED);
        
        // Chaos Cubed
        gen.createTrivialCube(ModBlocks.POTENT_SULFUR.get());
        gen.createSpeleothem(ModBlocks.SULFUR_SPIKE.get());
        gen.createSpawnEgg(ModItems.SULFUR_CUBE_SPAWN_EGG.get());
        
        // Copper Age
        gen.createChest(ModBlocks.COPPER_CHEST.get(), Blocks.COPPER_BLOCK);
        gen.createChest(ModBlocks.EXPOSED_COPPER_CHEST.get(), Blocks.EXPOSED_COPPER);
        gen.createChest(ModBlocks.WEATHERED_COPPER_CHEST.get(), Blocks.WEATHERED_COPPER);
        gen.createChest(ModBlocks.OXIDIZED_COPPER_CHEST.get(), Blocks.OXIDIZED_COPPER);
        
        gen.createChest(ModBlocks.WAXED_COPPER_CHEST.get(), Blocks.COPPER_BLOCK);
        gen.createChest(ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get(), Blocks.EXPOSED_COPPER);
        gen.createChest(ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get(), Blocks.WEATHERED_COPPER);
        gen.createChest(ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get(), Blocks.OXIDIZED_COPPER);
        
        gen.createShelf(ModBlocks.ACACIA_SHELF.get(), Blocks.STRIPPED_ACACIA_LOG);
        gen.createShelf(ModBlocks.BAMBOO_SHELF.get(), Blocks.STRIPPED_BAMBOO_BLOCK);
        gen.createShelf(ModBlocks.BIRCH_SHELF.get(), Blocks.STRIPPED_BIRCH_LOG);
        gen.createShelf(ModBlocks.CHERRY_SHELF.get(), Blocks.STRIPPED_CHERRY_LOG);
        gen.createShelf(ModBlocks.CRIMSON_SHELF.get(), Blocks.STRIPPED_CRIMSON_STEM);
        gen.createShelf(ModBlocks.DARK_OAK_SHELF.get(), Blocks.STRIPPED_DARK_OAK_LOG);
        gen.createShelf(ModBlocks.JUNGLE_SHELF.get(), Blocks.STRIPPED_JUNGLE_LOG);
        gen.createShelf(ModBlocks.MANGROVE_SHELF.get(), Blocks.STRIPPED_MANGROVE_LOG);
        gen.createShelf(ModBlocks.OAK_SHELF.get(), Blocks.STRIPPED_OAK_LOG);
        gen.createShelf(ModBlocks.PALE_OAK_SHELF.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        gen.createShelf(ModBlocks.SPRUCE_SHELF.get(), Blocks.STRIPPED_SPRUCE_LOG);
        gen.createShelf(ModBlocks.WARPED_SHELF.get(), Blocks.STRIPPED_WARPED_STEM);
        
        gen.createCopperGolemStatue(ModBlocks.COPPER_GOLEM_STATUE.get(), Blocks.COPPER_BLOCK);
        gen.createCopperGolemStatue(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), Blocks.EXPOSED_COPPER);
        gen.createCopperGolemStatue(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), Blocks.WEATHERED_COPPER);
        gen.createCopperGolemStatue(ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get(), Blocks.OXIDIZED_COPPER);
        gen.createCopperGolemStatue(ModBlocks.WAXED_COPPER_GOLEM_STATUE.get(), Blocks.COPPER_BLOCK);
        gen.createCopperGolemStatue(ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get(), Blocks.EXPOSED_COPPER);
        gen.createCopperGolemStatue(ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get(), Blocks.WEATHERED_COPPER);
        gen.createCopperGolemStatue(ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get(), Blocks.OXIDIZED_COPPER);
        
        gen.createLightningRod(null, ModBlocks.WAXED_LIGHTNING_ROD.get());
        gen.createLightningRod(ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WAXED_EXPOSED_LIGHTNING_ROD.get());
        gen.createLightningRod(ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.WAXED_WEATHERED_LIGHTNING_ROD.get());
        gen.createLightningRod(ModBlocks.OXIDIZED_LIGHTNING_ROD.get(), ModBlocks.WAXED_OXIDIZED_LIGHTNING_ROD.get());
        
        gen.createNormalTorch(ModBlocks.COPPER_TORCH.getFirst().get(), ModBlocks.COPPER_TORCH.getSecond().get());
        
        ModBlocks.COPPER_LANTERN.waxedMapping().forEach((from, to) -> gen.createCopperLantern(from.get(), to.get()));
        ModBlocks.COPPER_BARS.waxedMapping().forEach((from, to) -> gen.createCopperBars(from.get(), to.get()));
        ModBlocks.COPPER_CHAIN.waxedMapping().forEach((from, to) -> gen.createCopperChain(from.get(), to.get()));
        
        gen.createSpawnEgg(ModItems.COPPER_GOLEM_SPAWN_EGG.get());
        
        gen.createSpawnEgg(ModItems.PARCHED_SPAWN_EGG.get());
        gen.createSpawnEgg(ModItems.CAMEL_HUSK_SPAWN_EGG.get());
        gen.createSpawnEgg(ModItems.NAUTILUS_SPAWN_EGG.get());
        gen.createSpawnEgg(ModItems.ZOMBIE_NAUTILUS_SPAWN_EGG.get());
        
        // Wilderness Bound
        gen.createHangingSign(ModBlocks.STRIPPED_POPLAR_LOG.get(), ModBlocks.POPLAR_HANGING_SIGN.getFirst().get(), ModBlocks.POPLAR_HANGING_SIGN.getSecond().get());
        gen.createTrivialBlock(ModBlocks.RED_POPLAR_LEAVES.get(), TexturedModel.LEAVES);
        gen.createTrivialBlock(ModBlocks.ORANGE_POPLAR_LEAVES.get(), TexturedModel.LEAVES);
        gen.createTrivialBlock(ModBlocks.YELLOW_POPLAR_LEAVES.get(), TexturedModel.LEAVES);
        gen.woodProvider(ModBlocks.POPLAR_LOG.get())
            .logWithHorizontal(ModBlocks.POPLAR_LOG.get())
            .wood(ModBlocks.POPLAR_WOOD.get());
        gen.woodProvider(ModBlocks.STRIPPED_POPLAR_LOG.get())
            .logWithHorizontal(ModBlocks.STRIPPED_POPLAR_LOG.get())
            .wood(ModBlocks.STRIPPED_POPLAR_WOOD.get());
        gen.createPlant(ModBlocks.POPLAR_SAPLING.get(), ModBlocks.POTTED_POPLAR_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        gen.createCrossBlockWithDefaultItem(ModBlocks.RED_SHRUB.get(), BlockModelGenerators.TintState.TINTED);
        gen.createShelfMushroom();
        gen.createShelf(ModBlocks.POPLAR_SHELF.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        gen.createStrawBed();
        
        // Miscellaneous
        gen.createIcicle();
        gen.createAmethystCluster(ModBlocks.ICE_CRYSTAL.get());
        gen.createBrittleIce();
        gen.createRotatedPillarWithHorizontalVariant(ModBlocks.CALCITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
        gen.createDoubleSlab(ModBlocks.POLISHED_CALCITE.get(), ModBlocks.POLISHED_CALCITE_SLAB.get());
        gen.createTrivialCube(ModBlocks.CHISELED_SOULSHALE.get());
        
        gen.createSpawnEgg(ModItems.FROSTBITE_SPAWN_EGG.get());
    }

    @Override
    public void generateItemModels(VanillaItemModels gen) {
        // Armored Paws
        gen.createFlatItem(ModItems.ARMADILLO_SCUTE.get());
        gen.generateItemWithOverlay(ModItems.WOLF_ARMOR.get());
        
        // Tricky Trials
        gen.createFlatItem(ModItems.TRIAL_KEY.get());
        gen.createFlatItem(ModItems.OMINOUS_TRIAL_KEY.get());
        gen.createFlatItem(ModItems.WIND_CHARGE.get());
        gen.generateFlatItem(ModItems.MACE.get(), ModModelTemplates.FLAT_HANDHELD_MACE_ITEM);
        gen.createFlatItem(ModItems.OMINOUS_BOTTLE.get());
        gen.createFlatItem(ModItems.BREEZE_ROD.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_PRECIPICE.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_CREATOR.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_CREATOR_MUSIC_BOX.get());

        // The Garden Awakens
        gen.createFlatItem(ModItems.RESIN_BRICK.get());
        gen.createFlatItem(ModItems.PALE_OAK_BOAT.get());
        gen.createFlatItem(ModItems.PALE_OAK_CHEST_BOAT.get());

        // Chase the Skies
        gen.createFlatItem(ModItems.WHITE_HARNESS.get());
        gen.createFlatItem(ModItems.ORANGE_HARNESS.get());
        gen.createFlatItem(ModItems.MAGENTA_HARNESS.get());
        gen.createFlatItem(ModItems.LIGHT_BLUE_HARNESS.get());
        gen.createFlatItem(ModItems.YELLOW_HARNESS.get());
        gen.createFlatItem(ModItems.LIME_HARNESS.get());
        gen.createFlatItem(ModItems.PINK_HARNESS.get());
        gen.createFlatItem(ModItems.GRAY_HARNESS.get());
        gen.createFlatItem(ModItems.LIGHT_GRAY_HARNESS.get());
        gen.createFlatItem(ModItems.CYAN_HARNESS.get());
        gen.createFlatItem(ModItems.PURPLE_HARNESS.get());
        gen.createFlatItem(ModItems.BLUE_HARNESS.get());
        gen.createFlatItem(ModItems.BROWN_HARNESS.get());
        gen.createFlatItem(ModItems.GREEN_HARNESS.get());
        gen.createFlatItem(ModItems.RED_HARNESS.get());
        gen.createFlatItem(ModItems.BLACK_HARNESS.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_TEARS.get());
        
        // Hot as Lava
        gen.createMusicDisc(ModItems.MUSIC_DISC_LAVA_CHICKEN.get());

        // Spring to Life
        gen.createFlatItem(ModItems.BLUE_EGG.get());
        gen.createFlatItem(ModItems.BROWN_EGG.get());

        // Copper Age
        gen.createFlatItem(ModItems.COPPER_NUGGET.get());
        gen.createHandheldItem(ModItems.COPPER_AXE.get());
        gen.createHandheldItem(ModItems.COPPER_HOE.get());
        gen.createHandheldItem(ModItems.COPPER_PICKAXE.get());
        gen.createHandheldItem(ModItems.COPPER_SHOVEL.get());
        gen.createHandheldItem(ModItems.COPPER_SWORD.get());
        gen.generateArmorTrims((ArmorItem) ModItems.COPPER_HELMET.get());
        gen.generateArmorTrims((ArmorItem) ModItems.COPPER_CHESTPLATE.get());
        gen.generateArmorTrims((ArmorItem) ModItems.COPPER_LEGGINGS.get());
        gen.generateArmorTrims((ArmorItem) ModItems.COPPER_BOOTS.get());
        gen.createFlatItem(ModItems.COPPER_HORSE_ARMOR.get());
        
        // Mounts of Mayhem
        gen.createFlatItem(ModItems.COPPER_NAUTILUS_ARMOR.get());
        gen.createFlatItem(ModItems.IRON_NAUTILUS_ARMOR.get());
        gen.createFlatItem(ModItems.GOLDEN_NAUTILUS_ARMOR.get());
        gen.createFlatItem(ModItems.DIAMOND_NAUTILUS_ARMOR.get());
        gen.createFlatItem(ModItems.NETHERITE_NAUTILUS_ARMOR.get());
        
        gen.createFlatItem(ModItems.NETHERITE_HORSE_ARMOR.get());
        
        gen.createHandheldItem(ModItems.WOODEN_SPEAR.get());
        gen.createHandheldItem(ModItems.STONE_SPEAR.get());
        gen.createHandheldItem(ModItems.COPPER_SPEAR.get());
        gen.createHandheldItem(ModItems.IRON_SPEAR.get());
        gen.createHandheldItem(ModItems.GOLDEN_SPEAR.get());
        gen.createHandheldItem(ModItems.DIAMOND_SPEAR.get());
        gen.createHandheldItem(ModItems.NETHERITE_SPEAR.get());
        
        // Chaos Cubed
        gen.createFlatItem(ModItems.SULFUR_CUBE_BUCKET.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_BOUNCE.get());
        
        // Wilderness Bound
        gen.createFlatItem(ModItems.POPLAR_BOAT.get());
        gen.createFlatItem(ModItems.POPLAR_CHEST_BOAT.get());
        gen.createFlatItem(ModItems.WHITE_CUSHION.get());
        gen.createFlatItem(ModItems.ORANGE_CUSHION.get());
        gen.createFlatItem(ModItems.MAGENTA_CUSHION.get());
        gen.createFlatItem(ModItems.LIGHT_BLUE_CUSHION.get());
        gen.createFlatItem(ModItems.YELLOW_CUSHION.get());
        gen.createFlatItem(ModItems.LIME_CUSHION.get());
        gen.createFlatItem(ModItems.PINK_CUSHION.get());
        gen.createFlatItem(ModItems.GRAY_CUSHION.get());
        gen.createFlatItem(ModItems.LIGHT_GRAY_CUSHION.get());
        gen.createFlatItem(ModItems.CYAN_CUSHION.get());
        gen.createFlatItem(ModItems.PURPLE_CUSHION.get());
        gen.createFlatItem(ModItems.BLUE_CUSHION.get());
        gen.createFlatItem(ModItems.BROWN_CUSHION.get());
        gen.createFlatItem(ModItems.GREEN_CUSHION.get());
        gen.createFlatItem(ModItems.RED_CUSHION.get());
        gen.createFlatItem(ModItems.BLACK_CUSHION.get());
        
        // Miscellaneous
        gen.createFlatItem(ModBlocks.ICICLE.get().asItem());
        gen.createFlatItem(ModBlocks.ICE_CRYSTAL.get().asItem());
        gen.createFlatItem(ModItems.ICE_BALL.get());
        gen.createMusicDisc(ModItems.MUSIC_DISC_FLURRY.get());
    }
}