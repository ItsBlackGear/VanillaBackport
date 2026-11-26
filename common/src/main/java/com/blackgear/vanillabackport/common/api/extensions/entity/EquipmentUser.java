package com.blackgear.vanillabackport.common.api.extensions.entity;

import com.blackgear.vanillabackport.common.level.entities.EquipmentTable;
import com.blackgear.vanillabackport.common.registries.loot.ModLootContextParamSets;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface EquipmentUser {
    default void equip(EquipmentTable equipment) {
        this.equip(equipment.lootTable(), equipment.slotDropChances());
    }
    
    default void equip(ResourceLocation lootTable, Map<EquipmentSlot, Float> dropChances) {
        if (this.mob().level() instanceof ServerLevel serverLevel) {
            this.equip(lootTable, this.createEquipmentParams(serverLevel), dropChances);
        }
    }
    
    default LootParams createEquipmentParams(ServerLevel serverLevel) {
        return new Builder(serverLevel)
            .withParameter(LootContextParams.ORIGIN, this.mob().position())
            .withParameter(LootContextParams.THIS_ENTITY, this.mob())
            .create(ModLootContextParamSets.EQUIPMENT);
    }
    
    default void equip(EquipmentTable equipment, LootParams lootParams) {
        this.equip(equipment.lootTable(), lootParams, equipment.slotDropChances());
    }
    
    default void equip(ResourceLocation lootTable, LootParams lootParams, Map<EquipmentSlot, Float> dropChances) {
        this.equip(lootTable, lootParams, 0L, dropChances);
    }
    
    default void equip(ResourceLocation lootTable, LootParams lootParams, long optionalLootTableSeed, Map<EquipmentSlot, Float> dropChances) {
        LootTable table = lootParams.getLevel().getServer().getLootData().getLootTable(lootTable);
        if (table != LootTable.EMPTY) {
            List<ItemStack> possibleEquipment = table.getRandomItems(lootParams, optionalLootTableSeed);
            List<EquipmentSlot> insertedIntoSlots = new ArrayList<>();
            
            for (ItemStack toEquip : possibleEquipment) {
                EquipmentSlot slot = this.resolveSlot(toEquip, insertedIntoSlots);
                if (slot != null) {
                    ItemStack equipped = toEquip;
                    this.mob().setItemSlot(slot, equipped);
                    Float dropChance = dropChances.get(slot);
                    if (dropChance != null) {
                        this.mob().setDropChance(slot, dropChance);
                    }
                    
                    insertedIntoSlots.add(slot);
                }
            }
        }
    }
    
    @Nullable
    default EquipmentSlot resolveSlot(final ItemStack toEquip, List<EquipmentSlot> alreadyInsertedIntoSlots) {
        if (!toEquip.isEmpty()) {
            Equipable equippable = toEquip.getItem() instanceof Equipable self ? self : null;
            if (equippable != null) {
                EquipmentSlot slot = equippable.getEquipmentSlot();
                if (!alreadyInsertedIntoSlots.contains(slot)) {
                    return slot;
                }
            } else if (!alreadyInsertedIntoSlots.contains(EquipmentSlot.MAINHAND)) {
                return EquipmentSlot.MAINHAND;
            }
            
        }
        return null;
    }
    
    default Mob mob() {
        return (Mob) this;
    }
}