package com.blackgear.vanillabackport.common.level.items;

import com.blackgear.vanillabackport.client.registries.ModSoundEvents;
import com.blackgear.vanillabackport.common.api.modules.projectile_items.DispenseConfig;
import com.blackgear.vanillabackport.common.api.modules.projectile_items.ItemSpawner;
import com.blackgear.vanillabackport.common.level.entities.projectile.wind_charge.WindCharge;
import com.blackgear.vanillabackport.core.util.WorldUtilities.ItemHelper;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class WindChargeItem extends Item implements ItemSpawner.ProjectileItem {
    public WindChargeItem(Properties properties) {
        super(properties);
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!level.isClientSide()) {
            WindCharge charge = new WindCharge(player, level, player.position().x, player.getEyePosition().y, player.position().z);
            charge.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
            level.addFreshEntity(charge);
        }
        
        level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSoundEvents.WIND_CHARGE_THROW.get(), SoundSource.BLOCKS, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        ItemStack stack = player.getItemInHand(usedHand);
        player.getCooldowns().addCooldown(this, 10);
        player.awardStat(Stats.ITEM_USED.get(this));
        ItemHelper.consume(stack, 1, player);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
    
    @Override
    public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
        RandomSource random = level.getRandom();
        double x = random.triangle(direction.getStepX(), 0.115);
        double y = random.triangle(direction.getStepY(), 0.115);
        double z = random.triangle(direction.getStepZ(), 0.115);
        Vec3 offset = new Vec3(x, y, z);
        WindCharge windCharge = new WindCharge(level, pos.x(), pos.y(), pos.z(), offset);
        windCharge.setDeltaMovement(offset);
        return windCharge;
    }
    
    @Override
    public DispenseConfig createDispenseConfig() {
        return DispenseConfig.builder()
            .positionFunction((blockSource, direction) -> DispenseConfig.getDispensePosition(blockSource, 1.0, Vec3.ZERO))
            .uncertainty(6.6666665F)
            .power(1.0F)
            .overrideDispenseEvent(1051)
            .build();
    }
}