package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.AdultRabbitModel;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyRabbitModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.ChatFormatting;
import net.minecraft.client.model.RabbitModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.Rabbit;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicRabbitRenderer extends DynamicEntityRenderer<Rabbit, RabbitModel<Rabbit>> {
    private static final ResourceLocation TOAST = ResourceLocation.withDefaultNamespace("textures/entity/rabbit/rabbit_toast.png");
    private static final ResourceLocation BABY_TOAST = ResourceLocation.withDefaultNamespace("textures/entity/rabbit/rabbit_toast_baby.png");
    
    private final RabbitModel<Rabbit> adultModel;
    private final RabbitModel<Rabbit> babyModel;
    private final ResourceManager manager;
    
    public DynamicRabbitRenderer(EntityRendererProvider.Context context) {
        this.adultModel = new AdultRabbitModel<>(context.bakeLayer(ModModelLayers.RABBIT_ADULT));
        this.babyModel = new BabyRabbitModel<>(context.bakeLayer(ModModelLayers.RABBIT_BABY));
        this.manager = context.getResourceManager();
    }
    
    @Override
    public @Nullable Skin<RabbitModel<Rabbit>> resolve(Rabbit rabbit) {
        if (!RenderConditions.RABBIT.apply()) return null;
        
        String name = ChatFormatting.stripFormatting(rabbit.getName().getString());
        
        if ("Toast".equals(name)) {
            if (rabbit.isBaby() && RenderConditions.BABY_MODELS.apply() && VanillaBackport.CLIENT_CONFIG.babyRabbits.get()) {
                return Skin.<RabbitModel<Rabbit>>builder().texture(BABY_TOAST).model(this.babyModel).build();
            } else {
                return Skin.<RabbitModel<Rabbit>>builder().texture(TOAST).model(this.adultModel).build();
            }
        } else {
            Rabbit.Variant variant = rabbit.getVariant();
            String id = variant == Rabbit.Variant.EVIL ? "caerbannog" : variant.getSerializedName();
            if (rabbit.isBaby()) {
                ResourceLocation texture = ResourceLocation.withDefaultNamespace("textures/entity/rabbit/rabbit_" + id + "_baby.png");
                if (this.manager.getResource(texture).isPresent()) {
                    return Skin.<RabbitModel<Rabbit>>builder().texture(texture).model(this.babyModel).build();
                }
            } else {
                ResourceLocation texture = ResourceLocation.withDefaultNamespace("textures/entity/rabbit/rabbit_" + id + ".png");
                if (this.manager.getResource(texture).isPresent()) {
                    return Skin.<RabbitModel<Rabbit>>builder().texture(texture).model(this.adultModel).build();
                }
            }
        }
        
        return null;
    }
}