package com.blackgear.vanillabackport.common.api.modules.sound_variant.cow;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class CowSoundVariants {
    public static final BuiltInCoreRegistry<CowSoundVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("cow_sound_variants"), VanillaBackport.NAMESPACE);
    
    public static final RegistryKey<CowSoundVariant> CLASSIC = register(SoundSet.CLASSIC, ModSoundEvents.COW_CLASSIC_SOUND_SET.get());
    public static final RegistryKey<CowSoundVariant> MOODY = register(SoundSet.MOODY, ModSoundEvents.COW_MOODY_SOUND_SET.get());

    private static RegistryKey<CowSoundVariant> register(SoundSet soundSet, CowSoundVariant set) {
        return REGISTRIES.registerKey(soundSet.getIdentifier(), set);
    }
    
    public static CowSoundVariant pickRandomSoundVariant(RandomSource random) {
        return REGISTRIES.getRandomElement(random);
    }

    public enum SoundSet {
        CLASSIC("classic"),
        MOODY("moody");

        private final String identifier;
        
        SoundSet(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return this.identifier;
        }
        
    }
}