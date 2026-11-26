package com.blackgear.vanillabackport.common.api.extensions.entity;

import com.blackgear.vanillabackport.common.level.entities.EquipmentTable;

import java.util.Optional;

public interface EquipmentSpawnData {
    void vb$setEquipment(Optional<EquipmentTable> equipment);
    
    Optional<EquipmentTable> vb$getEquipment();
}