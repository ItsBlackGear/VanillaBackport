package com.blackgear.vanillabackport.common.registries.entities;

import com.blackgear.platform.common.data.entity.SyncedDataKey;
import com.blackgear.platform.common.data.entity.SyncedDataKey.SyncMode;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariants;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.chicken.ChickenVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.frog.FrogDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfDataVariant;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModSyncedEntityData {
    public static final SyncedDataKey<RegistryKey<CowVariant>> COW_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("cow_variants"),
        RegistryKey.streamCodec(),
        () -> CowVariants.TEMPERATE,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<PigVariant>> PIG_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("pig_variants"),
        RegistryKey.streamCodec(),
        () -> PigVariants.TEMPERATE,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<ChickenVariant>> CHICKEN_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("chicken_variants"),
        RegistryKey.streamCodec(),
        () -> ChickenVariants.TEMPERATE,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<WolfDataVariant>> WOLF_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("wolf_variants"),
        RegistryKey.streamCodec(),
        () -> RegistryKey.of("minecraft", "pale"),
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<CatDataVariant>> CAT_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("cat_variants"),
        RegistryKey.streamCodec(),
        () -> RegistryKey.of("minecraft", "tabby"),
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<FrogDataVariant>> FROG_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("frog_variants"),
        RegistryKey.streamCodec(),
        () -> RegistryKey.of("minecraft", "temperate"),
        SyncMode.TRACKING_ONLY);
    
    public static final SyncedDataKey<RegistryKey<WolfSoundVariant>> WOLF_SOUND_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("wolf_sound_variants"),
        RegistryKey.streamCodec(),
        () -> WolfSoundVariants.CLASSIC,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<CatSoundVariant>> CAT_SOUND_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("cat_sound_variants"),
        RegistryKey.streamCodec(),
        () -> CatSoundVariants.CLASSIC,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<CowSoundVariant>> COW_SOUND_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("cow_sound_variants"),
        RegistryKey.streamCodec(),
        () -> CowSoundVariants.CLASSIC,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<ChickenSoundVariant>> CHICKEN_SOUND_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("chicken_sound_variants"),
        RegistryKey.streamCodec(),
        () -> ChickenSoundVariants.CLASSIC,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<RegistryKey<PigSoundVariant>> PIG_SOUND_VARIANTS = SyncedDataKey.create(
        VanillaBackport.resource("pig_sound_variants"),
        RegistryKey.streamCodec(),
        () -> PigSoundVariants.CLASSIC,
        SyncMode.TRACKING_ONLY);
    
    public static final SyncedDataKey<Boolean> IS_BABY = SyncedDataKey.create(
        VanillaBackport.resource("is_baby"),
        ByteBufCodecs.BOOL,
        () -> false,
        SyncMode.TRACKING_ONLY);
    public static final SyncedDataKey<Boolean> AGE_LOCKED = SyncedDataKey.create(
        VanillaBackport.resource("age_locked"),
        ByteBufCodecs.BOOL,
        () -> false,
        SyncMode.TRACKING_ONLY);
    
    public static final SyncedDataKey<Boolean> FROSTBITE_CONVERSION = SyncedDataKey.create(
        VanillaBackport.resource("frostbite_conversion"),
        ByteBufCodecs.BOOL,
        () -> false,
        SyncMode.TRACKING_ONLY);
    
    public static void init() {}
}