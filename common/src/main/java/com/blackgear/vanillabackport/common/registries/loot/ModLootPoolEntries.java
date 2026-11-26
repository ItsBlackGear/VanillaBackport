package com.blackgear.vanillabackport.common.registries.loot;

import com.blackgear.platform.core.CoreRegistry;
import com.blackgear.vanillabackport.common.level.loot.entries.NestedLootTable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryType;

import java.util.function.Supplier;

public class ModLootPoolEntries {
    public static final CoreRegistry<LootPoolEntryType> REGISTRIES = CoreRegistry.create(Registries.LOOT_POOL_ENTRY_TYPE, ResourceLocation.DEFAULT_NAMESPACE);
    
    public static final Supplier<LootPoolEntryType> NESTED = REGISTRIES.register("nested", () -> new LootPoolEntryType(new NestedLootTable.Serializer()));
}