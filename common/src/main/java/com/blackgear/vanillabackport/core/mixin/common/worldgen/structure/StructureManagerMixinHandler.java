package com.blackgear.vanillabackport.core.mixin.common.worldgen.structure;

import com.blackgear.vanillabackport.common.api.modules.structure.StructureLiquidHandler;
import net.minecraft.world.level.StructureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(StructureManager.class)
public abstract class StructureManagerMixinHandler implements StructureLiquidHandler {
    @Unique private boolean vb$ignoreLiquids;
    
    @Override public void vb$ignoreLiquids(boolean ignoreLiquids) {
        this.vb$ignoreLiquids = ignoreLiquids;
    }
    
    @Override public boolean vb$shouldIgnoreLiquids() {
        return this.vb$ignoreLiquids;
    }
}