package com.blackgear.vanillabackport.common.level.entities;

import com.blackgear.vanillabackport.core.util.codec.EquipmentCodecs;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public record EquipmentTable(ResourceLocation lootTable, Map<EquipmentSlot, Float> slotDropChances) {
    public static final Codec<Map<EquipmentSlot, Float>> DROP_CHANCES_CODEC = Codec.either(Codec.FLOAT, Codec.unboundedMap(EquipmentCodecs.CODEC, Codec.FLOAT))
        .xmap(either -> either.map(EquipmentTable::createForAllSlots, Function.identity()), provider -> {
            boolean dropChancesTheSame = provider.values().stream().distinct().count() == 1L;
            boolean allSlotsArePresent = provider.keySet().containsAll(EquipmentCodecs.VALUES);
            return dropChancesTheSame && allSlotsArePresent ? Either.left(provider.values().stream().findFirst().orElse(0.0F)) : Either.right(provider);
        });
    
    public static final Codec<EquipmentTable> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        ResourceLocation.CODEC.fieldOf("loot_table").forGetter(EquipmentTable::lootTable),
        DROP_CHANCES_CODEC.optionalFieldOf("slot_drop_chances", Map.of()).forGetter(EquipmentTable::slotDropChances)
    ).apply(instance, EquipmentTable::new));
    
    public EquipmentTable(ResourceLocation lootTable, final float dropChance) {
        this(lootTable, createForAllSlots(dropChance));
    }
    
    private static Map<EquipmentSlot, Float> createForAllSlots(final float dropChance) {
        return createForAllSlots(List.of(EquipmentSlot.values()), dropChance);
    }
    
    private static Map<EquipmentSlot, Float> createForAllSlots(final List<EquipmentSlot> slots, final float dropChance) {
        Map<EquipmentSlot, Float> values = new HashMap<>();
        
        for (EquipmentSlot slot : slots) {
            values.put(slot, dropChance);
        }
        
        return values;
    }
}
