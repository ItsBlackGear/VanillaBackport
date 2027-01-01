package com.blackgear.vanillabackport.core.mixin.common.mob_variants;

import com.blackgear.vanillabackport.common.api.extensions.access.entity.EntityDataHolder;
import com.blackgear.vanillabackport.common.api.extensions.access.entity.MobBehaviorAccess;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantSpawner;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.SoundVariantHolder;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.pig.PigVariants;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Pig.class)
public abstract class PigMixin extends Animal implements SoundVariantHolder<PigSoundVariant>, VariantDataHolder<PigVariant>, EntityDataHolder, MobBehaviorAccess {
    protected PigMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void setVariantData(PigVariant variant) {
        VariantUtils.setVariant(this, variant, PigVariants.REGISTRIES, ModSyncedEntityData.PIG_VARIANTS);
    }
    
    @Override
    public Optional<PigVariant> getVariantData() {
        return Optional.ofNullable(VariantUtils.getVariant(this, PigVariants.REGISTRIES, ModSyncedEntityData.PIG_VARIANTS));
    }
    
    @Override
    public void vb$setSoundVariant(PigSoundVariant variant) {
        VariantUtils.setVariant(this, variant, PigSoundVariants.REGISTRIES, ModSyncedEntityData.PIG_SOUND_VARIANTS);
    }
    
    @Override
    public PigSoundVariant vb$getSoundVariant() {
        return VariantUtils.getVariant(this, PigSoundVariants.REGISTRIES, ModSyncedEntityData.PIG_SOUND_VARIANTS);
    }
    
    @Unique
    private PigSoundVariant.PigSoundSet vb$getSoundSet() {
        return this.isBaby() ? this.vb$getSoundVariant().babySounds() : this.vb$getSoundVariant().adultSounds();
    }
    
    @Override
    public void vb$addAdditionalSaveData(CompoundTag tag) {
        VariantUtils.addVariantSaveData(this, tag, PigVariants.REGISTRIES);
        VariantUtils.addSoundVariantSaveData(this, tag, PigSoundVariants.REGISTRIES);
    }
    
    @Override
    public void vb$readAdditionalSaveData(CompoundTag tag) {
        VariantUtils.readVariantSaveData(this, tag, PigVariants.REGISTRIES);
        VariantUtils.readSoundVariantSaveData(this, tag, PigSoundVariants.REGISTRIES);
    }
    
    @Override
    public SpawnGroupData vb$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        this.vb$setSoundVariant(PigSoundVariants.pickRandomSoundVariant(level.getRandom()));
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), PigVariants.REGISTRIES, VariantSpawner.FARM_ANIMALS).ifPresent(this::setVariantData);
        return spawnData;
    }
    
    @Inject(
        method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/Pig;",
        at = @At("RETURN")
    )
    private void vb$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Pig> cir) {
        Pig child = cir.getReturnValue();
        if (child != null && otherParent instanceof Pig mate) {
            SoundVariantHolder.trySetOffspringVariant(child, this, PigSoundVariants.REGISTRIES);
            VariantDataHolder.trySetOffspringVariant(child, this, mate);
        }
    }
    
    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    public void vb$getAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasPigSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().ambientSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    public void vb$getHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasPigSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().hurtSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    public void vb$getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasPigSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().deathSound().map(Holder::value).orElse(null));
    }
    
    @WrapOperation(method = "playStepSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Pig;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$playStepSound(Pig instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasPigSoundVariants.get()) {
            sound = this.vb$getSoundSet().stepSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
}