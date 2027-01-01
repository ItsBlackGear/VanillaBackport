package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyCowModel;
import com.blackgear.vanillabackport.client.level.model.entity.cow.ColdCowModel;
import com.blackgear.vanillabackport.client.level.model.entity.cow.WarmCowModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.ClientAsset;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariants;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.compat.ClientCompat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.CowModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.animal.Cow;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

@Environment(EnvType.CLIENT)
public class DynamicCowRenderer extends DynamicEntityRenderer<Cow, CowModel<Cow>> {
    private final Map<CowVariant.ModelType, CowModel<Cow>> babyModels;
    private final Map<CowVariant.ModelType, CowModel<Cow>> adultModels;
    
    public DynamicCowRenderer(EntityRendererProvider.Context context) {
        this.babyModels = Map.of(
            CowVariant.ModelType.NORMAL, new BabyCowModel<>(context.bakeLayer(ModModelLayers.COW_BABY)),
            CowVariant.ModelType.WARM, new BabyCowModel<>(context.bakeLayer(ModModelLayers.WARM_COW_BABY)),
            CowVariant.ModelType.COLD, new BabyCowModel<>(context.bakeLayer(ModModelLayers.COLD_COW_BABY))
        );
        
        this.adultModels = Map.of(
            CowVariant.ModelType.WARM, new WarmCowModel<>(context.bakeLayer(ModModelLayers.WARM_COW)),
            CowVariant.ModelType.COLD, new ColdCowModel<>(context.bakeLayer(ModModelLayers.COLD_COW))
        );
    }
    
    @Override
    public @Nullable Skin<CowModel<Cow>> resolve(Cow entity) {
        if (!RenderConditions.FARM_ANIMALS.apply()) return null;
        
        CowVariant variant = VariantDataHolder.<CowVariant>getHolder(entity)
            .flatMap(VariantDataHolder::getVariantData)
            .orElse(null);
        
        if (variant == null) return null;
        
        var info = variant.modelAndTexture();
        if (entity.isBaby() && VanillaBackport.CLIENT_CONFIG.babyCows.get()) {
            ResourceLocation texture = variant.babyTexture().map(ClientAsset::path).orElse(null);
            if (texture == null) return null;
            
            return Skin.<CowModel<Cow>>builder()
                .texture(texture)
                .model(this.babyModels.get(info.model()))
                .suppressYouth()
                .build();
        }
        
        boolean fallback = VariantUtils.matches(CowVariants.REGISTRIES, variant, CowVariants.TEMPERATE) || ClientCompat.hasQuarkCowTexture(entity);
        return Skin.<CowModel<Cow>>builder()
            .texture(fallback ? null : info.asset().path())
            .model(this.adultModels.get(info.model()))
            .build();
    }
}