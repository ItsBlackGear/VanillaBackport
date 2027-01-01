package com.blackgear.vanillabackport.common.api.modules.tiny_takeover;

import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import net.minecraft.world.entity.*;
import org.jetbrains.annotations.Nullable;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Predicate;

public class DynamicEntityDimensions {
    private static final Map<EntityType<?>, DimensionProvider> PROVIDERS = new IdentityHashMap<>();
    
    public static void register(EntityType<?> type, DimensionProvider provider) {
        PROVIDERS.put(type, provider);
    }
    
    public static void register(EntityType<?> type, Predicate<LivingEntity> predicate, EntityDimensions dimensions) {
        register(type, (entity, pose, base) -> predicate.test(entity) ? dimensions : null);
    }
    
    public static void register(EntityType<?> type, EntityDimensions dimensions) {
        register(type, entity -> true, dimensions);
    }
    
    public static void forBaby(EntityType<?> type, EntityDimensions dimensions) {
        register(type, LivingEntity::isBaby, dimensions);
    }
    
    public static @Nullable EntityDimensions get(LivingEntity entity, Pose pose, EntityDimensions base) {
        DimensionProvider provider = PROVIDERS.get(entity.getType());
        return provider == null ? null : provider.dimensions(entity, pose, base);
    }
    
