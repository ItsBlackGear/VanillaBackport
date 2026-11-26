package com.blackgear.vanillabackport.data.server.loot;

import com.blackgear.vanillabackport.common.level.loot.functions.SetOminousBottleAmplifierFunction;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModEnchantments;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import com.blackgear.vanillabackport.core.data.tags.ModStructureTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.StructureTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.functions.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiConsumer;

public class ChestLootGenerator extends SimpleFabricLootTableProvider {
    public ChestLootGenerator(FabricDataOutput output) {
        super(output, LootContextParamSets.CHEST);
    }
    
    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> output) {
        output.accept(ModBuiltInLootTables.ABANDONED_CAMP_BARREL,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(UniformGenerator.between(4, 8))
                        .add(LootItem.lootTableItem(Items.ARROW).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.BONE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
                        .add(LootItem.lootTableItem(Items.BOWL).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.BREAD).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.COAL).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
                        .add(LootItem.lootTableItem(Items.COBWEB).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.GLASS_BOTTLE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.LEATHER).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.RABBIT_HIDE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.STRING).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.WHEAT).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.WHITE_CANDLE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(ModItems.WHITE_CUSHION.get()).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(ModBlocks.STRAW_BED.get()).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.BUNDLE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.WOODEN_AXE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.FISHING_ROD).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                )
        );
        output.accept(ModBuiltInLootTables.ABANDONED_CAMP_COMMON_CHEST,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(UniformGenerator.between(4, 6))
                        .add(LootItem.lootTableItem(Items.ARROW).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(4))))
                        .add(LootItem.lootTableItem(Items.MAP).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.BONE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
                        .add(LootItem.lootTableItem(Items.COBWEB).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.COMPASS).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.MAP).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.GUNPOWDER).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))))
                        .add(LootItem.lootTableItem(Items.FISHING_ROD).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.FLINT_AND_STEEL).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.GLASS_BOTTLE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.LEAD).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                        .add(LootItem.lootTableItem(Items.LEATHER).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.BUNDLE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.RABBIT_HIDE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.SADDLE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.WHITE_CANDLE).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(2))
                        .add(LootItem.lootTableItem(Items.BOW).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.SPYGLASS).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.SHEARS).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_BAMBOO_JUNGLE_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.bamboo_camp_map",
                                Biomes.BAMBOO_JUNGLE
                            )
                        ).add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_CHERRY_GROVE_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.cherry_grove_camp_map",
                                Biomes.CHERRY_GROVE
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_BIRCH_FOREST_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.birch_forest_camp_map",
                                Biomes.BIRCH_FOREST
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_DAPPLED_FOREST_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.dappled_forest_camp_map",
                                ModBiomes.DAPPLED_FOREST
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_FLOWER_FOREST_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.flower_forest_camp_map",
                                Biomes.FLOWER_FOREST
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_PALE_GARDEN_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.pale_garden_camp_map",
                                ModBiomes.PALE_GARDEN
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_SWAMP_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.swamp_camp_map",
                                Biomes.SWAMP
                            )
                        )
                        .add(
                            this.explorationMapItemExcludingBiome(
                                ModStructureTags.ON_ABANDONED_CAMP_WINDSWEPT_FOREST_MAPS,
                                MapDecoration.Type.BANNER_WHITE,
                                "filled_map.windswept_forest_camp_map",
                                Biomes.WINDSWEPT_FOREST
                            )
                        )
                )
        );
        output.accept(ModBuiltInLootTables.ABANDONED_CAMP_SECRET_CHEST,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(2))
                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(
                            LootItem.lootTableItem(Items.POTION)
                                .setWeight(1)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                                .apply(SetPotionFunction.setPotion(Potions.HEALING))
                        )
                        .add(
                            LootItem.lootTableItem(Items.POTION)
                                .setWeight(1)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                                .apply(SetPotionFunction.setPotion(Potions.LEAPING))
                        )
                        .add(
                            LootItem.lootTableItem(Items.POTION)
                                .setWeight(1)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                                .apply(SetPotionFunction.setPotion(Potions.NIGHT_VISION))
                        )
                        .add(
                            LootItem.lootTableItem(Items.POTION)
                                .setWeight(1)
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                                .apply(SetPotionFunction.setPotion(Potions.SWIFTNESS))
                        )
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(UniformGenerator.between(4, 6))
                        .add(LootItem.lootTableItem(Items.MAP).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.COPPER_INGOT).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(UniformGenerator.between(0, 1))
                        .add(LootItem.lootTableItem(Items.IRON_AXE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.IRON_BOOTS).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                        .add(LootItem.lootTableItem(Items.IRON_LEGGINGS).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                )
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(this.explorationMapItem(ModStructureTags.ON_ANCIENT_CITY_MAPS, MapDecoration.Type.BLUE_MARKER))
//                        .add(this.explorationMapItem(StructureTags.ON_TRIAL_CHAMBERS_MAPS, MapDecorationTypes.TRIAL_CHAMBERS))
                        .add(this.explorationMapItem(ModStructureTags.ON_MINESHAFT_MAPS, MapDecoration.Type.BANNER_BROWN))
                        .add(this.explorationMapItem(ModStructureTags.ON_DESERT_PYRAMID_MAPS, MapDecoration.Type.BANNER_YELLOW))
                        .add(this.explorationMapItem(ModStructureTags.ON_JUNGLE_EXPLORER_MAPS, MapDecoration.Type.BANNER_GREEN))
                        .add(this.explorationMapItem(ModStructureTags.ON_OCEAN_RUIN_WARM_MAPS, MapDecoration.Type.BANNER_LIGHT_GRAY))
                        .add(this.explorationMapItem(StructureTags.ON_WOODLAND_EXPLORER_MAPS, MapDecoration.Type.MANSION))
                )
        );
        
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_CORRIDOR_DISPENSER,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))))
                )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_WATER_DISPENSER,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.WATER_BUCKET).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
                )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_CHAMBER_DISPENSER,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.WATER_BUCKET).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(4))
                        .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))).setWeight(4))
                        .add(LootItem.lootTableItem(Items.SNOWBALL).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))).setWeight(6))
                        .add(LootItem.lootTableItem(Items.EGG).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))).setWeight(2))
                        .add(LootItem.lootTableItem(Items.FIRE_CHARGE).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))).setWeight(6))
                        .add(
                            LootItem.lootTableItem(Items.SPLASH_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.SLOWNESS))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.SPLASH_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.POISON))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.SPLASH_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.WEAKNESS))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.LINGERING_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.SLOWNESS))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.LINGERING_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.POISON))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.LINGERING_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.WEAKNESS))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                        .add(
                            LootItem.lootTableItem(Items.LINGERING_POTION)
                                .apply(SetPotionFunction.setPotion(Potions.HEALING))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))
                                .setWeight(1)
                        )
                )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_CORRIDOR_POT, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootItem.lootTableItem(Items.EMERALD).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))).setWeight(125))
                .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 8))).setWeight(100))
                .add(LootItem.lootTableItem(Items.IRON_INGOT).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(100))
                .add(LootItem.lootTableItem(ModItems.TRIAL_KEY.get()).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(10))
