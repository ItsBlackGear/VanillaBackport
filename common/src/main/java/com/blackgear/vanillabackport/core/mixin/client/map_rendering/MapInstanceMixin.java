package com.blackgear.vanillabackport.core.mixin.client.map_rendering;

import com.blackgear.vanillabackport.client.api.modules.map_rendering.SpecialMapDecorationTypes;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.MapRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MapRenderer.MapInstance.class)
public class MapInstanceMixin {
  @Unique
  private static final RenderType BACKPORTED_MAP_ICONS =
      RenderType.text(VanillaBackport.resource("textures/map/map_icons.png"));

  @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/MultiBufferSource;getBuffer(Lnet/minecraft/client/renderer/RenderType;)Lcom/mojang/blaze3d/vertex/VertexConsumer;", ordinal = 1))
  private VertexConsumer a(MultiBufferSource instance, RenderType renderType, @Local MapDecoration decoration) {
    return SpecialMapDecorationTypes.PLAYER_TYPES.contains(decoration.getType())
        ? instance.getBuffer(BACKPORTED_MAP_ICONS)
        : instance.getBuffer(renderType);
  }
}
