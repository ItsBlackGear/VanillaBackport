package com.blackgear.vanillabackport.core.mixin.common.mob_variants;

import com.blackgear.vanillabackport.common.api.extensions.access.entity.EntityDataHolder;
import com.blackgear.vanillabackport.common.api.extensions.access.entity.MobBehaviorAccess;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantDataHolder;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.VariantUtils;
import com.blackgear.vanillabackport.common.api.modules.mob_variant.spawn.SpawnContext;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.SoundVariantHolder;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariants;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariant;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.cat.CatDataVariants;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.util.Utilities.*;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Cat.class)
public abstract class CatMixin extends TamableAnimal implements SoundVariantHolder<CatSoundVariant>, VariantDataHolder<CatDataVariant>, EntityDataHolder, MobBehaviorAccess {
    @Shadow @Final private static EntityDataAccessor<Integer> DATA_COLLAR_COLOR;
    @Shadow public abstract DyeColor getCollarColor();
    
    protected CatMixin(EntityType<? extends TamableAnimal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public void setVariantData(CatDataVariant variant) {
        VariantUtils.setVariant(this, variant, CatDataVariants.REGISTRIES, ModSyncedEntityData.CAT_VARIANTS);
    }

    @Override
    public Optional<CatDataVariant> getVariantData() {
        return Optional.ofNullable(VariantUtils.getVariant(this, CatDataVariants.REGISTRIES, ModSyncedEntityData.CAT_VARIANTS));
    }
    
    @Override
    public void vb$setSoundVariant(CatSoundVariant variant) {
        VariantUtils.setVariant(this, variant, CatSoundVariants.REGISTRIES, ModSyncedEntityData.CAT_SOUND_VARIANTS);
    }
    
    @Override
    public CatSoundVariant vb$getSoundVariant() {
        return VariantUtils.getVariant(this, CatSoundVariants.REGISTRIES, ModSyncedEntityData.CAT_SOUND_VARIANTS);
    }
    
    @Unique
    private CatSoundVariant.CatSoundSet vb$getSoundSet() {
        return this.isBaby() ? this.vb$getSoundVariant().babySounds() : this.vb$getSoundVariant().adultSounds();
    }
    
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    public void vb$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        VariantUtils.addVariantSaveData(this, tag, CatDataVariants.REGISTRIES);
        VariantUtils.addSoundVariantSaveData(this, tag, CatSoundVariants.REGISTRIES);
    }
    
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    public void vb$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        VariantUtils.readVariantSaveData(this, tag, CatDataVariants.REGISTRIES);
        VariantUtils.readSoundVariantSaveData(this, tag, CatSoundVariants.REGISTRIES);
    }

    @Override
    public SpawnGroupData vb$finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData, CompoundTag dataTag) {
        this.vb$setSoundVariant(CatSoundVariants.pickRandomSoundVariant(level.getRandom()));
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), CatDataVariants.REGISTRIES).ifPresent(this::setVariantData);
        return spawnData;
    }

    @Inject(
        method = "getBreedOffspring(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/AgeableMob;)Lnet/minecraft/world/entity/animal/Cat;",
        at = @At("RETURN")
    )
    private void vb$getBreedOffspring(ServerLevel level, AgeableMob otherParent, CallbackInfoReturnable<Cat> cir) {
        Cat child = cir.getReturnValue();
        if (child != null && otherParent instanceof Cat mate) {
            if (this.isTame()) {
                DyeColor fatherColor = this.getCollarColor();
                DyeColor motherColor = mate.getCollarColor();
                child.getEntityData().set(DATA_COLLAR_COLOR, ColorUtils.getMixedColor(level, fatherColor, motherColor).getId());
            }
            
            SoundVariantHolder.trySetOffspringVariant(child, this, CatSoundVariants.REGISTRIES);
            VariantDataHolder.trySetOffspringVariant(child, this, mate);
        }
    }
    
    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    public void vb$getAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) return;
        
        if (this.isTame()) {
            if (this.isInLove()) {
                cir.setReturnValue(this.vb$getSoundSet().purrSound().map(Holder::value).orElse(null));
            } else {
                cir.setReturnValue(
                    this.random.nextInt(4) == 0
                        ? this.vb$getSoundSet().purreowSound().map(Holder::value).orElse(null)
                        : this.vb$getSoundSet().ambientSound().map(Holder::value).orElse(null)
                );
            }
        } else {
            cir.setReturnValue(this.vb$getSoundSet().strayAmbientSound().map(Holder::value).orElse(null));
        }
    }
    
    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    public void vb$getHurtSound(DamageSource source, CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().hurtSound().map(Holder::value).orElse(null));
    }
    
    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    public void vb$getDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        if (!VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) return;
        cir.setReturnValue(this.vb$getSoundSet().deathSound().map(Holder::value).orElse(null));
    }
    
    @WrapOperation(method = "handleLieDown", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cat;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$handleCatPurr(Cat instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) {
            sound = this.vb$getSoundSet().purrSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
    
    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cat;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$handleCatBeg(Cat instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) {
            sound = this.vb$getSoundSet().bedForFoodSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
    
    @WrapOperation(method = "usePlayerItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cat;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$handleCatEat(Cat instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) {
            sound = this.vb$getSoundSet().eatSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
    
    @WrapOperation(method = "hiss", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cat;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"))
    private void vb$handleCatHiss(Cat instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (VanillaBackport.COMMON_CONFIG.hasCatSoundVariants.get()) {
            sound = this.vb$getSoundSet().hissSound().map(Holder::value).orElse(null);
        }
        
        if (sound == null) return;
        original.call(instance, sound, volume, pitch);
    }
}