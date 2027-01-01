package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.VariantRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.NautilusModel;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.ZombieNautilusCoralModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilus;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilusVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilusVariants;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicNautilusVariantRenderer extends VariantRenderer<ZombieNautilus, NautilusModel<ZombieNautilus>, ZombieNautilusVariant> {
    private final NautilusModel<ZombieNautilus> normal;
    private final NautilusModel<ZombieNautilus> warm;

    public DynamicNautilusVariantRenderer(EntityRendererProvider.Context context) {
        this.normal = new NautilusModel<>(context.bakeLayer(ModModelLayers.ZOMBIE_NAUTILUS));
        this.warm = new ZombieNautilusCoralModel<>(context.bakeLayer(ModModelLayers.ZOMBIE_NAUTILUS_CORAL));
    }

    @Override
    protected @Nullable Skin<NautilusModel<ZombieNautilus>> resolve(ZombieNautilus nautilus, ZombieNautilusVariant variant) {
        boolean fallback = VariantUtils.matches(ZombieNautilusVariants.REGISTRIES, variant, ZombieNautilusVariants.TEMPERATE);
        var info = variant.modelAndTexture();
        return Skin.<NautilusModel<ZombieNautilus>>builder()
            .texture(fallback ? null : info.asset().path())
            .model(info.model() == ZombieNautilusVariant.ModelType.WARM ? this.warm : this.normal)
            .build();
    }
}