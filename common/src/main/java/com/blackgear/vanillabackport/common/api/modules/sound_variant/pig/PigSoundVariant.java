package com.blackgear.vanillabackport.common.api.modules.sound_variant.pig;

import com.blackgear.vanillabackport.common.api.modules.sound_variant.AgeableSoundVariant;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

import java.util.Optional;

public record PigSoundVariant(PigSoundSet adultSounds, PigSoundSet babySounds) implements AgeableSoundVariant<PigSoundVariant.PigSoundSet> {
    public static final Codec<PigSoundVariant> CODEC = AgeableSoundVariant.codec(PigSoundSet.CODEC, PigSoundVariant::new);
    
    public record PigSoundSet(
        Optional<Holder<SoundEvent>> ambientSound,
        Optional<Holder<SoundEvent>> deathSound,
        Optional<Holder<SoundEvent>> hurtSound,
        Optional<Holder<SoundEvent>> stepSound
    ) {
        public PigSoundSet(SoundEvent ambientSound, SoundEvent deathSound, SoundEvent hurtSound, SoundEvent stepSound) {
            this(Optional.of(Holder.direct(ambientSound)), Optional.of(Holder.direct(deathSound)), Optional.of(Holder.direct(hurtSound)), Optional.of(Holder.direct(stepSound)));
        }
        
        public static final Codec<PigSoundSet> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("ambient_sound").forGetter(PigSoundSet::ambientSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("death_sound").forGetter(PigSoundSet::deathSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("hurt_sound").forGetter(PigSoundSet::hurtSound),
            BuiltInRegistries.SOUND_EVENT.holderByNameCodec().optionalFieldOf("step_sound").forGetter(PigSoundSet::stepSound)
        ).apply(instance, PigSoundSet::new));
    }
}