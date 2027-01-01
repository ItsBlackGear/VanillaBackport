package com.blackgear.vanillabackport.common.integrations;

import com.blackgear.platform.common.integration.BlockIntegration.Event;
import com.blackgear.platform.common.integration.PotionBrewing;
import com.blackgear.vanillabackport.common.api.extensions.entity.mounts.ModBoatTypes;
import com.blackgear.vanillabackport.common.integrations.dispenser.ArmadilloBrushDispenseBehavior;
import com.blackgear.vanillabackport.common.integrations.dispenser.EggVariantProjectileDispenseBehavior;
import com.blackgear.vanillabackport.common.integrations.dispenser.SulfurCubeBucketDispenseBehavior;
import com.blackgear.vanillabackport.common.level.block_entities.TrialSpawnerBlockEntity;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.common.level.entities.projectile.IceBall;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.common.registries.items.ModPotions;
import com.blackgear.vanillabackport.core.ModChecker;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.core.dispenser.BoatDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

public class BlockIntegrations {
    private static void registerFuel(Event event) {
        // The Garden Awakens
        event.registerFuelItem(ModBlocks.PALE_OAK_SAPLING.get(), 100);
        
        // Spring to Life
        event.registerFuelItem(ModBlocks.SHORT_DRY_GRASS.get(), 100);
        event.registerFuelItem(ModBlocks.TALL_DRY_GRASS.get(), 100);
        event.registerFuelItem(ModBlocks.LEAF_LITTER.get(), 100);
        
        // Copper Age
        event.registerFuelItem(ModBlocks.OAK_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.BIRCH_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.SPRUCE_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.JUNGLE_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.ACACIA_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.DARK_OAK_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.MANGROVE_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.BAMBOO_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.CHERRY_SHELF.get(), 300);
        event.registerFuelItem(ModBlocks.PALE_OAK_SHELF.get(), 300);
        
        // Wilderness Bound
        event.registerFuelItem(ModBlocks.POPLAR_SAPLING.get(), 100);
        event.registerFuelItem(ModBlocks.POPLAR_SHELF.get(), 300);
        event.registerFuelItem(ModItemTags.WOOL_STAIRS, 100);
        event.registerFuelItem(ModItemTags.WOOL_SLABS, 100);
        event.registerFuelItem(ModItemTags.CUSHIONS, 200);
    }
    
    private static void registerCompostables(Event event) {
        // The Garden Awakens
        event.registerCompostableItem(ModBlocks.PALE_OAK_LEAVES.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.PALE_OAK_SAPLING.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.PALE_MOSS_CARPET.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.PALE_HANGING_MOSS.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.PALE_MOSS_BLOCK.get(), 0.65F);
        event.registerCompostableItem(ModBlocks.OPEN_EYEBLOSSOM.get(), 0.65F);
        event.registerCompostableItem(ModBlocks.CLOSED_EYEBLOSSOM.get(), 0.65F);
        
        // Spring to Life
        event.registerCompostableItem(ModBlocks.BUSH.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.LEAF_LITTER.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.FIREFLY_BUSH.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.WILDFLOWERS.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.CACTUS_FLOWER.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.SHORT_DRY_GRASS.get(), 0.3F);
        event.registerCompostableItem(ModBlocks.TALL_DRY_GRASS.get(), 0.3F);
    }
    
