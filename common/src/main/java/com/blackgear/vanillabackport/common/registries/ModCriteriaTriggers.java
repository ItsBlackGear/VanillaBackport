package com.blackgear.vanillabackport.common.registries;

import com.blackgear.vanillabackport.common.triggers.CrafterRecipeCraftedTrigger;
import com.blackgear.vanillabackport.common.triggers.FallAfterExplosionTrigger;
import com.blackgear.vanillabackport.common.triggers.PlayerShearedEquipmentTrigger;
import com.blackgear.vanillabackport.common.triggers.SpearMobsTrigger;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.CriterionTrigger;

public class ModCriteriaTriggers {
    public static final PlayerShearedEquipmentTrigger PLAYER_SHEARED_EQUIPMENT = register(new PlayerShearedEquipmentTrigger());
    public static final SpearMobsTrigger SPEAR_MOBS_TRIGGER = register(new SpearMobsTrigger());
    public static final CrafterRecipeCraftedTrigger CRAFTER_RECIPE_CRAFTED = register(new CrafterRecipeCraftedTrigger());
    public static final FallAfterExplosionTrigger FALL_AFTER_EXPLOSION = register(new FallAfterExplosionTrigger());

    public static void bootstrap() {}

    private static <T extends CriterionTrigger<?>> T register(T trigger) {
        return CriteriaTriggers.register(trigger);
    }
}