package com.blackgear.vanillabackport.common.level.items;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static com.blackgear.vanillabackport.core.util.WorldUtilities.*;

public class OminousBottleItem extends Item {
    public OminousBottleItem(Properties properties) {
        super(properties);
    }
    
    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof ServerPlayer player) {
            CriteriaTriggers.CONSUME_ITEM.trigger(player, stack);
            player.awardStat(Stats.ITEM_USED.get(this));
        }
        
        CompoundTag tag = stack.getOrCreateTag();
        if (!level.isClientSide()) {
            level.playSound(null, entity.blockPosition(), SoundEvents.BOTTLE_EMPTY, entity.getSoundSource(), 1.0F, 1.0F);
            int amplifier = tag.contains("ominous_bottle_amplifier") ? tag.getInt("ominous_bottle_amplifier") : 0;
            entity.addEffect(new MobEffectInstance(MobEffects.BAD_OMEN, 120000, amplifier, false, false, true));
        }
        
        ItemHelper.consume(stack, 1, entity);
        return super.finishUsingItem(stack, level, entity);
    }
    
    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }
    
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        return ItemUtils.startUsingInstantly(level, player, usedHand);
    }
    
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        super.appendHoverText(stack, level, tooltipComponents, isAdvanced);
        CompoundTag tag = stack.getOrCreateTag();
        int amplifier = tag.contains("ominous_bottle_amplifier") ? tag.getInt("ominous_bottle_amplifier") : 0;
        List<MobEffectInstance> effects = List.of(new MobEffectInstance(MobEffects.BAD_OMEN, 120000, amplifier, false, false, true));
        PotionUtils.addPotionTooltip(effects, tooltipComponents, 1.0F);
    }
}