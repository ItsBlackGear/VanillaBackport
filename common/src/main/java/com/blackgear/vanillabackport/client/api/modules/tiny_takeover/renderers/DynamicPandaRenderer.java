package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyPandaModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.Panda;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Environment(EnvType.CLIENT) @SuppressWarnings("unchecked")
public class DynamicPandaRenderer<T extends Panda, M extends EntityModel<T>> extends BabyMobRenderer<T, M> {
    public DynamicPandaRenderer(EntityRendererProvider.Context context) {
        this(context, texturesOf(context.getResourceManager()));
    }

    private DynamicPandaRenderer(EntityRendererProvider.Context context, Map<Panda.Gene, ResourceLocation> textures) {
        super((M) new BabyPandaModel<>(context.bakeLayer(ModModelLayers.PANDA_BABY)), axolotl -> textures.get(axolotl.getVariant()));
    }

    private static Map<Panda.Gene, ResourceLocation> texturesOf(ResourceManager manager) {
        return existing(manager, List.of(Panda.Gene.values()),
            gene -> ResourceLocation.withDefaultNamespace(String.format(Locale.ROOT, "textures/entity/panda/%s_panda_baby.png", gene.getSerializedName())));
    }
    
    @Override
    public @Nullable Skin<M> resolve(T entity) {
        return VanillaBackport.CLIENT_CONFIG.babyPandas.get() ? super.resolve(entity) : null;
    }
}