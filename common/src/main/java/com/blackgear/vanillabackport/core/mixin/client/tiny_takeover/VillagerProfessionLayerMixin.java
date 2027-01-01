package com.blackgear.vanillabackport.core.mixin.client.tiny_takeover;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.DynamicEntityRenderers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VillagerHeadModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.layers.VillagerProfessionLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerDataHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(VillagerProfessionLayer.class)
public abstract class VillagerProfessionLayerMixin<T extends LivingEntity & VillagerDataHolder, M extends EntityModel<T> & VillagerHeadModel> extends RenderLayer<T, M> {
    public VillagerProfessionLayerMixin(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }
    
    @WrapOperation(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/entity/layers/VillagerProfessionLayer;renderColoredCutoutModel(Lnet/minecraft/client/model/EntityModel;Lnet/minecraft/resources/ResourceLocation;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;I)V",
            ordinal = 0
        )
    )
    @SuppressWarnings("unchecked")
    private void wrapTypeTextureRender(EntityModel<LivingEntity> model, ResourceLocation texture, PoseStack pose, MultiBufferSource buffer, int packedLight, LivingEntity entity, int color, Operation<Void> original) {
        if ((entity instanceof Villager || entity instanceof ZombieVillager) && entity.isBaby() && DynamicEntityRenderers.hasDynamicModel(this, (T) entity)) {
            String folder = entity instanceof Villager ? "villager" : "zombie_villager";
            String prefix = "textures/entity/" + folder + "/type/";
            String path = texture.getPath();
            if (path.startsWith(prefix)) {
                ResourceLocation babyTexture = ResourceLocation.fromNamespaceAndPath(
                    texture.getNamespace(),
                    "textures/entity/" + folder + "/baby/" + path.substring(prefix.length())
                );
                if (Minecraft.getInstance().getResourceManager().getResource(babyTexture).isPresent()) {
                    texture = babyTexture;
                }
            }
        }
        original.call(model, texture, pose, buffer, packedLight, entity, color);
    }
}