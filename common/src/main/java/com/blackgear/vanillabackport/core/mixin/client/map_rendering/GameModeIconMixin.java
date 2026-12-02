package com.blackgear.vanillabackport.core.mixin.client.map_rendering;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.debug.GameModeSwitcherScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GameModeSwitcherScreen.GameModeIcon.class)
public class GameModeIconMixin {
  @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true)
  private static ItemStack modifyIcon(ItemStack original) {
    return original.getItem().equals(Items.MAP)
        ? vanillabackport$createAdventureModeIcon()
        : original;
  }

  @Unique
  private static ItemStack vanillabackport$createAdventureModeIcon() {
    ClientLevel level = Minecraft.getInstance().level;
    if (level == null) return new ItemStack(Items.FILLED_MAP);
    ItemStack itemStack = MapItem.create(level, 0 ,0 ,(byte) 0, false, false);
    MapItemSavedData.addTargetDecoration(itemStack, BlockPos.ZERO, "+", MapDecoration.Type.RED_X);

    return itemStack;
  }
}
