package com.blackgear.vanillabackport.common.integrations;

import com.blackgear.platform.common.data.LootModifier;
import com.blackgear.vanillabackport.common.level.loot.entity_predicate.RaiderPredicate;
import com.blackgear.vanillabackport.common.level.loot.functions.SetOminousBottleAmplifierFunction;
import com.blackgear.vanillabackport.common.registries.worldgen.ModBiomes;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.List;

public class LootIntegrations implements LootModifier.LootTableModifier {
    public static final LootIntegrations INSTANCE = new LootIntegrations();
    
    private static final List<ResourceLocation> CONTAIN_BUNDLE = List.of(
        BuiltInLootTables.VILLAGE_WEAPONSMITH,
        BuiltInLootTables.VILLAGE_CARTOGRAPHER,
        BuiltInLootTables.VILLAGE_TANNERY,
        BuiltInLootTables.VILLAGE_PLAINS_HOUSE,
        BuiltInLootTables.VILLAGE_TAIGA_HOUSE,
        BuiltInLootTables.VILLAGE_SAVANNA_HOUSE,
        BuiltInLootTables.VILLAGE_SNOWY_HOUSE,
        BuiltInLootTables.VILLAGE_DESERT_HOUSE
    );
    
    private static final List<ResourceLocation> CONTAIN_NAUTILUS_ARMOR = List.of(
        BuiltInLootTables.BURIED_TREASURE,
        BuiltInLootTables.UNDERWATER_RUIN_BIG,
        BuiltInLootTables.UNDERWATER_RUIN_SMALL,
        BuiltInLootTables.SHIPWRECK_SUPPLY,
        BuiltInLootTables.SHIPWRECK_MAP,
        BuiltInLootTables.SHIPWRECK_TREASURE
    );

