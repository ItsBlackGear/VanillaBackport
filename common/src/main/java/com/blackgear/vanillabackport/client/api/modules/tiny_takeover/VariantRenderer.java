package com.blackgear.vanillabackport.client.api.modules.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public abstract class VariantRenderer<T extends LivingEntity, M extends EntityModel<T>, V> extends DynamicEntityRenderer<T, M> {
    protected abstract @Nullable Skin<M> resolve(T entity, V variant);

    @Override
    public @Nullable Skin<M> resolve(T entity) {
        return VariantDataHolder.<V>getHolder(entity)
            .flatMap(VariantDataHolder::getVariantData)
            .map(variant -> this.resolve(entity, variant))
            .orElse(null);
    }
}