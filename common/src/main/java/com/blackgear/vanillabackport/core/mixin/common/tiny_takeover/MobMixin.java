package com.blackgear.vanillabackport.core.mixin.common.tiny_takeover;

import com.blackgear.platform.common.data.entity.SyncedDataHolder;
import com.blackgear.vanillabackport.client.registries.ModParticles;
import com.blackgear.vanillabackport.common.api.extensions.entity.age.AgeLockable;
import com.blackgear.vanillabackport.common.api.extensions.entity.age.ModifiableBaby;
import com.blackgear.vanillabackport.common.registries.entities.ModSyncedEntityData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mob.class)
public abstract class MobMixin implements AgeLockable {
    @Unique private int vb$ageLockParticleTimer = 0;
    @Unique private int vb$age = 0;
    
    @Override
    public boolean vb$isAgeLocked() {
        return SyncedDataHolder.get((Entity)(Object)this).get(ModSyncedEntityData.AGE_LOCKED);
    }
    
    @Override
    public void vb$setAgeLocked(boolean ageLocked) {
        SyncedDataHolder.get((Entity)(Object)this).set(ModSyncedEntityData.AGE_LOCKED, ageLocked);
    }
    
    @Override
    public int vb$getAgeLockParticleTimer() {
        return this.vb$ageLockParticleTimer;
    }
    
    @Override
    public void vb$setAgeLockParticleTimer(int timer) {
        this.vb$ageLockParticleTimer = timer;
    }
    
    @Override
    public int vb$getCustomAge() {
        return this.vb$age;
    }
    
    @Override
    public void vb$setCustomAge(int age) {
        this.vb$age = age;
    }
    
    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void writeAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        tag.putBoolean("AgeLocked", this.vb$isAgeLocked());
        tag.putInt("Age", this.vb$age);
    }
    
    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        this.vb$setAgeLocked(tag.getBoolean("AgeLocked"));
        if (tag.contains("Age")) this.vb$age = tag.getInt("Age");
    }
    
    @Inject(method = "aiStep", at = @At("HEAD"))
    private void vb$aiStep(CallbackInfo ci) {
        Mob mob = (Mob) (Object) this;
        if (this.vb$ageLockParticleTimer > 0) {
            if (mob.level().isClientSide() && this.vb$ageLockParticleTimer % 2 == 0) {
                boolean locked = this.vb$isAgeLocked();
                float yOffset = locked ? 0.2F : 0.0F;
                double x = mob.getRandomX(1.0);
                double z = mob.getRandomZ(1.0);
                mob.level().addParticle(
                    locked ? ModParticles.PAUSE_MOB_GROWTH.get() : ModParticles.RESET_MOB_GROWTH.get(),
                    x, mob.getY() + mob.getBbHeight() + yOffset, z,
                    0.0, 0.0, 0.0
                );
            }
            this.vb$ageLockParticleTimer--;
        }
        
        if (!mob.level().isClientSide() && mob.isBaby() && mob instanceof ModifiableBaby modifiable) {
            if (!this.vb$isAgeLocked()) {
                this.vb$age++;
                if (this.vb$age >= 0) {
                    modifiable.vb$setBaby(false);
                }
            }
        }
    }
}