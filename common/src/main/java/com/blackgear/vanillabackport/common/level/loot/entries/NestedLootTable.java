package com.blackgear.vanillabackport.common.level.loot.entries;

import com.blackgear.vanillabackport.common.registries.loot.ModLootPoolEntries;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryType;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Arrays;
import java.util.Collections;
import java.util.function.Consumer;

public class NestedLootTable extends LootPoolSingletonContainer {
    private final LootTable[] values;
    
    protected NestedLootTable(LootTable[] value, int weight, int quality, LootItemCondition[] conditions, LootItemFunction[] functions) {
        super(weight, quality, conditions, functions);
        this.values = value;
    }
    
    @Override
    public LootPoolEntryType getType() {
        return ModLootPoolEntries.NESTED.get();
    }
    
    @Override
    protected void createItemStack(Consumer<ItemStack> output, LootContext context) {
        Arrays.stream(this.values).forEach(value -> value.getRandomItemsRaw(context, output));
    }
    
    @Override
    public void validate(ValidationContext context) {
        super.validate(context);
        for (int i = 0; i < this.values.length; i++) {
            this.values[i].validate(context.forChild(".value[" + i + "]"));
        }
    }
    
    public static LootPoolSingletonContainer.Builder<?> lootTableReference(LootTable[] value) {
        return simpleBuilder((weight, quality, conditions, functions) -> new NestedLootTable(value, weight, quality, conditions, functions));
    }
    
    public static LootPoolSingletonContainer.Builder<?> inlineLootTable(LootTable table) {
        return lootTableReference(Collections.singleton(table).toArray(LootTable[]::new));
    }
    
    public static class Serializer extends LootPoolSingletonContainer.Serializer<NestedLootTable> {
        public void serializeCustom(JsonObject object, NestedLootTable context, JsonSerializationContext conditions) {
            super.serializeCustom(object, context, conditions);
            object.add("value", conditions.serialize(context.values));
        }
        
        protected NestedLootTable deserialize(JsonObject object, JsonDeserializationContext context, int weight, int quality, LootItemCondition[] conditions, LootItemFunction[] functions) {
            LootTable[] tables = GsonHelper.getAsObject(object, "value", context, LootTable[].class);
            return new NestedLootTable(tables, weight, quality, conditions, functions);
        }
    }
}
