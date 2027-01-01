package com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers;

import com.blackgear.vanillabackport.client.api.modules.mob_rendering.Skin;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.VariantRenderer;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.frog.FrogDataVariant;
import com.blackgear.vanillabackport.core.compat.ClientCompat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.FrogModel;
import net.minecraft.world.entity.animal.frog.Frog;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class DynamicFrogRenderer extends VariantRenderer<Frog, FrogModel<Frog>, FrogDataVariant> {

    @Override
    public @Nullable Skin<FrogModel<Frog>> resolve(Frog frog, FrogDataVariant variant) {
        return ClientCompat.hasQuarkFrogTexture(frog)
            ? null
            : Skin.<FrogModel<Frog>>builder()
                .texture(variant.assetInfo().path())
                .build();
    }
}