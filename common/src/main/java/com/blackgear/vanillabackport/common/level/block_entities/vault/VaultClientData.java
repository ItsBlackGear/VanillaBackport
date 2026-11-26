package com.blackgear.vanillabackport.common.level.block_entities.vault;

import net.minecraft.util.Mth;

public class VaultClientData {
    private float currentSpin;
    private float previousSpin;

    public float currentSpin() {
        return this.currentSpin;
    }
    
    public float previousSpin() {
        return this.previousSpin;
    }
    
    public void updateDisplayItemSpin() {
        this.previousSpin = this.currentSpin;
        this.currentSpin = Mth.wrapDegrees(this.currentSpin + 10.0F);
    }
}