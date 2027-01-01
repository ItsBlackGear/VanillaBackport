package com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant.WolfSoundSet;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class WolfSoundVariants {
    public static final BuiltInCoreRegistry<WolfSoundVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("wolf_sound_variants"), VanillaBackport.NAMESPACE);
    
    public static final RegistryKey<WolfSoundVariant> CLASSIC = register(SoundSet.CLASSIC, ModSoundEvents.WOLF_CLASSIC_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> PUGLIN = register(SoundSet.PUGLIN, ModSoundEvents.WOLF_PUGLIN_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> SAD = register(SoundSet.SAD, ModSoundEvents.WOLF_SAD_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> ANGRY = register(SoundSet.ANGRY, ModSoundEvents.WOLF_ANGRY_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> GRUMPY = register(SoundSet.GRUMPY, ModSoundEvents.WOLF_GRUMPY_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> BIG = register(SoundSet.BIG, ModSoundEvents.WOLF_BIG_SOUND_SET.get());
    public static final RegistryKey<WolfSoundVariant> CUTE = register(SoundSet.CUTE, ModSoundEvents.WOLF_CUTE_SOUND_SET.get());

    private static RegistryKey<WolfSoundVariant> register(SoundSet soundSet, WolfSoundSet set) {
        return REGISTRIES.registerKey(soundSet.getIdentifier(), new WolfSoundVariant(set, ModSoundEvents.BABY_WOLF_SOUND_SET.get()));
    }

    public static WolfSoundVariant pickRandomSoundVariant(RandomSource random) {
        return REGISTRIES.getRandomElement(random);
    }
    
    public enum SoundSet {
        CLASSIC("classic"),
        PUGLIN("puglin"),
        SAD("sad"),
        ANGRY("angry"),
        GRUMPY("grumpy"),
        BIG("big"),
        CUTE("cute");

        private final String identifier;
        
        SoundSet(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return this.identifier;
        }
        
    }
}