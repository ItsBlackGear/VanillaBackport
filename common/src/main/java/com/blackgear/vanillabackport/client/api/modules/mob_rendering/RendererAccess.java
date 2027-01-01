package com.blackgear.vanillabackport.client.api.modules.mob_rendering;

import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.world.entity.LivingEntity;

public interface RendererAccess<T extends LivingEntity, M extends EntityModel<T>> {
    DynamicEntityRenderer<T, M> vb$getDynamicRenderer();
}