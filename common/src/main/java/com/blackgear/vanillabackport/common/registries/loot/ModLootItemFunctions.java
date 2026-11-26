package com.blackgear.vanillabackport.common.registries.loot;

import com.blackgear.platform.core.CoreRegistry;
import com.blackgear.vanillabackport.common.level.loot.functions.SetOminousBottleAmplifierFunction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

import java.util.function.Supplier;

public class ModLootItemFunctions {
    public static final CoreRegistry<LootItemFunctionType> REGISTRIES = CoreRegistry.create(Registries.LOOT_FUNCTION_TYPE, ResourceLocation.DEFAULT_NAMESPACE);
    
    public static final Supplier<LootItemFunctionType> SET_OMINOUS_BOTTLE_AMPLIFIER = REGISTRIES.register("set_ominous_bottle_amplifier", () -> new LootItemFunctionType(new SetOminousBottleAmplifierFunction.Serializer()));
}
