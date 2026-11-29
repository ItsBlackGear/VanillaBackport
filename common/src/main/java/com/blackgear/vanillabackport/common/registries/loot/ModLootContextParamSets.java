package com.blackgear.vanillabackport.common.registries.loot;

import com.blackgear.vanillabackport.core.mixin.common.access.LootContextParamSetsAccessor;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.function.Consumer;

public class ModLootContextParamSets {
    public static final LootContextParamSet VAULT = register("vault",
        builder -> builder.required(LootContextParams.ORIGIN).optional(LootContextParams.THIS_ENTITY).optional(LootContextParams.TOOL));
    public static final LootContextParamSet EQUIPMENT = register("equipment",
        builder -> builder.required(LootContextParams.ORIGIN).optional(LootContextParams.THIS_ENTITY));
    public static final LootContextParamSet SHEARING = register("shearing",
        builder -> builder.required(LootContextParams.ORIGIN).optional(LootContextParams.THIS_ENTITY));

    public static LootContextParamSet register(String name, Consumer<LootContextParamSet.Builder> builder) {
        return LootContextParamSetsAccessor.callRegister(name, builder);
    }
}