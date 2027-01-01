package com.blackgear.vanillabackport.common.api.modules.sound_variant.cat;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant.CatSoundSet;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public class CatSoundVariants {
    public static final BuiltInCoreRegistry<CatSoundVariant> REGISTRIES = BuiltInCoreRegistry.create(ResourceLocation.withDefaultNamespace("cat_sound_variants"), VanillaBackport.NAMESPACE);
    
    public static final RegistryKey<CatSoundVariant> CLASSIC = register(SoundSet.CLASSIC, ModSoundEvents.CAT_CLASSIC_SOUND_SET.get());
    public static final RegistryKey<CatSoundVariant> ROYAL = register(SoundSet.ROYAL, ModSoundEvents.CAT_ROYAL_SOUND_SET.get());

    private static RegistryKey<CatSoundVariant> register(SoundSet soundSet, CatSoundSet set) {
        return REGISTRIES.registerKey(soundSet.getIdentifier(), new CatSoundVariant(set, ModSoundEvents.BABY_CAT_SOUND_SET.get()));
    }

    public static CatSoundVariant pickRandomSoundVariant(RandomSource random) {
        return REGISTRIES.getRandomElement(random);
    }
    
    public enum SoundSet {
        CLASSIC("classic"),
        ROYAL("royal");

        private final String identifier;
        
        SoundSet(String identifier) {
            this.identifier = identifier;
        }

        public String getIdentifier() {
            return this.identifier;
        }
        
    }
}