    private static void registerFlammables(Event event) {
        // The Garden Awakens
        event.registerFlammableBlock(ModBlocks.PALE_OAK_PLANKS.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_SLAB.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_FENCE_GATE.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_FENCE.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_STAIRS.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_LOG.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.STRIPPED_PALE_OAK_LOG.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.STRIPPED_PALE_OAK_WOOD.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_WOOD.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_LEAVES.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.PALE_MOSS_BLOCK.get(), 5, 100);
        event.registerFlammableBlock(ModBlocks.PALE_MOSS_CARPET.get(), 5, 100);
        event.registerFlammableBlock(ModBlocks.PALE_HANGING_MOSS.get(), 5, 100);
        event.registerFlammableBlock(ModBlocks.OPEN_EYEBLOSSOM.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.CLOSED_EYEBLOSSOM.get(), 60, 100);
        
        // Spring to Life
        event.registerFlammableBlock(ModBlocks.BUSH.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.FIREFLY_BUSH.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.WILDFLOWERS.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.CACTUS_FLOWER.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.SHORT_DRY_GRASS.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.TALL_DRY_GRASS.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.LEAF_LITTER.get(), 60, 100);
        
        // Copper Age
        event.registerFlammableBlock(ModBlocks.ACACIA_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.BAMBOO_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.BIRCH_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.CHERRY_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.DARK_OAK_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.JUNGLE_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.MANGROVE_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.OAK_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.PALE_OAK_SHELF.get(), 30, 20);
        event.registerFlammableBlock(ModBlocks.SPRUCE_SHELF.get(), 30, 20);
        
        // Wilderness Bound
        event.registerFlammableBlock(ModBlocks.POPLAR_PLANKS.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_SLAB.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_FENCE_GATE.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_FENCE.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_STAIRS.get(), 5, 20);
        event.registerFlammableBlock(ModBlocks.POPLAR_LOG.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.STRIPPED_POPLAR_LOG.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.STRIPPED_POPLAR_WOOD.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.POPLAR_WOOD.get(), 5, 5);
        event.registerFlammableBlock(ModBlocks.RED_POPLAR_LEAVES.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.ORANGE_POPLAR_LEAVES.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.YELLOW_POPLAR_LEAVES.get(), 30, 60);
        
        event.registerFlammableBlock(ModBlocks.RED_SHRUB.get(), 60, 100);
        event.registerFlammableBlock(ModBlocks.STRAW_BED.get(), 30, 60);
        
        event.registerFlammableBlock(ModBlocks.WHITE_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.ORANGE_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.MAGENTA_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIGHT_BLUE_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.YELLOW_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIME_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.PINK_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.GRAY_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIGHT_GRAY_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.CYAN_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.PURPLE_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BLUE_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BROWN_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.GREEN_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.RED_WOOL_STAIRS.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BLACK_WOOL_STAIRS.get(), 30, 60);
        
        event.registerFlammableBlock(ModBlocks.WHITE_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.ORANGE_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.MAGENTA_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIGHT_BLUE_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.YELLOW_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIME_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.PINK_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.GRAY_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.LIGHT_GRAY_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.CYAN_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.PURPLE_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BLUE_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BROWN_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.GREEN_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.RED_WOOL_SLAB.get(), 30, 60);
        event.registerFlammableBlock(ModBlocks.BLACK_WOOL_SLAB.get(), 30, 60);
    }
    
