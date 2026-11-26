package com.blackgear.vanillabackport.client.level.renderer.entity;

import com.blackgear.vanillabackport.client.level.renderer.block_entity.VaultRenderer;
import com.blackgear.vanillabackport.common.level.entities.OminousItemSpawner;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

@Environment(EnvType.CLIENT)
public class OminousItemSpawnerRenderer extends EntityRenderer<OminousItemSpawner> {
    private final ItemRenderer itemRenderer;
    
    public OminousItemSpawnerRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }
    
    @Override
    public ResourceLocation getTextureLocation(OminousItemSpawner entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
    
    @Override
    public void render(OminousItemSpawner spawner, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        ItemStack stack = spawner.getItem();
        if (!stack.isEmpty()) {
            poseStack.pushPose();
            if (spawner.tickCount <= 50) {
                float scale = Math.min(spawner.tickCount + packedLight, 50.0F) / 50.0F;
                poseStack.scale(scale, scale, scale);
            }
            
            Level level = spawner.level();
            float previousSpin = Mth.wrapDegrees((float) (level.getGameTime() - 1L)) * 40.0F;
            float currentSpin = Mth.wrapDegrees((float) level.getGameTime()) * 40.0F;
            poseStack.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp(packedLight, previousSpin, currentSpin)));
            VaultRenderer.renderMultipleFromCount(this.itemRenderer, poseStack, buffer, 15728880, stack, level.random, level);
            poseStack.popPose();
        }
    }
}