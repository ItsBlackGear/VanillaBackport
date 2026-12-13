package com.blackgear.vanillabackport.common.integrations;

import com.blackgear.platform.common.integration.BlockIntegration.Event;
import com.blackgear.vanillabackport.common.integrations.dispenser.ArmadilloBrushDispenseBehavior;
import com.blackgear.vanillabackport.common.integrations.dispenser.BoatDispenseBehavior;
import com.blackgear.vanillabackport.common.integrations.dispenser.EggVariantProjectileDispenseBehavior;
import com.blackgear.vanillabackport.common.integrations.dispenser.SulfurCubeBucketDispenseBehavior;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.entities.ModBoatTypes;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public class BlockIntegrations {
    private static void registerFuel(Event event) {
        // Spring to Life
        event.registerFuelItem(ModBlocks.SHORT_DRY_GRASS.get(), 100);
        event.registerFuelItem(ModBlocks.TALL_DRY_GRASS.get(), 100);
        event.registerFuelItem(ModBlocks.LEAF_LITTER.get(), 100);
        
        // Miscellaneous
        event.registerFuelItem(ModItemTags.WOOL_STAIRS, 100);
        event.registerFuelItem(ModItemTags.WOOL_SLABS, 100);
        event.registerFuelItem(ModItemTags.CUSHIONS, 200);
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
    
    private static void registerStrippables(Event event) {
        // The Garden Awakens
        event.registerStrippableBlock(ModBlocks.PALE_OAK_LOG.get(), ModBlocks.STRIPPED_PALE_OAK_LOG.get());
        event.registerStrippableBlock(ModBlocks.PALE_OAK_WOOD.get(), ModBlocks.STRIPPED_PALE_OAK_WOOD.get());
        
        // Wilderness Bound
        event.registerStrippableBlock(ModBlocks.POPLAR_LOG.get(), ModBlocks.STRIPPED_POPLAR_LOG.get());
        event.registerStrippableBlock(ModBlocks.POPLAR_WOOD.get(), ModBlocks.STRIPPED_POPLAR_WOOD.get());
    }
    
    private static void applyWaxableBlocks(Map<Block, Block> waxables) {
        if (waxables.isEmpty()) {
            return;
        }

        Supplier<BiMap<Block, Block>> originalWaxables = HoneycombItem.WAXABLES;
        HoneycombItem.WAXABLES = Suppliers.memoize(() -> mergeBlockMapping(originalWaxables.get(), waxables));
        HoneycombItem.WAX_OFF_BY_BLOCK = Suppliers.memoize(() -> HoneycombItem.WAXABLES.get().inverse());
    }

    @SuppressWarnings("unchecked")
    private static void applyOxidizableBlocks(Map<Block, Block> oxidizables) {
        if (oxidizables.isEmpty()) {
            return;
        }

        try {
            java.lang.reflect.Field delegateField = WeatheringCopper.NEXT_BY_BLOCK.getClass().getDeclaredField("delegate");
            delegateField.setAccessible(true);
            Supplier<BiMap<Block, Block>> originalOxidizables = (Supplier<BiMap<Block, Block>>) delegateField.get(WeatheringCopper.NEXT_BY_BLOCK);
            com.google.common.base.Supplier<BiMap<Block, Block>> merged = () -> mergeBlockMapping(originalOxidizables.get(), oxidizables);
            delegateField.set(WeatheringCopper.NEXT_BY_BLOCK, merged);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to register oxidizable copper blocks", e);
        }
    }

    private static BiMap<Block, Block> mergeBlockMapping(BiMap<Block, Block> original, Map<Block, Block> additions) {
        BiMap<Block, Block> merged = HashBiMap.create(original);
        additions.forEach((from, to) -> {
            try {
                merged.put(from, to);
            } catch (IllegalArgumentException ignored) {
                // Already mapped, keep the existing entry.
            }
        });
        return merged;
    }

    private static void registerWaxables(Event event) {
        Map<Block, Block> waxables = new LinkedHashMap<>();
        waxables.put(ModBlocks.COPPER_BULB.get(), ModBlocks.WAXED_COPPER_BULB.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_BULB.get(), ModBlocks.WAXED_EXPOSED_COPPER_BULB.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_BULB.get(), ModBlocks.WAXED_WEATHERED_COPPER_BULB.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_BULB.get(), ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get());
        
        waxables.put(ModBlocks.CHISELED_COPPER.get(), ModBlocks.WAXED_CHISELED_COPPER.get());
        waxables.put(ModBlocks.EXPOSED_CHISELED_COPPER.get(), ModBlocks.WAXED_EXPOSED_CHISELED_COPPER.get());
        waxables.put(ModBlocks.WEATHERED_CHISELED_COPPER.get(), ModBlocks.WAXED_WEATHERED_CHISELED_COPPER.get());
        waxables.put(ModBlocks.OXIDIZED_CHISELED_COPPER.get(), ModBlocks.WAXED_OXIDIZED_CHISELED_COPPER.get());
        
        waxables.put(ModBlocks.COPPER_GRATE.get(), ModBlocks.WAXED_COPPER_GRATE.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_GRATE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GRATE.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_GRATE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GRATE.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_GRATE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GRATE.get());
        
        waxables.put(ModBlocks.COPPER_DOOR.get(), ModBlocks.WAXED_COPPER_DOOR.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_DOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_DOOR.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_DOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_DOOR.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_DOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_DOOR.get());
        
        waxables.put(ModBlocks.COPPER_TRAPDOOR.get(), ModBlocks.WAXED_COPPER_TRAPDOOR.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get(), ModBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get());
        
        waxables.put(ModBlocks.COPPER_CHEST.get(), ModBlocks.WAXED_COPPER_CHEST.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_CHEST.get(), ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_CHEST.get(), ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_CHEST.get(), ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get());
        
        waxables.put(ModBlocks.COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_COPPER_GOLEM_STATUE.get());
        waxables.put(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get());
        waxables.put(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get());
        waxables.put(ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get(), ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        if (VanillaBackport.COMMON_CONFIG.hasWeatheringLightningRods.get()) {
            waxables.put(Blocks.LIGHTNING_ROD, ModBlocks.WAXED_LIGHTNING_ROD.get());
            waxables.put(ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WAXED_EXPOSED_LIGHTNING_ROD.get());
            waxables.put(ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.WAXED_WEATHERED_LIGHTNING_ROD.get());
            waxables.put(ModBlocks.OXIDIZED_LIGHTNING_ROD.get(), ModBlocks.WAXED_OXIDIZED_LIGHTNING_ROD.get());
        }
        
        ModBlocks.COPPER_LANTERN.waxedMapping().forEach((from, to) -> waxables.put(from.get(), to.get()));
        ModBlocks.COPPER_BARS.waxedMapping().forEach((from, to) -> waxables.put(from.get(), to.get()));
        ModBlocks.COPPER_CHAIN.waxedMapping().forEach((from, to) -> waxables.put(from.get(), to.get()));

        waxables.forEach(event::registerWaxableBlock);
        applyWaxableBlocks(waxables);
    }
    
    private static void registerOxidables(Event event) {
        Map<Block, Block> oxidizables = new LinkedHashMap<>();
        oxidizables.put(ModBlocks.COPPER_BULB.get(), ModBlocks.EXPOSED_COPPER_BULB.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_BULB.get(), ModBlocks.WEATHERED_COPPER_BULB.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_BULB.get(), ModBlocks.OXIDIZED_COPPER_BULB.get());
        
        oxidizables.put(ModBlocks.CHISELED_COPPER.get(), ModBlocks.EXPOSED_CHISELED_COPPER.get());
        oxidizables.put(ModBlocks.EXPOSED_CHISELED_COPPER.get(), ModBlocks.WEATHERED_CHISELED_COPPER.get());
        oxidizables.put(ModBlocks.WEATHERED_CHISELED_COPPER.get(), ModBlocks.OXIDIZED_CHISELED_COPPER.get());
        
        oxidizables.put(ModBlocks.COPPER_GRATE.get(), ModBlocks.EXPOSED_COPPER_GRATE.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_GRATE.get(), ModBlocks.WEATHERED_COPPER_GRATE.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_GRATE.get(), ModBlocks.OXIDIZED_COPPER_GRATE.get());
        
        oxidizables.put(ModBlocks.COPPER_DOOR.get(), ModBlocks.EXPOSED_COPPER_DOOR.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_DOOR.get(), ModBlocks.WEATHERED_COPPER_DOOR.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_DOOR.get(), ModBlocks.OXIDIZED_COPPER_DOOR.get());
        
        oxidizables.put(ModBlocks.COPPER_TRAPDOOR.get(), ModBlocks.EXPOSED_COPPER_TRAPDOOR.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_TRAPDOOR.get(), ModBlocks.WEATHERED_COPPER_TRAPDOOR.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_TRAPDOOR.get(), ModBlocks.OXIDIZED_COPPER_TRAPDOOR.get());
        
        oxidizables.put(ModBlocks.COPPER_CHEST.get(), ModBlocks.EXPOSED_COPPER_CHEST.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_CHEST.get(), ModBlocks.WEATHERED_COPPER_CHEST.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_CHEST.get(), ModBlocks.OXIDIZED_COPPER_CHEST.get());
        
        oxidizables.put(ModBlocks.COPPER_GOLEM_STATUE.get(), ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get());
        oxidizables.put(ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(), ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get());
        oxidizables.put(ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(), ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get());
        
        if (VanillaBackport.COMMON_CONFIG.hasWeatheringLightningRods.get()) {
            oxidizables.put(Blocks.LIGHTNING_ROD, ModBlocks.EXPOSED_LIGHTNING_ROD.get());
            oxidizables.put(ModBlocks.EXPOSED_LIGHTNING_ROD.get(), ModBlocks.WEATHERED_LIGHTNING_ROD.get());
            oxidizables.put(ModBlocks.WEATHERED_LIGHTNING_ROD.get(), ModBlocks.OXIDIZED_LIGHTNING_ROD.get());
        }
        
        ModBlocks.COPPER_LANTERN.weatheringMapping().forEach((from, to) -> oxidizables.put(from.get(), to.get()));
        ModBlocks.COPPER_BARS.weatheringMapping().forEach((from, to) -> oxidizables.put(from.get(), to.get()));
        ModBlocks.COPPER_CHAIN.weatheringMapping().forEach((from, to) -> oxidizables.put(from.get(), to.get()));

        oxidizables.forEach(event::registerOxidableBlock);
        applyOxidizableBlocks(oxidizables);
    }
    
    private static void registerDispensables(Event event) {
        // Armored Paws
        event.registerDispenserBehavior(Items.BRUSH, new ArmadilloBrushDispenseBehavior());
        
        // The Garden Awakens
        event.registerDispenserBehavior(ModItems.PALE_OAK_BOAT.get(), new BoatDispenseBehavior(ModBoatTypes.PALE_OAK));
        event.registerDispenserBehavior(ModItems.PALE_OAK_CHEST_BOAT.get(), new BoatDispenseBehavior(ModBoatTypes.PALE_OAK, true));
        
        // Spring to Life
        event.registerDispenserBehavior(ModItems.BLUE_EGG.get(), new EggVariantProjectileDispenseBehavior(ChickenVariants.COLD));
        event.registerDispenserBehavior(ModItems.BROWN_EGG.get(), new EggVariantProjectileDispenseBehavior(ChickenVariants.WARM));
        
        // Chaos Cubed
        event.registerDispenserBehavior(ModItems.SULFUR_CUBE_BUCKET.get(), new SulfurCubeBucketDispenseBehavior());
        
        // Wilderness Bound
        event.registerDispenserBehavior(ModItems.POPLAR_BOAT.get(), new BoatDispenseBehavior(ModBoatTypes.POPLAR));
        event.registerDispenserBehavior(ModItems.POPLAR_CHEST_BOAT.get(), new BoatDispenseBehavior(ModBoatTypes.POPLAR, true));
    }
    
    public static void bootstrap(Event event) {
        registerFuel(event);
        registerFlammables(event);
        registerCompostables(event);
        registerStrippables(event);
        registerWaxables(event);
        registerOxidables(event);
        registerDispensables(event);
    }
}