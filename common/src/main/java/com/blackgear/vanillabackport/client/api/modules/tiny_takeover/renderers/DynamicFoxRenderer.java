package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyFoxModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Fox;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT) @SuppressWarnings("unchecked")
public class DynamicFoxRenderer<T extends Fox, M extends EntityModel<T>> extends BabyMobRenderer<T, M> {
    public DynamicFoxRenderer(EntityRendererProvider.Context context) {
        super((M) new BabyFoxModel<>(context.bakeLayer(ModModelLayers.FOX_BABY)), DynamicFoxRenderer::textures);
    }
    
    private static <T extends Fox> ResourceLocation textures(T fox) {
        if (fox.getVariant() == Fox.Type.RED) {
            if (fox.isSleeping()) {
                return ResourceLocation.withDefaultNamespace("textures/entity/fox/fox_sleep_baby.png");
            } else {
                return ResourceLocation.withDefaultNamespace("textures/entity/fox/fox_baby.png");
            }
        } else if (fox.getVariant() == Fox.Type.SNOW) {
            if (fox.isSleeping()) {
                return ResourceLocation.withDefaultNamespace("textures/entity/fox/fox_snow_sleep_baby.png");
            } else {
                return ResourceLocation.withDefaultNamespace("textures/entity/fox/fox_snow_baby.png");
            }
        }
        
        return null;
    }
    
    @Override
    public @Nullable Skin<M> resolve(T entity) {
        return VanillaBackport.CLIENT_CONFIG.babyFoxes.get() ? super.resolve(entity) : null;
    }
}