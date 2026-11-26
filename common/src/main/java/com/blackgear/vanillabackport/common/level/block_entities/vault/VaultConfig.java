package com.blackgear.vanillabackport.common.level.block_entities.vault;

import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.PlayerDetector;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.PlayerDetector.EntitySelector;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public record VaultConfig(
    ResourceLocation lootTable,
    double activationRange,
    double deactivationRange,
    ItemStack keyItem,
    Optional<ResourceLocation> overrideLootTableToDisplay,
    PlayerDetector playerDetector,
    EntitySelector entitySelector
) {
    public static final VaultConfig DEFAULT = new VaultConfig();
    public static final Codec<VaultConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        ResourceLocation.CODEC.optionalFieldOf("loot_table", DEFAULT.lootTable()).forGetter(VaultConfig::lootTable),
        Codec.DOUBLE.optionalFieldOf("activation_range", DEFAULT.activationRange()).forGetter(VaultConfig::activationRange),
        Codec.DOUBLE.optionalFieldOf("deactivation_range", DEFAULT.deactivationRange()).forGetter(VaultConfig::deactivationRange),
        ItemStack.CODEC.optionalFieldOf("key_item").xmap(stack -> stack.orElse(ItemStack.EMPTY), stack -> stack.isEmpty() ? Optional.empty() : Optional.of(stack)).forGetter(VaultConfig::keyItem),
        ResourceLocation.CODEC.optionalFieldOf("override_loot_table_to_display").forGetter(VaultConfig::overrideLootTableToDisplay)
    ).apply(instance, VaultConfig::new));
    
    public VaultConfig() {
        this(
            ModBuiltInLootTables.TRIAL_CHAMBERS_REWARD,
            4.0,
            4.5,
            new ItemStack(ModItems.TRIAL_KEY.get()),
            Optional.empty(),
            PlayerDetector.INCLUDING_CREATIVE_PLAYERS,
            EntitySelector.SELECT_FROM_LEVEL
        );
    }
    
    public VaultConfig(
        ResourceLocation lootTable,
        double activationRange,
        double deactivationRange,
        ItemStack keyItem,
        Optional<ResourceLocation> overrideDisplayItems
    ) {
        this(lootTable, activationRange, deactivationRange, keyItem, overrideDisplayItems, DEFAULT.playerDetector(), DEFAULT.entitySelector());
    }
}