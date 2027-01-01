package com.blackgear.vanillabackport.core.mixin.common.mob_variants;

import com.blackgear.vanillabackport.common.api.extensions.access.entity.EntityDataHolder;
import com.blackgear.vanillabackport.common.api.extensions.access.entity.MobBehaviorAccess;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantSpawner;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.SoundVariantHolder;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cow.CowVariants;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Cow.class)
public abstract class CowMixin extends Animal implements SoundVariantHolder<CowSoundVariant>, VariantDataHolder<CowVariant>, EntityDataHolder, MobBehaviorAccess {
    protected CowMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }
    
    @Override
    public void setVariantData(CowVariant variant) {
        VariantUtils.setVariant(this, variant, CowVariants.REGISTRIES, ModSyncedEntityData.COW_VARIANTS);
    }

    @Override
    public Optional<CowVariant> getVariantData() {
        return Optional.ofNullable(VariantUtils.getVariant(this, CowVariants.REGISTRIES, ModSyncedEntityData.COW_VARIANTS));
    }
    
    @Override
    public void vb$setSoundVariant(CowSoundVariant variant) {
        VariantUtils.setVariant(this, variant, CowSoundVariants.REGISTRIES, ModSyncedEntityData.COW_SOUND_VARIANTS);
    }
    
    @Override
    public CowSoundVariant vb$getSoundVariant() {
        return VariantUtils.getVariant(this, CowSoundVariants.REGISTRIES, ModSyncedEntityData.COW_SOUND_VARIANTS);
    }
    
    @Override
    public void vb$addAdditionalSaveData(CompoundTag tag) {
        VariantUtils.addVariantSaveData(this, tag, CowVariants.REGISTRIES);
        VariantUtils.addSoundVariantSaveData(this, tag, CowSoundVariants.REGISTRIES);
    }

    @Override
    public void vb$readAdditionalSaveData(CompoundTag tag) {
        VariantUtils.readVariantSaveData(this, tag, CowVariants.REGISTRIES);
        VariantUtils.readSoundVariantSaveData(this, tag, CowSoundVariants.REGISTRIES);
    }

    @Override
    public SpawnGroupData vb$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData, CompoundTag dataTag) {
        this.vb$setSoundVariant(CowSoundVariants.pickRandomSoundVariant(level.getRandom()));
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), CowVariants.REGISTRIES, VariantSpawner.FARM_ANIMALS).ifPresent(this::setVariantData);
        return spawnData;
    }
    
    @Inject(
        method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/Cow;",
        at = @At("RETURN")
    )
    private void vb$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Cow> cir) {
        Cow child = cir.getReturnValue();
        if (child != null && otherParent instanceof Cow mate) {
            SoundVariantHolder.trySetOffspringVariant(child, this, CowSoundVariants.REGISTRIES);
            VariantDataHolder.trySetOffspringVariant(child, this, mate);
        }
    }
    
    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    public void vb$getAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCowSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundVariant().ambientSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    public void vb$getHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCowSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundVariant().hurtSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    public void vb$getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCowSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundVariant().deathSound().map(Holder::value).orElse(null));
    }
    
    @WrapOperation(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cow;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$playStepSound(Cow instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasCowSoundVariants.get()) {
            sound = this.vb$getSoundVariant().stepSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
}