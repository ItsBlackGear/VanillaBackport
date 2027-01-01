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
        forBaby(ModEntityTypes.ARMADILLO.get(), EntityDimensions.scalable(0.6F, 0.6F)
        );
        forBaby(EntityType.AXOLOTL, EntityDimensions.scalable(0.375F, 0.21F)
        );
        register(EntityType.CAMEL, (entity, pose, dimensions) -> pose == Pose.SITTING
            ? EntityDimensions.scalable(0.95F, 0.425F)
            : EntityDimensions.scalable(0.95F, 1.4F)
        );
        forBaby(EntityType.CAT, EntityDimensions.scalable(0.3F, 0.35F)
        );
        forBaby(EntityType.CHICKEN, EntityDimensions.scalable(0.3F, 0.4F)
        );
        forBaby(EntityType.COW, EntityDimensions.scalable(0.45F, 0.7F)
        );
        forBaby(EntityType.DROWNED, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.DONKEY, EntityType.DONKEY.getDimensions()
            .scale(0.5F)
        );
        forBaby(EntityType.DOLPHIN, EntityType.DOLPHIN.getDimensions()
            .scale(0.65F)
        );
        forBaby(EntityType.FOX, EntityType.FOX.getDimensions()
            .scale(0.6F)
        );
        forBaby(ModEntityTypes.FROSTBITE.get(), EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.GOAT, EntityDimensions.scalable(0.45F, 0.65F)
        );
        forBaby(EntityType.GLOW_SQUID, EntityDimensions.scalable(0.5F, 0.63F)
        );
        forBaby(EntityType.HOGLIN, EntityDimensions.scalable(0.75F, 0.85F)
        );
        forBaby(EntityType.HORSE, EntityType.HORSE.getDimensions()
            .scale(0.7F)
        );
        forBaby(EntityType.HUSK, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.LLAMA, EntityType.LLAMA.getDimensions()
            .scale(0.5F)
        );
        forBaby(EntityType.MOOSHROOM, EntityDimensions.scalable(0.45F, 0.7F)
        );
        forBaby(EntityType.MULE, EntityType.MULE.getDimensions()
            .scale(0.5F)
        );
        forBaby(EntityType.OCELOT, EntityDimensions.scalable(0.3F, 0.35F)
        );
        forBaby(EntityType.PANDA, EntityType.PANDA.getDimensions()
            .scale(0.5F)
        );
        forBaby(EntityType.PIG, EntityDimensions.scalable(0.45F, 0.45F)
        );
        forBaby(EntityType.PIGLIN, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.POLAR_BEAR, EntityDimensions.scalable(0.7F, 0.7F)
        );
        register(EntityType.RABBIT, (entity, pose, dimensions) -> entity.isBaby()
            ? EntityDimensions.scalable(0.24F, 0.4F)
            : EntityDimensions.scalable(0.49F, 0.6F)
        );
        forBaby(EntityType.SHEEP, EntityDimensions.scalable(0.45F, 0.65F)
        );
        forBaby(EntityType.SKELETON_HORSE, EntityType.SKELETON_HORSE.getDimensions()
            .scale(0.7F)
        );
        forBaby(EntityType.SQUID, EntityDimensions.scalable(0.5F, 0.63F)
        );
        forBaby(EntityType.STRIDER, EntityDimensions.scalable(0.45F, 0.85F)
        );
        forBaby(EntityType.TRADER_LLAMA, EntityType.TRADER_LLAMA.getDimensions()
            .scale(0.5F)
        );
        forBaby(EntityType.TURTLE, EntityType.TURTLE.getDimensions()
            .scale(0.3F)
        );
        forBaby(EntityType.VILLAGER, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.WOLF, EntityDimensions.scalable(0.3F, 0.425F)
        );
        forBaby(EntityType.ZOGLIN, EntityDimensions.scalable(0.75F, 0.85F)
        );
        forBaby(EntityType.ZOMBIE, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.ZOMBIE_HORSE, EntityType.ZOMBIE_HORSE.getDimensions()
            .scale(0.7F)
        );
        forBaby(EntityType.ZOMBIE_VILLAGER, EntityDimensions.scalable(0.49F, 0.98F)
        );
        forBaby(EntityType.ZOMBIFIED_PIGLIN, EntityDimensions.scalable(0.49F, 0.98F)
        );
    }
}