    public static void bootstrap() {
        forBaby(EntityType.ARMADILLO, EntityDimensions.scalable(0.6F, 0.6F)
            .withEyeHeight(0.21875F)
        );
        forBaby(EntityType.AXOLOTL, EntityDimensions.scalable(0.375F, 0.21F)
            .withEyeHeight(0.09375F)
        );
        register(EntityType.CAMEL, (entity, pose, dimensions) -> pose == Pose.SITTING
            ? EntityDimensions.scalable(0.95F, 0.425F).withEyeHeight(0.41F)
            : EntityDimensions.scalable(0.95F, 1.4F).withEyeHeight(1.38F)
        );
        forBaby(EntityType.CAT, EntityDimensions.scalable(0.3F, 0.35F)
            .withEyeHeight(0.34375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.3125F, 0.0F))
        );
        forBaby(EntityType.CHICKEN, EntityDimensions.scalable(0.3F, 0.4F)
            .withEyeHeight(0.28125F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.375F, 0.0F))
        );
        forBaby(EntityType.COW, EntityDimensions.scalable(0.45F, 0.7F)
            .withEyeHeight(0.69F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.75F, 0.0F))
        );
        forBaby(EntityType.DROWNED, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.775F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
        forBaby(EntityType.DONKEY, EntityType.DONKEY.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.DONKEY.getHeight() + 0.03125F, -0.3125F))
            .scale(0.5F)
        );
        forBaby(EntityType.DOLPHIN, EntityType.DOLPHIN.getDimensions()
            .scale(0.65F)
            .withEyeHeight(0.09375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.3125F, 0.0F))
        );
        forBaby(EntityType.FOX, EntityType.FOX.getDimensions()
            .scale(0.6F)
            .withEyeHeight(0.34375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.375F, 0.0F))
        );
        forBaby(ModEntityTypes.FROSTBITE.get(), EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.775F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
        forBaby(EntityType.GOAT, EntityDimensions.scalable(0.45F, 0.65F)
            .withEyeHeight(0.59375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.53125F, 0.0F))
        );
        forBaby(EntityType.GLOW_SQUID, EntityDimensions.scalable(0.5F, 0.63F)
            .withEyeHeight(0.37F)
        );
        forBaby(EntityType.HOGLIN, EntityDimensions.scalable(0.75F, 0.85F)
            .withEyeHeight(0.625F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.875F, 0.0F))
        );
        forBaby(EntityType.HORSE, EntityType.HORSE.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.HORSE.getHeight() - 0.125F, 0.0F))
            .scale(0.7F)
        );
        forBaby(EntityType.HUSK, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.775F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
        forBaby(EntityType.LLAMA, EntityType.LLAMA.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.LLAMA.getHeight() - 0.25F, -0.3F))
            .scale(0.5F)
        );
        forBaby(EntityType.MOOSHROOM, EntityDimensions.scalable(0.45F, 0.7F)
            .withEyeHeight(0.69F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.75F, 0.0F))
        );
        forBaby(EntityType.MULE, EntityType.MULE.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.MULE.getHeight() + 0.03125F, -0.3125F))
            .scale(0.5F)
        );
        forBaby(EntityType.OCELOT, EntityDimensions.scalable(0.3F, 0.35F)
            .withEyeHeight(0.34375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.3125F, 0.0F))
        );
        forBaby(EntityType.PANDA, EntityType.PANDA.getDimensions()
            .scale(0.5F)
            .withEyeHeight(0.28125F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.5625F, 0.0F))
        );
        forBaby(EntityType.PIG, EntityDimensions.scalable(0.45F, 0.45F)
            .withEyeHeight(0.40625F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.5F, 0.0F))
        );
        forBaby(EntityType.PIGLIN, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.78F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
        forBaby(EntityType.POLAR_BEAR, EntityDimensions.scalable(0.7F, 0.7F)
            .withEyeHeight(0.34375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.625F, 0.0F))
        );
        register(EntityType.RABBIT, (entity, pose, dimensions) -> entity.isBaby()
            ? EntityDimensions.scalable(0.24F, 0.4F).withEyeHeight(0.39F)
            : EntityDimensions.scalable(0.49F, 0.6F).withEyeHeight(0.59F)
        );
        forBaby(EntityType.SHEEP, EntityDimensions.scalable(0.45F, 0.65F)
            .withEyeHeight(0.65625F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.5625F, 0.0F))
        );
        forBaby(EntityType.SKELETON_HORSE, EntityType.SKELETON_HORSE.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.SKELETON_HORSE.getHeight() - 0.125F, 0.0F))
            .scale(0.7F)
        );
        forBaby(EntityType.SQUID, EntityDimensions.scalable(0.5F, 0.63F)
            .withEyeHeight(0.37F)
        );
        forBaby(EntityType.STRIDER, EntityDimensions.scalable(0.45F, 0.85F)
            .withEyeHeight(0.4375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.65625F, 0.0F))
        );
        forBaby(EntityType.TRADER_LLAMA, EntityType.TRADER_LLAMA.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.LLAMA.getHeight() - 0.25F, -0.3F))
            .scale(0.5F)
        );
        forBaby(EntityType.TURTLE, EntityType.TURTLE.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.TURTLE.getHeight(), -0.25F))
            .scale(0.3F)
        );
        forBaby(EntityType.VILLAGER, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.63F)
        );
        forBaby(EntityType.WOLF, EntityDimensions.scalable(0.3F, 0.425F)
            .withEyeHeight(0.34375F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.4375F, 0.0F))
        );
        forBaby(EntityType.ZOGLIN, EntityDimensions.scalable(0.75F, 0.85F)
            .withEyeHeight(0.625F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.875F, 0.0F))
        );
        forBaby(EntityType.ZOMBIE, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.775F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
        forBaby(EntityType.ZOMBIE_HORSE, EntityType.ZOMBIE_HORSE.getDimensions()
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, EntityType.ZOMBIE_HORSE.getHeight() - 0.125F, 0.0F))
            .scale(0.7F)
        );
        forBaby(EntityType.ZOMBIE_VILLAGER, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.67F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.125F, 0.0F))
        );
        forBaby(EntityType.ZOMBIFIED_PIGLIN, EntityDimensions.scalable(0.49F, 0.98F)
            .withEyeHeight(0.78F)
            .withAttachments(EntityAttachments.builder().attach(EntityAttachment.VEHICLE, 0.0F, 0.1875F, 0.0F))
        );
    }
}