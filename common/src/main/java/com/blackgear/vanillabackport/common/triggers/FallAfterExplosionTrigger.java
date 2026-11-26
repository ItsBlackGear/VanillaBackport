package com.blackgear.vanillabackport.common.triggers;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class FallAfterExplosionTrigger extends SimpleCriterionTrigger<FallAfterExplosionTrigger.TriggerInstance> {
    static final ResourceLocation ID = new ResourceLocation("fall_after_explosion");
    
    @Override
    public ResourceLocation getId() {
        return ID;
    }
    
    @Override
    protected TriggerInstance createInstance(JsonObject json, ContextAwarePredicate player, DeserializationContext context) {
        LocationPredicate startPosition = LocationPredicate.fromJson(json.get("start_position"));
        DistancePredicate distance = DistancePredicate.fromJson(json.get("distance"));
        ContextAwarePredicate cause = EntityPredicate.fromJson(json, "cause", context);
        return new TriggerInstance(player, startPosition, distance, cause);
    }
    
    public void trigger(ServerPlayer player, Vec3 pos, @Nullable Entity entity) {
        Vec3 position = player.position();
        LootContext context = entity != null ? EntityPredicate.createContext(player, entity) : null;
        this.trigger(player, instance -> instance.matches(player.serverLevel(), pos, position, context));
    }
    
    public static class TriggerInstance extends AbstractCriterionTriggerInstance {
        private final LocationPredicate startPosition;
        private final DistancePredicate distance;
        private final ContextAwarePredicate cause;
        
        public TriggerInstance(ContextAwarePredicate player, LocationPredicate startPosition, DistancePredicate distance, ContextAwarePredicate cause) {
            super(FallAfterExplosionTrigger.ID, player);
            this.startPosition = startPosition;
            this.distance = distance;
            this.cause = cause;
        }
        
        public static TriggerInstance fallAfterExplosion(DistancePredicate distance, EntityPredicate.Builder cause) {
            return new TriggerInstance(
                ContextAwarePredicate.ANY,
                LocationPredicate.ANY,
                distance,
                EntityPredicate.wrap(cause.build())
            );
        }
        
        public boolean matches(ServerLevel level, Vec3 startPosition, Vec3 endPosition, @Nullable LootContext context) {
            if (!this.startPosition.matches(level, startPosition.x, startPosition.y, startPosition.z)) {
                return false;
            } else {
                return this.distance.matches(startPosition.x, startPosition.y, startPosition.z, endPosition.x, endPosition.y, endPosition.z) && context != null && this.cause.matches(context);
            }
        }
        
        @Override
        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject json = super.serializeToJson(context);
            json.add("start_position", this.startPosition.serializeToJson());
            json.add("distance", this.distance.serializeToJson());
            json.add("cause", this.cause.toJson(context));
            return json;
        }
    }
}