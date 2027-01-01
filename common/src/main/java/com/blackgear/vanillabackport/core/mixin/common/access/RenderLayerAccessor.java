package com.blackgear.vanillabackport.core.mixin.common.access;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderLayer.class)
public interface RenderLayerAccessor<T extends Entity, M extends EntityModel<T>> {
    @Accessor
    RenderLayerParent<T, M> getRenderer();
}
