package com.blackgear.vanillabackport.common.level.entities.mob.animal.pig;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.ClientAsset;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.ModelAndTexture;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnPrioritySelectors;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.check.raw.RawBiomeCheck;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.tags.ModBiomeTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

import java.util.Optional;

public class PigVariants {
    public static final BuiltInCoreRegistry<PigVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("pig_variants"), VanillaBackport.NAMESPACE);

    public static final RegistryKey<PigVariant> TEMPERATE = register("temperate",
        PigVariant.ModelType.NORMAL,
        "pig",
        "pig_temperate_baby",
        SpawnPrioritySelectors.fallback(0));
    public static final RegistryKey<PigVariant> WARM = register("warm",
        PigVariant.ModelType.NORMAL,
        "pig_warm",
        "pig_warm_baby",
        ModBiomeTags.SPAWNS_WARM_VARIANT_FARM_ANIMALS);
    public static final RegistryKey<PigVariant> COLD = register("cold",
        PigVariant.ModelType.COLD,
        "pig_cold",
        "pig_cold_baby",
        ModBiomeTags.SPAWNS_COLD_VARIANT_FARM_ANIMALS);

    private static RegistryKey<PigVariant> register(String key, PigVariant.ModelType type, String adultAssetId, String babyAssetId, TagKey<Biome> biome) {
        return register(key, type, adultAssetId, babyAssetId, SpawnPrioritySelectors.single(new RawBiomeCheck(biome), 1));
    }

    private static RegistryKey<PigVariant> register(String key, PigVariant.ModelType type, String adultAssetId, String babyAssetId, SpawnPrioritySelectors selectors) {
        ResourceLocation adultPath = ResourceLocation.withDefaultNamespace("entity/pig/" + adultAssetId);
        ResourceLocation babyPath = ResourceLocation.withDefaultNamespace("entity/pig/" + babyAssetId);
        return REGISTRIES.registerKey(key, new PigVariant(new ModelAndTexture<>(type, adultPath), Optional.of(new ClientAsset(babyPath)), selectors));
    }
}