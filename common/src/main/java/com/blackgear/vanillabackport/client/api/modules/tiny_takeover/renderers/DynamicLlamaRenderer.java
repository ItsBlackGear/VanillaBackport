package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyLlamaModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.LlamaModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.horse.Llama;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class DynamicLlamaRenderer<T extends Llama> extends BabyMobRenderer<T, LlamaModel<T>> {
    public DynamicLlamaRenderer(EntityRendererProvider.Context context) {
        this(context, texturesOf(context.getResourceManager()));
    }
    
    public DynamicLlamaRenderer(EntityRendererProvider.Context context, Map<Llama.Variant, ResourceLocation> textures) {
        super(new BabyLlamaModel<>(context.bakeLayer(ModModelLayers.LLAMA_BABY)), llama -> textures.get(llama.getVariant()));
    }
    
    private static Map<Llama.Variant, ResourceLocation> texturesOf(ResourceManager manager) {
        return existing(manager, List.of(Llama.Variant.values()),
            variant -> ResourceLocation.withDefaultNamespace(String.format(Locale.ROOT, "textures/entity/llama/llama_%s_baby.png", variant.getSerializedName())));
    }
    
    @Override
    public @Nullable Skin<LlamaModel<T>> resolve(T entity) {
        return VanillaBackport.CLIENT_CONFIG.babyLlamas.get() ? super.resolve(entity) : null;
    }
}