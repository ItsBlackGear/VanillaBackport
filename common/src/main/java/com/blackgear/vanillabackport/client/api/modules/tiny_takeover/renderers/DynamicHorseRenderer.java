package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyHorseModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HorseModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Variant;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class DynamicHorseRenderer extends BabyMobRenderer<Horse, HorseModel<Horse>> {
    public DynamicHorseRenderer(EntityRendererProvider.Context context) {
        this(context, texturesOf(context.getResourceManager()));
    }

    private DynamicHorseRenderer(EntityRendererProvider.Context context, Map<Variant, ResourceLocation> textures) {
        super(new BabyHorseModel<>(context.bakeLayer(ModModelLayers.HORSE_BABY)), horse -> textures.get(horse.getVariant()));
    }

    private static Map<Variant, ResourceLocation> texturesOf(ResourceManager manager) {
        return existing(manager, List.of(Variant.values()), variant -> {
            String id = variant == Variant.DARK_BROWN ? "darkbrown" : variant.name();
            return ResourceLocation.withDefaultNamespace(String.format(Locale.ROOT, "textures/entity/horse/horse_%s_baby.png", id.toLowerCase(Locale.ROOT)));
        });
    }
    
    @Override
    public @Nullable Skin<HorseModel<Horse>> resolve(Horse entity) {
        return VanillaBackport.CLIENT_CONFIG.babyHorses.get() ? super.resolve(entity) : null;
    }
}