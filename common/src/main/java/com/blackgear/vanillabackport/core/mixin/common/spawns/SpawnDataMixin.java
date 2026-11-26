package com.blackgear.vanillabackport.core.mixin.common.spawns;

import com.blackgear.vanillabackport.common.api.extensions.entity.EquipmentSpawnData;
import com.blackgear.vanillabackport.common.level.entities.EquipmentTable;
import net.minecraft.world.level.SpawnData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Optional;

@Mixin(SpawnData.class)
public class SpawnDataMixin implements EquipmentSpawnData {
    @Unique private Optional<EquipmentTable> vb$equipment = Optional.empty();
    
    @Override
    public void vb$setEquipment(Optional<EquipmentTable> equipment) {
        this.vb$equipment = equipment;
    }
    
    @Override
    public Optional<EquipmentTable> vb$getEquipment() {
        return this.vb$equipment;
    }
}
