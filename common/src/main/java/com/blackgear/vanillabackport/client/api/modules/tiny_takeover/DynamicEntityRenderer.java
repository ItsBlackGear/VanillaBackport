package com.blackgear.vanillabackport.client.api.modules.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Environment(EnvType.CLIENT)
public abstract class DynamicEntityRenderer<T extends LivingEntity, M extends EntityModel<T>> {
    public abstract @Nullable Skin<M> resolve(T entity);
    
    protected static <K> Map<K, ResourceLocation> existing(ResourceManager manager, Iterable<K> keys, Function<K, ResourceLocation> mapper) {
        Map<K, ResourceLocation> result = new HashMap<>();
        for (K key : keys) {
            ResourceLocation location = mapper.apply(key);
            if (manager.getResource(location).isPresent()) {
                result.put(key, location);
            }
        }
        return Map.copyOf(result);
    }
}