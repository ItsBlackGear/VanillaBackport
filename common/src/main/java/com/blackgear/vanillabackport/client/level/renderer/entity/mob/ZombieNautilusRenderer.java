package com.blackgear.vanillabackport.client.level.renderer.entity.mob;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers.DynamicNautilusVariantRenderer;
import com.blackgear.vanillabackport.client.level.layer.SimpleEquipmentLayer;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.NautilusModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.AbstractNautilus;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.nautilus.ZombieNautilus;
import com.blackgear.vanillabackport.common.level.items.NautilusArmorItem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import java.util.Optional;

@Environment(EnvType.CLIENT)
public class ZombieNautilusRenderer extends MobRenderer<ZombieNautilus, NautilusModel<ZombieNautilus>> {
    private static final ResourceLocation NAUTILUS_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/nautilus/zombie_nautilus.png");
    private final DynamicEntityRenderer<ZombieNautilus, NautilusModel<ZombieNautilus>> renderer;
    private final NautilusModel<ZombieNautilus> fallback;
    
    public ZombieNautilusRenderer(EntityRendererProvider.Context context) {
        super(context, new NautilusModel<>(context.bakeLayer(ModModelLayers.ZOMBIE_NAUTILUS)), 0.7F);
        this.renderer = new DynamicNautilusVariantRenderer(context);
        this.fallback = new NautilusModel<>(context.bakeLayer(ModModelLayers.ZOMBIE_NAUTILUS));
        this.addLayer(new SimpleEquipmentLayer<>(
            this,
            entity -> entity.getBodyArmorItem().getItem() instanceof NautilusArmorItem armor
                ? Optional.ofNullable(armor.getTexture())
                : Optional.empty(),
            entity -> true,
            new NautilusModel<>(context.bakeLayer(ModModelLayers.NAUTILUS_ARMOR)),
            null
        ));
        this.addLayer(SimpleEquipmentLayer.of(
            this,
            NautilusRenderer.NAUTILUS_SADDLE_LOCATION,
            AbstractNautilus::isSaddled,
            new NautilusModel<>(context.bakeLayer(ModModelLayers.NAUTILUS_SADDLE)),
            null
        ));
    }
    
    @Override
    public ResourceLocation getTextureLocation(ZombieNautilus entity) {
        Skin<NautilusModel<ZombieNautilus>> skin = this.renderer.resolve(entity);
        return skin != null && skin.texture() != null ? skin.texture() : NAUTILUS_LOCATION;
    }
    
    @Override
    public void render(ZombieNautilus entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        Skin<NautilusModel<ZombieNautilus>> skin = this.renderer.resolve(entity);
        NautilusModel<ZombieNautilus> previous = this.model;
        this.model = skin != null && skin.model() != null ? skin.model() : this.fallback;
        try {
            super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        } finally {
            this.model = previous;
        }
    }
}