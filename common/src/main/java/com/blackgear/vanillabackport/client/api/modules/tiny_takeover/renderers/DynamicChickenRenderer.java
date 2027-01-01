package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyChickenModel;
import com.blackgear.vanillabackport.client.level.model.entity.chicken.ColdChickenModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.ClientAsset;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.compat.ClientCompat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ChickenModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Chicken;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicChickenRenderer extends DynamicEntityRenderer<Chicken, ChickenModel<Chicken>> {
    private final ChickenModel<Chicken> babyModel;
    private final ChickenModel<Chicken> coldModel;

    public DynamicChickenRenderer(EntityRendererProvider.Context context) {
        this.babyModel = new BabyChickenModel<>(context.bakeLayer(ModModelLayers.CHICKEN_BABY));
        this.coldModel = new ColdChickenModel<>(context.bakeLayer(ModModelLayers.COLD_CHICKEN));
    }
    
    @Override
    public @Nullable Skin<ChickenModel<Chicken>> resolve(Chicken entity) {
        if (!RenderConditions.FARM_ANIMALS.apply()) return null;
        
        ChickenVariant variant = VariantDataHolder.<ChickenVariant>getHolder(entity)
            .flatMap(VariantDataHolder::getVariantData)
            .orElse(null);
        
        if (variant == null) return null;
        
        if (entity.isBaby() && VanillaBackport.CLIENT_CONFIG.babyChickens.get()) {
            ResourceLocation texture = variant.babyTexture().map(ClientAsset::path).orElse(null);
            if (texture == null) return null;
            
            return Skin.<ChickenModel<Chicken>>builder()
                .texture(texture)
                .model(this.babyModel)
                .suppressYouth()
                .build();
        }
        
        var info = variant.modelAndTexture();
        boolean fallback = VariantUtils.matches(ChickenVariants.REGISTRIES, variant, ChickenVariants.TEMPERATE) || ClientCompat.hasQuarkChickenTexture(entity);
        
        return Skin.<ChickenModel<Chicken>>builder()
            .texture(fallback ? null : info.asset().path())
            .model(info.model() == ChickenVariant.ModelType.COLD ? this.coldModel : null)
            .build();
    }
}