package com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken;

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

public class ChickenVariants {
    public static final BuiltInCoreRegistry<ChickenVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("chicken_variants"), VanillaBackport.NAMESPACE);

    public static final RegistryKey<ChickenVariant> TEMPERATE = register("temperate",
        ChickenVariant.ModelType.NORMAL,
        ResourceLocation.withDefaultNamespace("entity/chicken"),
        ResourceLocation.withDefaultNamespace("entity/chicken/chicken_temperate_baby"),
        SpawnPrioritySelectors.fallback(0));
    public static final RegistryKey<ChickenVariant> WARM = register("warm",
        ChickenVariant.ModelType.NORMAL,
        "chicken_warm",
        "chicken_warm_baby",
        ModBiomeTags.SPAWNS_WARM_VARIANT_FARM_ANIMALS);
    public static final RegistryKey<ChickenVariant> COLD = register("cold",
        ChickenVariant.ModelType.COLD,
        "chicken_cold",
        "chicken_cold_baby",
        ModBiomeTags.SPAWNS_COLD_VARIANT_FARM_ANIMALS);

    private static RegistryKey<ChickenVariant> register(String key, ChickenVariant.ModelType type, String adultAssetId, String babyAssetId, TagKey<Biome> biome) {
        ResourceLocation adultPath = ResourceLocation.withDefaultNamespace("entity/chicken/" + adultAssetId);
        ResourceLocation babyPath = ResourceLocation.withDefaultNamespace("entity/chicken/" + babyAssetId);
        return register(key, type, adultPath, babyPath, SpawnPrioritySelectors.single(new RawBiomeCheck(biome), 1));
    }

    private static RegistryKey<ChickenVariant> register(String key, ChickenVariant.ModelType type, ResourceLocation adultAssetId, ResourceLocation babyAssetId, SpawnPrioritySelectors selectors) {
        return REGISTRIES.registerKey(key, new ChickenVariant(new ModelAndTexture<>(type, adultAssetId), Optional.of(new ClientAsset(babyAssetId)), selectors));
    }
}