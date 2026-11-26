package com.blackgear.vanillabackport.common.api.modules.projectile_items;

import net.minecraft.core.BlockSource;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public class ItemSpawner {
    private static final Map<Predicate<ItemLike>, ProjectileItem> PROJECTILES = new HashMap<>();
    
    public static void register(Predicate<ItemLike> item, ProjectileItem projectile) {
        PROJECTILES.put(item, projectile);
    }
    
    public static Optional<ProjectileItem> getItem(ItemLike item) {
        if (item instanceof ProjectileItem projectile) {
            return Optional.of(projectile);
        }
        
        for (var projectile : PROJECTILES.entrySet()) {
            if (projectile.getKey().test(item)) {
                return Optional.of(projectile.getValue());
            }
        }
        
        return Optional.empty();
    }
    
    public interface ProjectileItem {
        Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction);
        
        default DispenseConfig createDispenseConfig() {
            return DispenseConfig.DEFAULT;
        }
        
        default void shoot(Projectile projectile, double x, double y, double z, float velocity, float inaccuracy) {
            projectile.shoot(x, y, z, velocity, inaccuracy);
        }
    }
    
    public interface PositionFunction {
        Position getDispensePosition(BlockSource source, Direction direction);
    }
    
    static {
        register(item -> item instanceof ArrowItem, (level, pos, stack, direction) -> {
            Arrow arrow = new Arrow(level, pos.x(), pos.y(), pos.z());
            arrow.setEffectsFromItem(stack);
            arrow.pickup = AbstractArrow.Pickup.ALLOWED;
            return arrow;
        });
        register(item -> item instanceof EggItem, (level, pos, stack, direction) -> {
            ThrownEgg egg = new ThrownEgg(level, pos.x(), pos.y(), pos.z());
            egg.setItem(stack);
            return egg;
        });
        register(item -> item instanceof ExperienceBottleItem, new ProjectileItem() {
            @Override
            public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
                ThrownExperienceBottle bottle = new ThrownExperienceBottle(level, pos.x(), pos.y(), pos.z());
                bottle.setItem(stack);
                return bottle;
            }
            
            @Override
            public DispenseConfig createDispenseConfig() {
                return DispenseConfig.builder()
                    .uncertainty(DispenseConfig.DEFAULT.uncertainty() * 0.5F)
                    .power(DispenseConfig.DEFAULT.power() * 1.25F)
                    .build();
            }
        });
        register(item -> item instanceof FireChargeItem, new ProjectileItem() {
            @Override
            public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
                RandomSource random = level.getRandom();
                double x = random.triangle(direction.getStepX(), 0.11485000000000001);
                double y = random.triangle(direction.getStepY(), 0.11485000000000001);
                double z = random.triangle(direction.getStepZ(), 0.11485000000000001);
                Vec3 offset = new Vec3(x, y, z).normalize();
                SmallFireball fireball = new SmallFireball(level, pos.x(), pos.y(), pos.z(), offset.x(), offset.y(), offset.z());
                fireball.setItem(stack);
                return fireball;
            }
            
            @Override
            public DispenseConfig createDispenseConfig() {
                return DispenseConfig.builder()
                    .positionFunction((source, direction) -> DispenseConfig.getDispensePosition(source, 1.0, Vec3.ZERO))
                    .uncertainty(6.7F)
                    .power(1.0F)
                    .overrideDispenseEvent(1018)
                    .build();
            }
        });
        register(item -> item instanceof FireworkRocketItem, new ProjectileItem() {
            @Override
            public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
                return new FireworkRocketEntity(level, stack.copyWithCount(1), pos.x(), pos.y(), pos.z(), true);
            }
            
            @Override
            public DispenseConfig createDispenseConfig() {
                return DispenseConfig.builder()
                    .positionFunction((source, direction) -> source.getPos().getCenter().add(
                        direction.getStepX() * (0.5 - EntityType.FIREWORK_ROCKET.getWidth() / 2.0),
                        direction.getStepY() * (0.5 - EntityType.FIREWORK_ROCKET.getHeight() / 2.0) - EntityType.FIREWORK_ROCKET.getHeight() / 2.0,
                        direction.getStepZ() * (0.5 - EntityType.FIREWORK_ROCKET.getWidth() / 2.0)
                    ))
                    .uncertainty(1.0F)
                    .power(0.5F)
                    .overrideDispenseEvent(1004)
                    .build();
            }
        });
        register(item -> item instanceof ThrowablePotionItem, new ProjectileItem() {
            @Override
            public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
                ThrownPotion potion = new ThrownPotion(level, pos.x(), pos.y(), pos.z());
                potion.setItem(stack);
                return potion;
            }
            
            @Override
            public DispenseConfig createDispenseConfig() {
                return DispenseConfig.builder()
                    .uncertainty(DispenseConfig.DEFAULT.uncertainty() * 0.5F)
                    .power(DispenseConfig.DEFAULT.power() * 1.25F)
                    .build();
            }
        });
        register(item -> item instanceof SnowballItem, (level, pos, stack, direction) -> {
            Snowball snowball = new Snowball(level, pos.x(), pos.y(), pos.z());
            snowball.setItem(stack);
            return snowball;
        });
        register(item -> item instanceof SpectralArrowItem, (level, pos, stack, direction) -> {
            SpectralArrow arrow = new SpectralArrow(level, pos.x(), pos.y(), pos.z());
            arrow.pickup = AbstractArrow.Pickup.ALLOWED;
            return arrow;
        });
        register(item -> item instanceof TridentItem, (level, pos, stack, direction) -> {
            ThrownTrident trident = new ThrownTrident(EntityType.TRIDENT, level);
            trident.setPos(pos.x(), pos.y(), pos.z());
            trident.pickup = AbstractArrow.Pickup.ALLOWED;
            return trident;
        });
    }
}