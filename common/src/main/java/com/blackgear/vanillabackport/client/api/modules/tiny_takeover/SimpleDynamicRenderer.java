package com.blackgear.vanillabackport.client.api.modules.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.function.BooleanSupplier;
import java.util.function.Function;

@Environment(EnvType.CLIENT)
public class SimpleDynamicRenderer<T extends LivingEntity, M extends EntityModel<T>> extends DynamicEntityRenderer<T, M> {
    private final Function<T, @Nullable Skin<M>> resolver;
    
    public SimpleDynamicRenderer(Function<T, @Nullable Skin<M>> resolver) {
        this.resolver = resolver;
    }
    
    
    public static <T extends LivingEntity, M extends EntityModel<T>> SimpleDynamicRenderer<T, M> when(
        BooleanSupplier condition,
        Function<T, @Nullable Skin<M>> resolver
    ) {
        return new SimpleDynamicRenderer<>(entity -> condition.getAsBoolean() ? resolver.apply(entity) : null);
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> SimpleDynamicRenderer<T, M> fixed(
        BooleanSupplier condition,
        Skin<M> skin
    ) {
        return when(condition, ignored -> skin);
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> SimpleDynamicRenderer<T, M> baby(
        BooleanSupplier condition,
        Skin<M> babySkin
    ) {
        return new SimpleDynamicRenderer<>(entity -> entity.isBaby() && RenderConditions.BABY_MODELS.apply() && condition.getAsBoolean() ? babySkin : null);
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> SimpleDynamicRenderer<T, M> baby(
        BooleanSupplier condition,
        ResourceLocation texture,
        M model
    ) {
        return baby(condition, Skin.<M>builder().texture(texture).model(model).suppressYouth().build());
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> SimpleDynamicRenderer<T, M> adultAndBaby(
        BooleanSupplier adultCondition,
        Skin<M> adultSkin,
        BooleanSupplier babyCondition,
        Skin<M> babySkin
    ) {
        return new SimpleDynamicRenderer<>(entity -> {
            if (entity.isBaby() && babyCondition.getAsBoolean()) {
                return babySkin;
            }
            return adultCondition.getAsBoolean() ? adultSkin : null;
        });
    }
    
    @Override
    public @Nullable Skin<M> resolve(T entity) {
        return this.resolver.apply(entity);
    }
}