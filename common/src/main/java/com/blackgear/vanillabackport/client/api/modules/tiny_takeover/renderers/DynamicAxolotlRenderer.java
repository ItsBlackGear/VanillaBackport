package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyAxolotlModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Environment(EnvType.CLIENT) @SuppressWarnings("unchecked")
public class DynamicAxolotlRenderer<T extends Axolotl, M extends EntityModel<T>> extends BabyMobRenderer<T, M> {
    public DynamicAxolotlRenderer(EntityRendererProvider.Context context) {
        this(context, texturesOf(context.getResourceManager()));
    }

    private DynamicAxolotlRenderer(EntityRendererProvider.Context context, Map<Axolotl.Variant, ResourceLocation> textures) {
        super((M) new BabyAxolotlModel(context.bakeLayer(ModModelLayers.AXOLOTL_BABY)), axolotl -> textures.get(axolotl.getVariant()));
    }
    
    @Override
    public @Nullable Skin<M> resolve(T entity) {
        return VanillaBackport.CLIENT_CONFIG.babyAxolotls.get() ? super.resolve(entity) : null;
    }
    
    private static Map<Axolotl.Variant, ResourceLocation> texturesOf(ResourceManager manager) {
        return existing(manager, List.of(Axolotl.Variant.values()),
            variant -> ResourceLocation.withDefaultNamespace(String.format(Locale.ROOT, "textures/entity/axolotl/axolotl_%s_baby.png", variant.getName())));
    }
}