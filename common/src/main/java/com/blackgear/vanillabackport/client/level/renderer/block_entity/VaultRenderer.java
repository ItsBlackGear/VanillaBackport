package com.blackgear.vanillabackport.client.level.renderer.block_entity;

import com.blackgear.vanillabackport.common.level.block_entities.VaultBlockEntity;
import com.blackgear.vanillabackport.common.level.block_entities.vault.VaultClientData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

@Environment(EnvType.CLIENT)
public class VaultRenderer implements BlockEntityRenderer<VaultBlockEntity> {
    private final ItemRenderer itemRenderer;
    private final RandomSource random = RandomSource.create();
    
    public VaultRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }
    
    @Override
    public void render(VaultBlockEntity vault, float partialTick, PoseStack pose, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (VaultBlockEntity.Client.shouldDisplayActiveEffects(vault.getSharedData())) {
            Level level = vault.getLevel();
            if (level != null) {
                ItemStack stack = vault.getSharedData().getDisplayItem();
                if (!stack.isEmpty()) {
                    this.random.setSeed(stack.isEmpty() ? 187 : Item.getId(stack.getItem()) + stack.getDamageValue());
                    VaultClientData data = vault.getClientData();
                    renderItemInside(partialTick, level, pose, buffer, packedLight, stack, this.itemRenderer, data.previousSpin(), data.currentSpin(), this.random);
                }
            }
        }
    }
    
    public static void renderItemInside(float partialTick, Level level, PoseStack pose, MultiBufferSource buffer, int packedLight, ItemStack stack, ItemRenderer renderer, float previousSpin, float currentSpin, RandomSource random) {
        pose.pushPose();
        pose.translate(0.5F, 0.4F, 0.5F);
        pose.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp(partialTick, previousSpin, currentSpin)));
        renderMultipleFromCount(renderer, pose, buffer, packedLight, stack, random, level);
        pose.popPose();
    }
    
    public static void renderMultipleFromCount(ItemRenderer itemRenderer, PoseStack poseStack, MultiBufferSource buffer, int packedLight, ItemStack item, RandomSource random, Level level) {
        BakedModel model = itemRenderer.getModel(item, level, null, 0);
        renderMultipleFromCount(itemRenderer, poseStack, buffer, packedLight, item, model, model.isGui3d(), random);
    }
    
    private static void renderMultipleFromCount(ItemRenderer renderer, PoseStack pose, MultiBufferSource buffer, int packedLight, ItemStack stack, BakedModel model, boolean isGui3d, RandomSource random) {
        int amount = getRenderedAmount(stack.getCount());
        float x = model.getTransforms().ground.scale.x();
        float y = model.getTransforms().ground.scale.y();
        float z = model.getTransforms().ground.scale.z();
        if (!isGui3d) {
            float xo = -0.0F * (float)(amount - 1) * 0.5F * x;
            float yo = -0.0F * (float)(amount - 1) * 0.5F * y;
            float zo = -0.09375F * (float)(amount - 1) * 0.5F * z;
            pose.translate(xo, yo, zo);
        }
        
        for (int i = 0; i < amount; ++i) {
            pose.pushPose();
            if (i > 0) {
                if (isGui3d) {
                    float xo = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                    float yo = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                    float zo = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                    pose.translate(xo, yo, zo);
                } else {
                    float xo = (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                    float yo = (random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                    pose.translate(xo, yo, 0.0F);
                }
            }
            
            renderer.render(stack, ItemDisplayContext.GROUND, false, pose, buffer, packedLight, OverlayTexture.NO_OVERLAY, model);
            pose.popPose();
            if (!isGui3d) {
                pose.translate(0.0F * x, 0.0F * y, 0.09375F * z);
            }
        }
    }
    
    static int getRenderedAmount(int count) {
        if (count <= 1) {
            return 1;
        } else if (count <= 16) {
            return 2;
        } else if (count <= 32) {
            return 3;
        } else {
            return count <= 48 ? 4 : 5;
        }
    }
}