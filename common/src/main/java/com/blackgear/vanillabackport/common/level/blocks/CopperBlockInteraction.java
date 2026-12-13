package com.blackgear.vanillabackport.common.level.blocks;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockState;

public final class CopperBlockInteraction {
    private CopperBlockInteraction() {}

    public static boolean shouldPassToItem(BlockState state, ItemStack heldItem) {
        if (heldItem.is(Items.HONEYCOMB)) {
            return HoneycombItem.WAXABLES.get().containsKey(state.getBlock());
        }

        if (heldItem.is(ItemTags.AXES)) {
            return WeatheringCopper.getPrevious(state.getBlock()).isPresent()
                || HoneycombItem.WAX_OFF_BY_BLOCK.get().containsKey(state.getBlock());
        }

        return false;
    }
}
