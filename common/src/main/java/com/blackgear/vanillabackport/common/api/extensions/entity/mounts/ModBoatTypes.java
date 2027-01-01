package com.blackgear.vanillabackport.common.api.extensions.entity.mounts;

import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public enum ModBoatTypes {
    PALE_OAK(() -> ModBlocks.PALE_OAK_PLANKS.get(), "pale_oak"),
    POPLAR(() -> ModBlocks.POPLAR_PLANKS.get(), "poplar");
    
    private final String name;
    private final Supplier<Block> planks;
    
    ModBoatTypes(Supplier<Block> planks, String name) {
        this.name = name;
        this.planks = planks;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Supplier<Block> getPlanks() {
        return this.planks;
    }
    
    public Boat.Type get() {
        return Boat.Type.valueOf(this.name());
    }
}