//                .add(LootItem.lootTableItem(Items.MUSIC_DISC_CREATOR_MUSIC_BOX).setWeight(5)) // TODO
                .add(LootItem.lootTableItem(Items.DIAMOND).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(5))
                .add(LootItem.lootTableItem(Items.EMERALD_BLOCK).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(5))
                .add(LootItem.lootTableItem(Items.DIAMOND_BLOCK).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(1))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_SUPPLY, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(3, 5))
                .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 14))).setWeight(2))
                .add(LootItem.lootTableItem(Items.TIPPED_ARROW)
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))
                    .apply(SetPotionFunction.setPotion(Potions.POISON))
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.TIPPED_ARROW)
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))
                    .apply(SetPotionFunction.setPotion(Potions.SLOWNESS))
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.BAKED_POTATO).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4))).setWeight(2))
                .add(LootItem.lootTableItem(Items.GLOW_BERRIES).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 10))).setWeight(2))
                .add(LootItem.lootTableItem(Items.ACACIA_PLANKS).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))).setWeight(1))
                .add(LootItem.lootTableItem(Items.MOSS_BLOCK).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))).setWeight(1))
                .add(LootItem.lootTableItem(Items.BONE_MEAL).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))).setWeight(1))
                .add(LootItem.lootTableItem(Items.TUFF).apply(SetItemCountFunction.setCount(UniformGenerator.between(5, 10))).setWeight(1))
                .add(LootItem.lootTableItem(Items.TORCH).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))).setWeight(1))
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2)))
                    .apply(SetPotionFunction.setPotion(Potions.REGENERATION))
                )
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2)))
                    .apply(SetPotionFunction.setPotion(Potions.STRENGTH))
                )
                .add(LootItem.lootTableItem(Items.STONE_PICKAXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(2)
                )
                .add(LootItem.lootTableItem(Items.MILK_BUCKET).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_ENTRANCE, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(2, 3))
                .add(LootItem.lootTableItem(ModItems.TRIAL_KEY.get()).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(1))
                .add(LootItem.lootTableItem(Items.STICK).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5))).setWeight(5))
                .add(LootItem.lootTableItem(Items.WOODEN_AXE).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(10))
                .add(LootItem.lootTableItem(Items.HONEYCOMB).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 8))).setWeight(10))
                .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(UniformGenerator.between(5, 10))).setWeight(10))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_INTERSECTION, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(1, 3))
                .add(LootItem.lootTableItem(Items.DIAMOND_BLOCK).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))).setWeight(1))
                .add(LootItem.lootTableItem(Items.EMERALD_BLOCK).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))).setWeight(5))
                .add(LootItem.lootTableItem(Items.DIAMOND_AXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.1F, 0.5F)))
                    .setWeight(5)
                )
                .add(LootItem.lootTableItem(Items.DIAMOND_PICKAXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.1F, 0.5F)))
                    .setWeight(5)
                )
                .add(LootItem.lootTableItem(Items.DIAMOND).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(10))
                .add(LootItem.lootTableItem(Items.CAKE).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))).setWeight(20))
                .add(LootItem.lootTableItem(Items.AMETHYST_SHARD).apply(SetItemCountFunction.setCount(UniformGenerator.between(8, 20))).setWeight(20))
                .add(LootItem.lootTableItem(Items.IRON_BLOCK).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(20))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_INTERSECTION_BARREL, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(1, 3))
                .add(LootItem.lootTableItem(Items.DIAMOND_AXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.4F, 0.9F)))
                    .apply(EnchantRandomlyFunction.randomApplicableEnchantment())
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.DIAMOND_PICKAXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.DIAMOND).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))).setWeight(1))
                .add(LootItem.lootTableItem(Items.COMPASS)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.BUCKET).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(1))
                .add(LootItem.lootTableItem(Items.GOLDEN_AXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(4)
                )
                .add(LootItem.lootTableItem(Items.GOLDEN_PICKAXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(4)
                )
                .add(LootItem.lootTableItem(Items.BAMBOO_PLANKS).apply(SetItemCountFunction.setCount(UniformGenerator.between(5, 15))).setWeight(10))
                .add(LootItem.lootTableItem(Items.BAKED_POTATO).apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 10))).setWeight(10))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_CORRIDOR, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(1, 3))
                .add(LootItem.lootTableItem(Items.IRON_AXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.4F, 0.9F)))
                    .apply(EnchantRandomlyFunction.randomApplicableEnchantment())
                    .setWeight(1)
                )
                .add(LootItem.lootTableItem(Items.HONEYCOMB).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 8))).setWeight(1))
                .add(LootItem.lootTableItem(Items.STONE_AXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(2)
                )
                .add(LootItem.lootTableItem(Items.STONE_PICKAXE)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                    .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.8F)))
                    .setWeight(2)
                )
                .add(LootItem.lootTableItem(Items.ENDER_PEARL).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))).setWeight(2))
                .add(LootItem.lootTableItem(Items.BAMBOO_HANGING_SIGN).apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))).setWeight(2))
                .add(LootItem.lootTableItem(Items.BAMBOO_PLANKS).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))).setWeight(2))
                .add(LootItem.lootTableItem(Items.SCAFFOLDING).apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 10))).setWeight(2))
                .add(LootItem.lootTableItem(Items.TORCH).apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))).setWeight(2))
                .add(LootItem.lootTableItem(Items.TUFF).apply(SetItemCountFunction.setCount(UniformGenerator.between(8, 20))).setWeight(3))
            )
        );
        
        output.accept(ModBuiltInLootTables.SPAWNER_TRIAL_CHAMBER_KEY, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(ModItems.TRIAL_KEY.get()))
            )
        );
        output.accept(ModBuiltInLootTables.SPAWNER_TRIAL_CHAMBER_CONSUMABLES, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.COOKED_CHICKEN).setWeight(3).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))))
                .add(LootItem.lootTableItem(Items.BREAD).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                .add(LootItem.lootTableItem(Items.BAKED_POTATO).setWeight(2).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.REGENERATION))
                )
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.SWIFTNESS))
                )
            )
        );
        output.accept(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(ModItems.OMINOUS_TRIAL_KEY.get()))
            )
        );
        output.accept(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.COOKED_BEEF).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                .add(LootItem.lootTableItem(Items.BAKED_POTATO).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                .add(LootItem.lootTableItem(Items.GOLDEN_CARROT).setWeight(2).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.REGENERATION))
                )
                .add(LootItem.lootTableItem(Items.POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.STRENGTH))
                )
            )
        );
        output.accept(ModBuiltInLootTables.SPAWNER_TRIAL_ITEMS_TO_DROP_WHEN_OMINOUS, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
//                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
//                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
//                    .apply(SetPotionFunction.setPotion(Potions.WIND_CHARGED))
//                )
//                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
//                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
//                    .apply(SetPotionFunction.setPotion(Potions.OOZING))
//                )
//                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
//                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
//                    .apply(SetPotionFunction.setPotion(Potions.WEAVING))
//                )
//                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
//                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
//                    .apply(SetPotionFunction.setPotion(Potions.INFESTED))
//                )
                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.STRENGTH))
                )
                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.SWIFTNESS))
                )
                .add(LootItem.lootTableItem(Items.LINGERING_POTION)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.SLOW_FALLING))
                )
            )
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.ARROW).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))))
                .add(LootItem.lootTableItem(Items.ARROW)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.POISON))
                )
                .add(LootItem.lootTableItem(Items.ARROW)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.STRONG_SLOWNESS))
                )
                .add(LootItem.lootTableItem(Items.FIRE_CHARGE).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                .add(LootItem.lootTableItem(ModItems.WIND_CHARGE.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
            )
        );
        
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.EMERALD).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                .add(LootItem.lootTableItem(Items.SHIELD).setWeight(3).apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 1.0F))))
                .add(LootItem.lootTableItem(Items.BOW).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(5.0F, 15.0F))))
                .add(LootItem.lootTableItem(Items.CROSSBOW).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(5.0F, 20.0F))))
                .add(LootItem.lootTableItem(Items.IRON_AXE).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(0.0F, 10.0F))))
                .add(LootItem.lootTableItem(Items.IRON_CHESTPLATE).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(0.0F, 10.0F))))
                .add(LootItem.lootTableItem(Items.GOLDEN_CARROT).setWeight(2).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                .add(LootItem.lootTableItem(Items.BOOK)
                    .setWeight(2)
                    .apply(new EnchantRandomlyFunction.Builder()
                        .withEnchantment(Enchantments.RIPTIDE)
                        .withEnchantment(Enchantments.LOYALTY)
                        .withEnchantment(Enchantments.CHANNELING)
                        .withEnchantment(Enchantments.IMPALING)
                        .withEnchantment(Enchantments.MENDING)
                    )
                )
                .add(LootItem.lootTableItem(Items.DIAMOND_CHESTPLATE).setWeight(1).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(5.0F, 15.0F))))
                .add(LootItem.lootTableItem(Items.DIAMOND_AXE).setWeight(1).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(5.0F, 15.0F))))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_COMMON, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.ARROW).setWeight(4).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 8.0F))))
                .add(LootItem.lootTableItem(Items.TIPPED_ARROW)
                    .setWeight(4)
                    .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 8.0F)))
                    .apply(SetPotionFunction.setPotion(Potions.POISON))
                )
                .add(LootItem.lootTableItem(Items.EMERALD).setWeight(4).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))))
                .add(LootItem.lootTableItem(ModItems.WIND_CHARGE.get()).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))
                .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 4.0F))))
                .add(LootItem.lootTableItem(Items.HONEY_BOTTLE).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                .add(LootItem.lootTableItem(ModItems.OMINOUS_BOTTLE.get())
                    .setWeight(2)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetOminousBottleAmplifierFunction.setAmplifier(UniformGenerator.between(0.0F, 1.0F)))
                )
                .add(LootItem.lootTableItem(ModItems.WIND_CHARGE.get()).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 12.0F))))
                .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(1).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_UNIQUE, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(4))
                .add(LootItem.lootTableItem(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)) //TODO
                .add(LootItem.lootTableItem(Items.CREEPER_BANNER_PATTERN).setWeight(2)) //TODO
                .add(LootItem.lootTableItem(Items.MUSIC_DISC_OTHERSIDE).setWeight(2)) //TODO
                .add(LootItem.lootTableItem(Items.TRIDENT).setWeight(1))
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_RARE).setWeight(8))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_COMMON).setWeight(2))
            )
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(1.0F, 3.0F))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_COMMON))
            )
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .when(LootItemRandomChanceCondition.randomChance(0.25F))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_UNIQUE))
            )
        );
        
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.EMERALD_BLOCK).setWeight(5))
                .add(LootItem.lootTableItem(Items.IRON_BLOCK).setWeight(4))
                .add(LootItem.lootTableItem(Items.CROSSBOW).setWeight(4).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(5.0F, 20.0F))))
                .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(3))
                .add(LootItem.lootTableItem(Items.DIAMOND_AXE).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(10.0F, 20.0F))))
                .add(LootItem.lootTableItem(Items.DIAMOND_CHESTPLATE).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(10.0F, 20.0F))))
                .add(LootItem.lootTableItem(Items.BOOK)
                    .setWeight(2)
                    .apply(new EnchantRandomlyFunction.Builder()
                        .withEnchantment(Enchantments.KNOCKBACK)
                        .withEnchantment(Enchantments.PUNCH_ARROWS)
                        .withEnchantment(Enchantments.SMITE)
                        .withEnchantment(Enchantments.MOB_LOOTING)
                        .withEnchantment(Enchantments.MULTISHOT)
                    )
                )
                .add(LootItem.lootTableItem(Items.BOOK)
                    .setWeight(2)
                    .apply(new EnchantRandomlyFunction.Builder()
                        .withEnchantment(ModEnchantments.BREACH.get())
                        .withEnchantment(ModEnchantments.DENSITY.get())
                    )
                )
                .add(LootItem.lootTableItem(Items.BOOK)
                    .setWeight(2)
                    .apply(new EnchantRandomlyFunction.Builder()
                        .withEnchantment(ModEnchantments.WIND_BURST.get())
                    )
                )
                .add(LootItem.lootTableItem(Items.DIAMOND_BLOCK).setWeight(1))
                
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.EMERALD).setWeight(5).apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 10.0F))))
                .add(LootItem.lootTableItem(ModItems.WIND_CHARGE.get()).setWeight(4).apply(SetItemCountFunction.setCount(UniformGenerator.between(8.0F, 12.0F))))
                .add(LootItem.lootTableItem(Items.TIPPED_ARROW).setWeight(3).apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 12.0F))).apply(SetPotionFunction.setPotion(Potions.STRONG_SLOWNESS)))
                .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(2).apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 3.0F))))
                .add(LootItem.lootTableItem(ModItems.OMINOUS_BOTTLE.get())
                    .setWeight(1)
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetOminousBottleAmplifierFunction.setAmplifier(UniformGenerator.between(2.0F, 4.0F)))
                )
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE).setWeight(3))
                .add(LootItem.lootTableItem(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)) //TODO
                .add(LootItem.lootTableItem(Items.CREEPER_BANNER_PATTERN).setWeight(2)) //TODO
                .add(LootItem.lootTableItem(Items.MUSIC_DISC_OTHERSIDE).setWeight(2)) //TODO
                .add(LootItem.lootTableItem(Items.NETHERITE_BLOCK).setWeight(1)) //TODO
            )
        );
        output.accept(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS, LootTable.lootTable()
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE).setWeight(8))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON).setWeight(2))
            )
            .withPool(LootPool.lootPool()
                .setRolls(UniformGenerator.between(1.0F, 3.0F))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON))
            )
            .withPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .when(LootItemRandomChanceCondition.randomChance(0.25F))
                .add(LootTableReference.lootTableReference(ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE))
            )
        );
    }
    
    private LootPoolSingletonContainer.Builder<?> explorationMapItemExcludingBiome(TagKey<Structure> structureTag, MapDecoration.Type decoration, String translationKey, ResourceKey<Biome> excludedBiome) {
        return this.explorationMapItem(structureTag, decoration, translationKey).when(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiome(excludedBiome)).invert());
    }
    
    private LootPoolSingletonContainer.Builder<?> explorationMapItem(TagKey<Structure> structureTag, MapDecoration.Type decoration) {
        return this.explorationMapItem(structureTag, decoration, null);
    }
    
    private LootPoolSingletonContainer.Builder<?> explorationMapItem(TagKey<Structure> structureTag, MapDecoration.Type decoration, @Nullable String translationKey) {
        var entry = LootItem.lootTableItem(Items.MAP).setWeight(1);
        
        entry.apply(ExplorationMapFunction.makeExplorationMap().setDestination(structureTag).setMapDecoration(decoration).setZoom((byte)1).setSkipKnownStructures(true));
        
        if (translationKey != null) {
            entry = entry.apply(SetNameFunction.setName(Component.translatable(translationKey)));
        }
        
        return entry;
    }
}