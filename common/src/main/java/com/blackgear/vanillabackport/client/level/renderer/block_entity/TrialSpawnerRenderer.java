package com.blackgear.vanillabackport.client.level.renderer.block_entity;

import com.blackgear.vanillabackport.common.level.block_entities.TrialSpawnerBlockEntity;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawner;
import com.blackgear.vanillabackport.common.level.block_entities.trial_spawner.TrialSpawnerStateData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

@Environment(EnvType.CLIENT)
public class TrialSpawnerRenderer implements BlockEntityRenderer<TrialSpawnerBlockEntity> {
    private final EntityRenderDispatcher renderer;
    
    public TrialSpawnerRenderer(BlockEntityRendererProvider.Context context) {
        this.renderer = context.getEntityRenderer();
    }
    
    @Override
    public void render(TrialSpawnerBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        Level level = blockEntity.getLevel();
        if (level != null) {
            TrialSpawner trialSpawner = blockEntity.getTrialSpawner();
            TrialSpawnerStateData trialSpawnerData = trialSpawner.getStateData();
            Entity entity = trialSpawnerData.getOrCreateDisplayEntity(trialSpawner, level, trialSpawner.getState());
            if (entity != null) {
                poseStack.pushPose();
                poseStack.translate(0.5F, 0.0F, 0.5F);

                float scale = 0.53125F;
                float maxLength = Math.max(entity.getBbWidth(), entity.getBbHeight());
                if (maxLength > 1.0) {
                    scale /= maxLength;
                }
                
                poseStack.translate(0.0F, 0.4F, 0.0F);
                poseStack.mulPose(Axis.YP.rotationDegrees((float) Mth.lerp(partialTick, trialSpawnerData.getOSpin(), trialSpawnerData.getSpin()) * 10.0F));
                poseStack.translate(0.0F, -0.2F, 0.0F);
                poseStack.mulPose(Axis.XP.rotationDegrees(-30.0F));
                poseStack.scale(scale, scale, scale);
                this.renderer.render(entity, 0.0F, 0.0F, 0.0F, 0.0F, partialTick, poseStack, buffer, packedLight);
                
                poseStack.popPose();
            }
        }
    }
}