    private static void registerStrippables(Event event) {
        // The Garden Awakens
        event.registerStrippableBlock(ModBlocks.PALE_OAK_LOG.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        event.registerStrippableBlock(ModBlocks.PALE_OAK_WOOD.get(), ModBlocks.STRIPPED_PALE_OAK_WOOD.get());
        
        // Wilderness Bound
        event.registerStrippableBlock(ModBlocks.POPLAR_LOG.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        event.registerStrippableBlock(ModBlocks.POPLAR_WOOD.get(), ModBlocks.STRIPPED_POPLAR_WOOD.get());
    }
    
    private static void registerWaxables(Event event) {
        event.registerWaxableBlock(ModBlocks.COPPER_BULB.get(), ModBlocks.WAXED_COPPER_BULB.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_BULB.get(), ModBlocks.WAXED_EXPOSED_COPPER_BULB.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_BULB.get(), ModBlocks.WAXED_WEATHERED_COPPER_BULB.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_BULB.get(), ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get());
        
        event.registerWaxableBlock(ModBlocks.CHISELED_COPPER.get(), ModBlocks.WAXED_CHISELED_COPPER.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_CHISELED_COPPER.get(), ModBlocks.WAXED_EXPOSED_CHISELED_COPPER.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_CHISELED_COPPER.get(), ModBlocks.WAXED_WEATHERED_CHISELED_COPPER.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_CHISELED_COPPER.get(), ModBlocks.WAXED_OXIDIZED_CHISELED_COPPER.get());
        
        event.registerWaxableBlock(ModBlocks.COPPER_GRATE.get(), ModBlocks.WAXED_COPPER_GRATE.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_GRATE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_GRATE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_GRATE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get());
        
        event.registerWaxableBlock(ModBlocks.COPPER_DOOR.get(), ModBlocks.WAXED_COPPER_DOOR.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_DOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_DOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_DOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get());
        
        event.registerWaxableBlock(ModBlocks.COPPER_TRAPDOOR.get(), ModBlocks.WAXED_COPPER_TRAPDOOR.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get());
        
        event.registerWaxableBlock(ModBlocks.COPPER_CHEST.get(), ModBlocks.WAXED_COPPER_CHEST.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_CHEST.get(), ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_CHEST.get(), ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_CHEST.get(), ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get());
        
        event.registerWaxableBlock(ModBlocks.COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_COPPER_GOLEM_STATUE.get());
        event.registerWaxableBlock(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get());
        event.registerWaxableBlock(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get());
        event.registerWaxableBlock(ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        if (VanillaBackport.COMMON_CONFIG.hasWeatheringLightningRods.get() && !(ModChecker.CAVERNS_AND_CHASMS || ModChecker.FRIENDS_AND_FOES)) {
            event.registerWaxableBlock(Blocks.LIGHTNING_ROD, ModBlocks.WAXED_LIGHTNING_ROD.get());
            event.registerWaxableBlock(ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WAXED_EXPOSED_LIGHTNING_ROD.get());
            event.registerWaxableBlock(ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.WAXED_WEATHERED_LIGHTNING_ROD.get());
            event.registerWaxableBlock(ModBlocks.OXIDIZED_LIGHTNING_ROD.get(), ModBlocks.WAXED_OXIDIZED_LIGHTNING_ROD.get());
        }
        
        ModBlocks.COPPER_LANTERN.waxedMapping().forEach((from, to) -> event.registerWaxableBlock(from.get(), to.get()));
        ModBlocks.COPPER_BARS.waxedMapping().forEach((from, to) -> event.registerWaxableBlock(from.get(), to.get()));
        ModBlocks.COPPER_CHAIN.waxedMapping().forEach((from, to) -> event.registerWaxableBlock(from.get(), to.get()));
    }
    
    private static void registerOxidables(Event event) {
        event.registerOxidableBlock(ModBlocks.COPPER_BULB.get(), ModBlocks.EXPOSED_COPPER_BULB.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_BULB.get(), ModBlocks.WEATHERED_COPPER_BULB.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_BULB.get(), ModBlocks.OXIDIZED_COPPER_BULB.get());
        
        event.registerOxidableBlock(ModBlocks.CHISELED_COPPER.get(), ModBlocks.EXPOSED_CHISELED_COPPER.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_CHISELED_COPPER.get(), ModBlocks.WEATHERED_CHISELED_COPPER.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_CHISELED_COPPER.get(), ModBlocks.OXIDIZED_CHISELED_COPPER.get());
        
        event.registerOxidableBlock(ModBlocks.COPPER_GRATE.get(), ModBlocks.EXPOSED_COPPER_GRATE.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_GRATE.get(), ModBlocks.WEATHERED_COPPER_GRATE.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_GRATE.get(), ModBlocks.OXIDIZED_COPPER_GRATE.get());
        
        event.registerOxidableBlock(ModBlocks.COPPER_DOOR.get(), ModBlocks.EXPOSED_COPPER_DOOR.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_DOOR.get(), ModBlocks.WEATHERED_COPPER_DOOR.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_DOOR.get(), ModBlocks.OXIDIZED_COPPER_DOOR.get());
        
        event.registerOxidableBlock(ModBlocks.COPPER_TRAPDOOR.get(), ModBlocks.EXPOSED_COPPER_TRAPDOOR.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(), ModBlocks.WEATHERED_COPPER_TRAPDOOR.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(), ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get());
        
        event.registerOxidableBlock(ModBlocks.COPPER_CHEST.get(), ModBlocks.EXPOSED_COPPER_CHEST.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_CHEST.get(), ModBlocks.WEATHERED_COPPER_CHEST.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_CHEST.get(), ModBlocks.OXIDIZED_COPPER_CHEST.get());
        
        event.registerOxidableBlock(ModBlocks.COPPER_GOLEM_STATUE.get(), ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get());
        event.registerOxidableBlock(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get());
        event.registerOxidableBlock(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        if (VanillaBackport.COMMON_CONFIG.hasWeatheringLightningRods.get() && !(ModChecker.CAVERNS_AND_CHASMS || ModChecker.FRIENDS_AND_FOES)) {
            event.registerOxidableBlock(Blocks.LIGHTNING_ROD, ModBlocks.EXPOSED_LIGHTNING_ROD.get());
            event.registerOxidableBlock(ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WEATHERED_LIGHTNING_ROD.get());
            event.registerOxidableBlock(ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.OXIDIZED_LIGHTNING_ROD.get());
        }
        
        ModBlocks.COPPER_LANTERN.weatheringMapping().forEach((from, to) -> event.registerOxidableBlock(from.get(), to.get()));
        ModBlocks.COPPER_BARS.weatheringMapping().forEach((from, to) -> event.registerOxidableBlock(from.get(), to.get()));
        ModBlocks.COPPER_CHAIN.weatheringMapping().forEach((from, to) -> event.registerOxidableBlock(from.get(), to.get()));
    }
    
    private static void registerDispensables(Event event) {
        // Armored Paws
        event.registerDispenserBehavior(Items.BRUSH, new ArmadilloBrushDispenseBehavior());
        
        // The Garden Awakens
        event.registerDispenserBehavior(ModItems.PALE_OAK_BOAT.get(), new BoatDispenseItemBehavior(ModBoatTypes.PALE_OAK.get()));
        event.registerDispenserBehavior(ModItems.PALE_OAK_CHEST_BOAT.get(), new BoatDispenseItemBehavior(ModBoatTypes.PALE_OAK.get(), true));
        
        // Spring to Life
        event.registerDispenserBehavior(ModItems.BLUE_EGG.get(), new EggVariantProjectileDispenseBehavior(ChickenVariants.COLD));
        event.registerDispenserBehavior(ModItems.BROWN_EGG.get(), new EggVariantProjectileDispenseBehavior(ChickenVariants.WARM));
        
        // Chaos Cubed
        event.registerDispenserBehavior(ModItems.SULFUR_CUBE_BUCKET.get(), new SulfurCubeBucketDispenseBehavior());
        
        // Wilderness Bound
        event.registerDispenserBehavior(ModItems.POPLAR_BOAT.get(), new BoatDispenseItemBehavior(ModBoatTypes.POPLAR.get()));
        event.registerDispenserBehavior(ModItems.POPLAR_CHEST_BOAT.get(), new BoatDispenseItemBehavior(ModBoatTypes.POPLAR.get(), true));
        
        // Miscellaneous
        event.registerDispenserBehavior(ModItems.ICE_BALL.get(), new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position position, ItemStack stack) {
            return new IceBall(level, position.x(), position.y(), position.z());
            }
        });
    }
    
    private static void registerPotionBrewing(PotionBrewing brewing) {
        brewing.addStartMix(ModItems.ICE_BALL.get(), ModPotions.FREEZING.get());
        brewing.addMix(ModPotions.FREEZING.get(), Items.REDSTONE, ModPotions.LONG_FREEZING.get());
    }
    
    public static void bootstrap(Event event) {
        registerFuel(event);
        registerFlammables(event);
        registerCompostables(event);
        registerStrippables(event);
        registerWaxables(event);
        registerOxidables(event);
        registerDispensables(event);
        event.registerPotionBrewing(BlockIntegrations::registerPotionBrewing);
        event.registerBlockInteraction(context -> {
            Level level = context.getLevel();
            ItemStack stack = context.getItemInHand();
            BlockPos pos = context.getClickedPos();
            BlockState state = level.getBlockState(pos);
            if (level instanceof ServerLevel) {
                if (stack.getItem() instanceof SpawnEggItem egg && level.getBlockEntity(pos) instanceof TrialSpawnerBlockEntity spawner) {
                    EntityType<?> type = egg.getType(stack.getTag());
                    spawner.setEntityId(type, level.getRandom());
                    level.sendBlockUpdated(pos, state, state, 3);
                    level.gameEvent(context.getPlayer(), GameEvent.BLOCK_CHANGE, pos);
                    stack.shrink(1);
                    return InteractionResult.CONSUME;
                }
            }
            
            return InteractionResult.PASS;
        });
    }
}