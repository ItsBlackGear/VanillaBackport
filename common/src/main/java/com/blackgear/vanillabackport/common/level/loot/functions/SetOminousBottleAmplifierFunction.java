package com.blackgear.vanillabackport.common.level.loot.functions;

import com.blackgear.vanillabackport.common.registries.loot.ModLootItemFunctions;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.FunctionReference;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;

import java.util.Set;

public class SetOminousBottleAmplifierFunction extends LootItemConditionalFunction {
    private final NumberProvider amplifierGenerator;
    
    public SetOminousBottleAmplifierFunction(LootItemCondition[] conditions, NumberProvider amplifierGenerator) {
        super(conditions);
        this.amplifierGenerator = amplifierGenerator;
    }
    
    @Override
    public Set<LootContextParam<?>> getReferencedContextParams() {
        return this.amplifierGenerator.getReferencedContextParams();
    }
    
    @Override
    public LootItemFunctionType getType() {
        return ModLootItemFunctions.SET_OMINOUS_BOTTLE_AMPLIFIER.get();
    }
    
    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        CompoundTag tag = stack.getOrCreateTag();
        int amplifier = Mth.clamp(this.amplifierGenerator.getInt(context), 0, 4);
        tag.putInt("ominous_bottle_amplifier", amplifier);
        return stack;
    }
    
    public NumberProvider amplifier() {
        return this.amplifierGenerator;
    }
    
    public static LootItemConditionalFunction.Builder<?> setAmplifier(NumberProvider amplifier) {
        return simpleBuilder(conditions -> new SetOminousBottleAmplifierFunction(conditions, amplifier));
    }
    
    public static class Serializer extends LootItemConditionalFunction.Serializer<SetOminousBottleAmplifierFunction> {
        public void serialize(JsonObject json, SetOminousBottleAmplifierFunction function, JsonSerializationContext context) {
            super.serialize(json, function, context);
            json.add("amplifier", context.serialize(function.amplifierGenerator));
        }
        
        public SetOminousBottleAmplifierFunction deserialize(JsonObject json, JsonDeserializationContext context, LootItemCondition[] conditions) {
            NumberProvider amplifier = GsonHelper.getAsObject(json, "amplifier", context, NumberProvider.class);
            return new SetOminousBottleAmplifierFunction(conditions, amplifier);
        }
    }
}