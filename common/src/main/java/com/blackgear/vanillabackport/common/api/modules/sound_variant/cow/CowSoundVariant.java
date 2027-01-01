package com.blackgear.vanillabackport.common.api.modules.sound_variant.cow;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

public record CowSoundVariant(
    Optional<Holder<SoundEvent>> ambientSound,
    Optional<Holder<SoundEvent>> deathSound,
    Optional<Holder<SoundEvent>> hurtSound,
    Optional<Holder<SoundEvent>> stepSound
) {
    public CowSoundVariant(SoundEvent ambientSound, SoundEvent deathSound, SoundEvent hurtSound, SoundEvent stepSound) {
        this(Optional.of(Holder.direct(ambientSound)), Optional.of(Holder.direct(deathSound)), Optional.of(Holder.direct(hurtSound)), Optional.of(Holder.direct(stepSound)));
    }
    
    public static final Codec<CowSoundVariant> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("ambient_sound").forGetter(CowSoundVariant::ambientSound),
        BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("death_sound").forGetter(CowSoundVariant::deathSound),
        BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hurt_sound").forGetter(CowSoundVariant::hurtSound),
        BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("step_sound").forGetter(CowSoundVariant::stepSound)
    ).apply(instance, CowSoundVariant::new));
}