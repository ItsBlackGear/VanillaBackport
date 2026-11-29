package com.blackgear.vanillabackport.client.level.renderer.entity.mob;

import com.blackgear.vanillabackport.client.level.layer.SkeletonClothingLayer;
import com.blackgear.vanillabackport.client.level.model.entity.BoggedModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.AbstractSkeleton;

@Environment(EnvType.CLIENT)
public class BoggedRenderer extends SkeletonRenderer {
	private static final ResourceLocation BOGGED_SKELETON_LOCATION = new ResourceLocation("textures/entity/skeleton/bogged.png");
	private static final ResourceLocation BOGGED_OUTER_LAYER_LOCATION = new ResourceLocation("textures/entity/skeleton/bogged_overlay.png");
	
	public BoggedRenderer(EntityRendererProvider.Context context) {
		super(context, ModModelLayers.BOGGED, ModModelLayers.BOGGED_INNER_ARMOR, ModModelLayers.BOGGED_OUTER_ARMOR);
		this.model = new BoggedModel(context.bakeLayer(ModModelLayers.BOGGED));
		this.addLayer(new SkeletonClothingLayer<>(this, context.getModelSet(), ModModelLayers.BOGGED_OUTER_LAYER, BOGGED_OUTER_LAYER_LOCATION));
	}
	
	@Override
	public ResourceLocation getTextureLocation(AbstractSkeleton entity) {
		return BOGGED_SKELETON_LOCATION;
	}
}