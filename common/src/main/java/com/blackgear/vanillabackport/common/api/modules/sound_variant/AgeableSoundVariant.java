package com.blackgear.vanillabackport.common.api.modules.sound_variant;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public interface AgeableSoundVariant<T> {
    static <T, S extends AgeableSoundVariant<T>> Codec<S> codec (Codec<T> element, Factory<T, S> factory) {
        return RecordCodecBuilder.create(instance -> instance.group(
            element.fieldOf("adult_sounds").forGetter(AgeableSoundVariant::adultSounds),
            element.fieldOf("baby_sounds").forGetter(AgeableSoundVariant::babySounds)
        ).apply(instance, factory::create));
    }
    
    T adultSounds();
    
    T babySounds();
    
    @FunctionalInterface
    public interface Factory<T, S extends AgeableSoundVariant<T>> {
        S create(T adultSounds, T babySounds);
    }
}