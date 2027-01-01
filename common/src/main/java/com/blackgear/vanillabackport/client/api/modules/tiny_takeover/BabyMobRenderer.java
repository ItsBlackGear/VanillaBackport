package com.blackgear.vanillabackport.client.api.modules.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

@Environment(EnvType.CLIENT)
public class BabyMobRenderer<T extends LivingEntity, M extends EntityModel<T>> extends DynamicEntityRenderer<T, M> {
    private final M model;
    private final Function<T, ResourceLocation> texture;
    
    public BabyMobRenderer(M model, ResourceLocation texture) {
        this(model, entity -> texture);
    }

    public BabyMobRenderer(M model, Function<T, ResourceLocation> texture) {
        this.model = model;
        this.texture = texture;
    }

    @Override
    public @Nullable Skin<M> resolve(T entity) {
        if (entity.isBaby() && RenderConditions.BABY_MODELS.apply()) {
            ResourceLocation path = this.texture.apply(entity);
            return path != null
                ? Skin.<M>builder()
                    .texture(path)
                    .model(this.model)
                    .suppressYouth()
                    .suppressScale()
                    .build()
                : null;
        }

        return null;
    }
}