    @Override
    public void modify(ResourceLocation path, LootModifier.LootTableContext context, boolean builtin) {
        // Tricky Trials
        
        if (path.equals(EntityType.PILLAGER.getDefaultLootTable())) {
            context.addPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(ModItems.OMINOUS_BOTTLE.get())
                    .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                    .apply(SetOminousBottleAmplifierFunction.setAmplifier(UniformGenerator.between(0.0F, 4.0F)))
                )
                .when(
                    LootItemEntityPropertyCondition.hasProperties(
                        LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().subPredicate(RaiderPredicate.CAPTAIN_WITHOUT_RAID)
                    )
                )
            );
        }
        
        // Chase the Skies
        if (path.equals(EntityType.GHAST.getDefaultLootTable()) && VanillaBackport.COMMON_CONFIG.hasTearsMusicDisc.get()) {
            context.addPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(ModItems.MUSIC_DISC_TEARS.get()))
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                .when(DamageSourceCondition.hasDamageSource(
                    DamageSourcePredicate.Builder.damageType()
                        .tag(TagPredicate.is(DamageTypeTags.IS_PROJECTILE))
                        .direct(EntityPredicate.Builder.entity().of(EntityType.FIREBALL))))
                .when(LootItemKilledByPlayerCondition.killedByPlayer()));
        }

        if (path.equals(BuiltInLootTables.PIGLIN_BARTERING) && VanillaBackport.COMMON_CONFIG.hasDriedGhasts.get()) {
            context.addToPool(LootItem.lootTableItem(ModBlocks.DRIED_GHAST.get())
                .setWeight(10)
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))));
        }

        if (path.equals(EntityType.ZOMBIE.getDefaultLootTable()) && VanillaBackport.COMMON_CONFIG.hasLavaChickenMusicDisc.get()) {
            context.addPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(ModItems.MUSIC_DISC_LAVA_CHICKEN.get()))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemEntityPropertyCondition.hasProperties(
                    LootContext.EntityTarget.THIS,
                    EntityPredicate.Builder.entity()
                        .flags(EntityFlagsPredicate.Builder.flags().setIsBaby(true).build())
                        .vehicle(EntityPredicate.Builder.entity().of(EntityType.CHICKEN).build())
                )));
        }

        if (path.equals(BuiltInLootTables.WOODLAND_MANSION) && VanillaBackport.COMMON_CONFIG.hasResinLoot.get()) {
            context.addToPool(1, LootItem.lootTableItem(ModBlocks.RESIN_CLUMP.get())
                .setWeight(50)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F))));
        }

        if (CONTAIN_BUNDLE.contains(path) && VanillaBackport.COMMON_CONFIG.hasBundleLoot.get()) {
            context.addPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.BUNDLE).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))))
                .add(EmptyLootItem.emptyItem().setWeight(2)));
        }

        if (path.equals(BuiltInLootTables.RUINED_PORTAL) && VanillaBackport.COMMON_CONFIG.hasLodestoneLoot.get()) {
            context.addPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(LootItem.lootTableItem(Items.LODESTONE).setWeight(2).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F))))
                .add(EmptyLootItem.emptyItem().setWeight(1)));
        }

        if (path.equals(BuiltInLootTables.ABANDONED_MINESHAFT) && VanillaBackport.COMMON_CONFIG.hasBounceMusicDisc.get()) {
            context.addToPool(2, LootItem.lootTableItem(ModItems.MUSIC_DISC_BOUNCE.get())
                .when(LocationCheck.checkLocation(LocationPredicate.Builder.location().setBiome(ModBiomes.SULFUR_CAVES)))
                .setWeight(10));
        }
        
        // GENERATE COPPER HORSE ARMOR
        if (VanillaBackport.COMMON_CONFIG.hasCopperHorseArmorLoot.get()) {
            if (path.equals(BuiltInLootTables.SIMPLE_DUNGEON)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()).setWeight(15));
            }
            
            if (path.equals(BuiltInLootTables.VILLAGE_WEAPONSMITH)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()));
            }
            
            if (path.equals(BuiltInLootTables.END_CITY_TREASURE)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()));
            }
            
            if (path.equals(BuiltInLootTables.NETHER_BRIDGE)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()).setWeight(5));
            }
            
            if (path.equals(BuiltInLootTables.STRONGHOLD_CORRIDOR)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()));
            }
            
            if (path.equals(BuiltInLootTables.JUNGLE_TEMPLE)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()));
            }
            
            if (path.equals(BuiltInLootTables.DESERT_PYRAMID)) {
                context.addToPool(LootItem.lootTableItem(ModItems.COPPER_HORSE_ARMOR.get()).setWeight(15));
            }
        }
        
        if (CONTAIN_NAUTILUS_ARMOR.contains(path) && VanillaBackport.COMMON_CONFIG.hasNautilusArmorLoot.get()) {
            context.addPool(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .add(
                    EmptyLootItem.emptyItem()
                        .setWeight(148)
                ).add(
                    LootItem.lootTableItem(ModItems.COPPER_NAUTILUS_ARMOR.get())
                        .setWeight(20)
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                ).add(
                    LootItem.lootTableItem(ModItems.IRON_NAUTILUS_ARMOR.get())
                        .setWeight(10)
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                ).add(
                    LootItem.lootTableItem(ModItems.GOLDEN_NAUTILUS_ARMOR.get())
                        .setWeight(5)
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                ).add(
                    LootItem.lootTableItem(ModItems.DIAMOND_NAUTILUS_ARMOR.get())
                        .setWeight(2)
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                )
            );
        }
        
        if (VanillaBackport.COMMON_CONFIG.hasCopperToolSet.get()) {
            if (path.equals(ModBuiltInLootTables.ABANDONED_CAMP_COMMON_CHEST)) {
                context.addToPool(1,
                    LootItem.lootTableItem(ModItems.COPPER_SPEAR.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))),
                    LootItem.lootTableItem(ModItems.COPPER_AXE.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))),
                    LootItem.lootTableItem(ModItems.COPPER_BOOTS.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))),
                    LootItem.lootTableItem(ModItems.COPPER_CHESTPLATE.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))),
                    LootItem.lootTableItem(ModItems.COPPER_LEGGINGS.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))),
                    LootItem.lootTableItem(ModItems.COPPER_SWORD.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1)))
                );
            }
        }
        
        if (VanillaBackport.COMMON_CONFIG.hasSpears.get()) {
            if (path.equals(BuiltInLootTables.BURIED_TREASURE)) {
                context.addToPool(3, LootItem.lootTableItem(ModItems.IRON_SPEAR.get()));
            }
            
            if (path.equals(BuiltInLootTables.UNDERWATER_RUIN_BIG) || path.equals(BuiltInLootTables.UNDERWATER_RUIN_SMALL)) {
                context.addToPool(
                    LootItem.lootTableItem(ModItems.IRON_SPEAR.get())
                        .setWeight(2)
                );
            }
            
            if (path.equals(BuiltInLootTables.VILLAGE_WEAPONSMITH)) {
                context.addToPool(LootItem.lootTableItem(ModItems.IRON_SPEAR.get()).setWeight(5));
                
                if (VanillaBackport.COMMON_CONFIG.hasCopperToolSet.get()) {
                    context.addToPool(LootItem.lootTableItem(ModItems.COPPER_SPEAR.get()).setWeight(7));
                }
            }
            
            if (path.equals(BuiltInLootTables.END_CITY_TREASURE)) {
                context.addToPool(
                    LootItem.lootTableItem(ModItems.DIAMOND_SPEAR.get())
                        .setWeight(3)
                        .apply(EnchantWithLevelsFunction.enchantWithLevels(UniformGenerator.between(20, 39)))
                );
            }
            
            if (path.equals(BuiltInLootTables.BASTION_TREASURE)) {
                context.addToPool(
                    LootItem.lootTableItem(ModItems.DIAMOND_SPEAR.get())
                        .setWeight(6)
                        .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.8F, 1.0F)))
                        .apply(EnchantRandomlyFunction.randomApplicableEnchantment()),
                    
                    LootItem.lootTableItem(ModItems.DIAMOND_SPEAR.get())
                        .setWeight(6)
                );
            }
            
            if (VanillaBackport.COMMON_CONFIG.hasCopperToolSet.get()) {
                if (path.equals(ModBuiltInLootTables.ABANDONED_CAMP_COMMON_CHEST)) {
                    context.addToPool(1, LootItem.lootTableItem(ModItems.COPPER_SPEAR.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))));
                }
            }
            
            if (path.equals(ModBuiltInLootTables.ABANDONED_CAMP_SECRET_CHEST)) {
                context.addToPool(2, LootItem.lootTableItem(ModItems.IRON_SPEAR.get()).setWeight(1).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1))));
            }
        }
        
        // Deep Freeze
        if (path.equals(BuiltInLootTables.IGLOO_CHEST)) {
            context.addPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.3F))
                    .add(LootItem.lootTableItem(ModItems.MUSIC_DISC_FLURRY.get()))
            );
        }
        
        if (path.equals(BuiltInLootTables.ANCIENT_CITY)) {
            context.addToPool(LootItem.lootTableItem(ModBlocks.CHISELED_SOULSHALE.get()).setWeight(3));
        }
    }
}