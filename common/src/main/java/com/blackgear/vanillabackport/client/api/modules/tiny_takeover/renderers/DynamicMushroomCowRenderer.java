package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.baby.BabyCowModel;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.CowModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.animal.MushroomCow;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Environment(EnvType.CLIENT)
public class DynamicMushroomCowRenderer extends BabyMobRenderer<MushroomCow, CowModel<MushroomCow>> {
    public DynamicMushroomCowRenderer(EntityRendererProvider.Context context) {
        this(context, texturesOf(context.getResourceManager()));
    }

    private DynamicMushroomCowRenderer(EntityRendererProvider.Context context, Map<MushroomCow.MushroomType, ResourceLocation> textures) {
        super(new BabyCowModel<>(context.bakeLayer(ModModelLayers.MUSHROOM_COW_BABY)), axolotl -> textures.get(axolotl.getVariant()));
    }

    private static Map<MushroomCow.MushroomType, ResourceLocation> texturesOf(ResourceManager manager) {
        return existing(manager, List.of(MushroomCow.MushroomType.values()),
            gene -> ResourceLocation.withDefaultNamespace(String.format(Locale.ROOT, "textures/entity/cow/mooshroom_%s_baby.png", gene.getSerializedName())));
    }
    
    @Override
    public @Nullable Skin<CowModel<MushroomCow>> resolve(MushroomCow entity) {
        return VanillaBackport.CLIENT_CONFIG.babyMooshrooms.get() ? super.resolve(entity) : null;
    }
}