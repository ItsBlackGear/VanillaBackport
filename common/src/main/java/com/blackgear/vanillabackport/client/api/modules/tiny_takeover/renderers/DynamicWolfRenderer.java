package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyWolfModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfVariant;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.Wolf;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicWolfRenderer extends DynamicEntityRenderer<Wolf, WolfModel<Wolf>> {
    private final WolfModel<Wolf> babyModel;
    
    public DynamicWolfRenderer(EntityRendererProvider.Context context) {
        this.babyModel = new BabyWolfModel<>(context.bakeLayer(ModModelLayers.WOLF_BABY));
    }
    
    @Override
    public @Nullable Skin<WolfModel<Wolf>> resolve(Wolf entity) {
        boolean baby = entity.isBaby() && RenderConditions.BABY_MODELS.apply() && VanillaBackport.CLIENT_CONFIG.babyWolves.get();
        WolfVariant variant = VariantDataHolder.<WolfVariant>getHolder(entity)
            .flatMap(VariantDataHolder::getVariantData)
            .orElse(null);
        
        if (variant == null) return null;
        
        if (baby && variant.babyAssetInfo().isPresent()) {
            var babyAsset = variant.babyAssetInfo().get();
            return Skin.<WolfModel<Wolf>>builder()
                .texture(selectTexture(entity, babyAsset.tame(), babyAsset.angry(), babyAsset.wild()).path())
                .model(this.babyModel)
                .suppressYouth()
                .build();
        }
        
        var adultAsset = variant.adultAssetInfo();
        return Skin.<WolfModel<Wolf>>builder()
            .texture(selectTexture(entity, adultAsset.tame(), adultAsset.angry(), adultAsset.wild()).path())
            .build();
    }
    
    private static <T> T selectTexture(Wolf wolf, T tame, T angry, T wild) {
        return wolf.isTame() ? tame : wolf.isAngry() ? angry : wild;
    }
}