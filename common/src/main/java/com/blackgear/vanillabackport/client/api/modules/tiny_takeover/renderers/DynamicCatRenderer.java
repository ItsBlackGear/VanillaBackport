package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyCatModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariant;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.CatModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.CatVariant;

import java.util.Map;

@Environment(EnvType.CLIENT)
public class DynamicCatRenderer extends DynamicEntityRenderer<Cat, CatModel<Cat>> {
    private final CatModel<Cat> babyModel;
    private final Map<CatVariant, ResourceLocation> vanillaBabyTextures;

    public DynamicCatRenderer(EntityRendererProvider.Context context) {
        this.babyModel = new BabyCatModel<>(context.bakeLayer(ModModelLayers.CAT_BABY));
        this.vanillaBabyTextures = existing(
            context.getResourceManager(),
            BuiltInRegistries.CAT_VARIANT,
            variant -> parseBabyTexture(variant.texture()));
    }

    @Override
    public Skin<CatModel<Cat>> resolve(Cat cat) {
        CatDataVariant variant = VariantDataHolder.<CatDataVariant>getHolder(cat)
            .flatMap(VariantDataHolder::getVariantData)
            .orElse(null);
        
        if (cat.isBaby() && RenderConditions.BABY_MODELS.apply() && VanillaBackport.CLIENT_CONFIG.babyCats.get()) {
            ResourceLocation babyTexture = variant != null && variant.babyAssetInfo().isPresent()
                ? variant.babyAssetInfo().get().path()
                : this.vanillaBabyTextures.get(cat.getVariant().value());
            
            if (babyTexture != null) {
                return Skin.<CatModel<Cat>>builder()
                    .texture(babyTexture)
                    .model(this.babyModel)
                    .suppressYouth()
                    .build();
            }
        }
        
        return Skin.<CatModel<Cat>>builder()
            .texture(variant != null ? variant.adultAssetInfo().path() : null)
            .build();
    }

    private static ResourceLocation parseBabyTexture(ResourceLocation adult) {
        String path = adult.getPath().replaceFirst("([^/]+?)(?:\\.png)?$", "cat_$1_baby.png");
        return adult.withPath(path);
    }
}