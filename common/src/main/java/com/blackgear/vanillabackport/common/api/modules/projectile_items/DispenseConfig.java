package com.blackgear.vanillabackport.common.api.modules.projectile_items;

import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;

import java.util.OptionalInt;

public record DispenseConfig(ItemSpawner.PositionFunction positionFunction, float uncertainty, float power, OptionalInt overrideDispenseEvent) {
    public static final DispenseConfig DEFAULT = builder().build();
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static Position getDispensePosition(BlockSource source) {
        return getDispensePosition(source, 0.7, Vec3.ZERO);
    }
    
    public static Position getDispensePosition(BlockSource source, double multiplier, Vec3 offset) {
        Direction direction = source.getBlockState().getValue(DispenserBlock.FACING);
        return source.getPos().getCenter().add(multiplier * direction.getStepX() + offset.x(), multiplier * direction.getStepY() + offset.y(), multiplier * direction.getStepZ() + offset.z());
    }
    
    public static class Builder {
        private ItemSpawner.PositionFunction positionFunction = (source, direction) -> DispenseConfig.getDispensePosition(source, 0.7, new Vec3(0.0, 0.1, 0.0));
        private float uncertainty = 6.0F;
        private float power = 1.1F;
        private OptionalInt overrideDispenseEvent = OptionalInt.empty();
        
        public Builder positionFunction(ItemSpawner.PositionFunction positionFunction) {
            this.positionFunction = positionFunction;
            return this;
        }
        
        public Builder uncertainty(float uncertainty) {
            this.uncertainty = uncertainty;
            return this;
        }
        
        public Builder power(float power) {
            this.power = power;
            return this;
        }
        
        public Builder overrideDispenseEvent(int overrideDispenseEvent) {
            this.overrideDispenseEvent = OptionalInt.of(overrideDispenseEvent);
            return this;
        }
        
        public DispenseConfig build() {
            return new DispenseConfig(this.positionFunction, this.uncertainty, this.power, this.overrideDispenseEvent);
        }
    }
}