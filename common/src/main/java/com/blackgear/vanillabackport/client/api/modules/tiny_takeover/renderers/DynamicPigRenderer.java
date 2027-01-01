package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyPigModel;
import com.blackgear.vanillabackport.client.level.model.entity.pig.ColdPigModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.ClientAsset;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariants;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.compat.ClientCompat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.PigModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Pig;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicPigRenderer extends DynamicEntityRenderer<Pig, PigModel<Pig>> {
    private final PigModel<Pig> babyModel;
    private final PigModel<Pig> coldModel;

    public DynamicPigRenderer(EntityRendererProvider.Context context) {
        this.babyModel = new BabyPigModel<>(context.bakeLayer(ModModelLayers.PIG_BABY));
        this.coldModel = new ColdPigModel<>(context.bakeLayer(ModModelLayers.COLD_PIG));
    }
    
    @Override
    public @Nullable Skin<PigModel<Pig>> resolve(Pig entity) {
        if (!RenderConditions.FARM_ANIMALS.apply()) return null;
        
        PigVariant variant = VariantDataHolder.<PigVariant>getHolder(entity)
            .flatMap(VariantDataHolder::getVariantData)
            .orElse(null);
        
        if (variant == null) return null;
        
        if (entity.isBaby() && VanillaBackport.CLIENT_CONFIG.babyPigs.get()) {
            ResourceLocation texture = variant.babyTexture().map(ClientAsset::path).orElse(null);
            if (texture == null) return null;
            
            return Skin.<PigModel<Pig>>builder()
                .texture(texture)
                .model(this.babyModel)
                .suppressYouth()
                .build();
        }
        
        var info = variant.modelAndTexture();
        boolean fallback = VariantUtils.matches(PigVariants.REGISTRIES, variant, PigVariants.TEMPERATE) || ClientCompat.hasQuarkPigTexture(entity);
        
        return Skin.<PigModel<Pig>>builder()
            .texture(fallback ? null : info.asset().path())
            .model(info.model() == PigVariant.ModelType.COLD ? this.coldModel : null)
            .build();
    }
}