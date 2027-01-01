package com.blackgear.vanillabackport.common.api.extensions.entity.age;

public interface AgeLockable {
    default void vb$setAgeLockedData() {
        this.vb$setAgeLocked(!this.vb$isAgeLocked());
        this.vb$setCustomAge(this.vb$getBabyStartAge());
        this.vb$setAgeLockParticleTimer(40);
    }
    
    boolean vb$isAgeLocked();
    
    void vb$setAgeLocked(boolean ageLocked);
    
    int vb$getAgeLockParticleTimer();
    
    void vb$setAgeLockParticleTimer(int timer);
    
    int vb$getCustomAge();
    
    void vb$setCustomAge(int age);
    
    default int vb$getBabyStartAge() {
        return -24000;
    }
}