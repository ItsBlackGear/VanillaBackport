package com.blackgear.vanillabackport.data.server.loot;

import com.blackgear.vanillabackport.common.level.loot.entries.NestedLootTable;
import com.blackgear.vanillabackport.common.registries.loot.ModLootContextParamSets;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.armortrim.*;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.*;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.functions.SetNbtFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class EquipmentLootGenerator extends SimpleFabricLootTableProvider {
    private final HolderLookup<TrimPattern> trimPatterns;
    private final HolderLookup<TrimMaterial> trimMaterials;
    private final HolderLookup.Provider registries;
    
    public EquipmentLootGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, ModLootContextParamSets.EQUIPMENT);
        this.registries = lookup.join();
        this.trimPatterns = registries.lookup(Registries.TRIM_PATTERN).get();
        this.trimMaterials = registries.lookup(Registries.TRIM_MATERIAL).get();
    }
    
    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> output) {
        //TODO
        ArmorTrim flowTrim = new ArmorTrim(this.trimMaterials.getOrThrow(TrimMaterials.COPPER), this.trimPatterns.getOrThrow(TrimPatterns.HOST));
        ArmorTrim boltTrim = new ArmorTrim(this.trimMaterials.getOrThrow(TrimMaterials.COPPER), this.trimPatterns.getOrThrow(TrimPatterns.SILENCE));
        
        output.accept(
            ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER,
            LootTable.lootTable()
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(NestedLootTable.inlineLootTable(this.trialChamberEquipment(Items.CHAINMAIL_HELMET, Items.CHAINMAIL_CHESTPLATE, boltTrim).build()).setWeight(4))
                        .add(NestedLootTable.inlineLootTable(this.trialChamberEquipment(Items.IRON_HELMET, Items.IRON_CHESTPLATE, flowTrim).build()).setWeight(2))
                        .add(NestedLootTable.inlineLootTable(this.trialChamberEquipment(Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE, flowTrim).build()).setWeight(1))
                )
        );
        
        output.accept(
            ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_MELEE,
            LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootTableReference.lootTableReference(ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER)))
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.IRON_SWORD).setWeight(4))
                        .add(
                            LootItem.lootTableItem(Items.IRON_SWORD)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(Enchantments.SHARPNESS, ConstantValue.exactly(1)))
                        )
                        .add(
                            LootItem.lootTableItem(Items.IRON_SWORD)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(Enchantments.KNOCKBACK, ConstantValue.exactly(1)))
                        )
                        .add(LootItem.lootTableItem(Items.DIAMOND_SWORD))
                )
        );
        
        output.accept(
            ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED,
            LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootTableReference.lootTableReference(ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER)))
                .withPool(
                    LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Items.BOW).setWeight(2))
                        .add(
                            LootItem.lootTableItem(Items.BOW)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(Enchantments.POWER_ARROWS, ConstantValue.exactly(1)))
                        )
                        .add(
                            LootItem.lootTableItem(Items.BOW)
                                .apply(new SetEnchantmentsFunction.Builder().withEnchantment(Enchantments.PUNCH_ARROWS, ConstantValue.exactly(1)))
                        )
                )
        );
    }
    
    public LootTable.Builder trialChamberEquipment(final Item helmet, final Item chestplate, final ArmorTrim trim) {
        CompoundTag armorTrimData = new CompoundTag();
        armorTrimData.put("Trim", ArmorTrim.CODEC.encodeStart(RegistryOps.create(NbtOps.INSTANCE, this.registries), trim).result().orElseThrow());
        
        return LootTable.lootTable()
            .withPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.5F))
                    .add(
                        LootItem.lootTableItem(helmet)
                            .apply(SetNbtFunction.setTag(armorTrimData))
                            .apply(
                                new SetEnchantmentsFunction.Builder()
                                    .withEnchantment(Enchantments.ALL_DAMAGE_PROTECTION, ConstantValue.exactly(4))
                                    .withEnchantment(Enchantments.PROJECTILE_PROTECTION, ConstantValue.exactly(4))
                                    .withEnchantment(Enchantments.FIRE_PROTECTION, ConstantValue.exactly(4))
                            )
                    )
            )
            .withPool(
                LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.5F))
                    .add(
                        LootItem.lootTableItem(chestplate)
                            .apply(SetNbtFunction.setTag(armorTrimData))
                            .apply(
                                new SetEnchantmentsFunction.Builder()
                                    .withEnchantment(Enchantments.ALL_DAMAGE_PROTECTION, ConstantValue.exactly(4))
                                    .withEnchantment(Enchantments.PROJECTILE_PROTECTION, ConstantValue.exactly(4))
                                    .withEnchantment(Enchantments.FIRE_PROTECTION, ConstantValue.exactly(4))
                            )
                    )
            );
    }
}