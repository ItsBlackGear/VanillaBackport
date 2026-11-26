package com.blackgear.vanillabackport.common.level.loot.entity_predicate;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public record RaiderPredicate(boolean hasRaid, boolean isCaptain) implements EntitySubPredicate {
    public static final RaiderPredicate CAPTAIN_WITHOUT_RAID = new RaiderPredicate(false, true);
    
    @Override
    public JsonObject serializeCustomData() {
        JsonObject json = new JsonObject();
        json.addProperty("has_raid", this.hasRaid);
        json.addProperty("is_captain", this.isCaptain);
        return json;
    }
    
    public static RaiderPredicate fromJson(JsonObject json) {
        boolean hasRaid = GsonHelper.getAsBoolean(json, "has_raid");
        boolean isCaptain = GsonHelper.getAsBoolean(json, "is_captain");
        return new RaiderPredicate(hasRaid, isCaptain);
    }
    
    @Override
    public Type type() {
        return RaiderPredicate::fromJson;
    }
    
    @Override
    public boolean matches(Entity entity, ServerLevel level, @Nullable Vec3 position) {
        if (entity instanceof Raider raider) {
            boolean hasRaid = raider.getCurrentRaid() != null || level.getRaidAt(raider.blockPosition()) != null;
            ItemStack stack = raider.getItemBySlot(EquipmentSlot.HEAD);
            boolean hasOminousBanner = !stack.isEmpty() && ItemStack.matches(stack, Raid.getLeaderBannerInstance());
            return hasRaid && hasOminousBanner && raider.isPatrolLeader();
        } else {
            return false;
        }
    }
}
