package com.blackgear.vanillabackport.client.api.modules.mob_rendering;

import com.blackgear.vanillabackport.core.VanillaBackport;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.util.function.BooleanSupplier;

@Environment(EnvType.CLIENT) @FunctionalInterface
public interface RenderConditions extends BooleanSupplier {
    RenderConditions DEFAULT = () -> true;
    RenderConditions FARM_ANIMALS = VanillaBackport.COMMON_CONFIG.hasFarmAnimalVariants::get;
    RenderConditions SHEEP_UNDERCOAT = VanillaBackport.CLIENT_CONFIG.useSheepWoolUndercoat::get;
    RenderConditions BATS = VanillaBackport.CLIENT_CONFIG.hasUpdatedBatModel::get;
    RenderConditions BABY_MODELS = VanillaBackport.CLIENT_CONFIG.hasUpdatedBabyModels::get;
    RenderConditions RABBIT = VanillaBackport.CLIENT_CONFIG.hasUpdatedRabbitRendering::get;
    RenderConditions ZOMBIE_HORSE = VanillaBackport.CLIENT_CONFIG.hasZombieHorseRetexture::get;

    boolean apply();
    
    @Override
    default boolean getAsBoolean() {
        return this.apply();
    }
}