package com.blackgear.vanillabackport.client.registries;

import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    // BATS & POTS
    public static final ModelLayerLocation BAT = registerBuiltIn("bat");

    // ARMORED PAWS
    public static final ModelLayerLocation WOLF_ARMOR = register("wolf_armor");
    public static final ModelLayerLocation ARMADILLO = register("armadillo");
    
    // TRICKY TRIALS
    public static final ModelLayerLocation WIND_CHARGE = register("wind_charge");
    
    public static final ModelLayerLocation BOGGED = register("bogged");
    public static final ModelLayerLocation BOGGED_OUTER_LAYER = register("bogged", "outer");
    public static final ModelLayerLocation BOGGED_INNER_ARMOR = register("bogged", "inner_armor");
    public static final ModelLayerLocation BOGGED_OUTER_ARMOR = register("bogged", "outer_armor");
    
    public static final ModelLayerLocation BREEZE = register("breeze");
    public static final ModelLayerLocation BREEZE_WIND = register("breeze_wind");
    
    // THE GARDEN AWAKENS
    public static final ModelLayerLocation CREAKING = register("creaking");
    public static final ModelLayerLocation CUSTOM_BOAT = register("custom_boat");
    public static final ModelLayerLocation CUSTOM_CHEST_BOAT = register("custom_chest_boat");

    // SPRING TO LIFE
    public static final ModelLayerLocation COLD_PIG = register("cold_pig");
    public static final ModelLayerLocation COLD_CHICKEN = register("cold_chicken");
    public static final ModelLayerLocation COLD_COW = register("cold_cow");
    public static final ModelLayerLocation WARM_COW = register("warm_cow");

    // CHASE THE SKIES
    public static final ModelLayerLocation HAPPY_GHAST = register("happy_ghast");
    public static final ModelLayerLocation HAPPY_GHAST_HARNESS = register("happy_ghast", "harness");
    public static final ModelLayerLocation HAPPY_GHAST_ROPES = register("happy_ghast", "ropes");
    
    // COPPER AGE
    public static final ModelLayerLocation COPPER_GOLEM = register("copper_golem");
    public static final ModelLayerLocation COPPER_GOLEM_RUNNING = register("copper_golem_running");
    public static final ModelLayerLocation COPPER_GOLEM_SITTING = register("copper_golem_sitting");
    public static final ModelLayerLocation COPPER_GOLEM_STAR = register("copper_golem_star");

    // MOUNTS OF MAYHEM
    public static final ModelLayerLocation PARCHED = register("parched");
    public static final ModelLayerLocation PARCHED_INNER_ARMOR = register("parched", "inner_armor");
    public static final ModelLayerLocation PARCHED_OUTER_ARMOR = register("parched", "outer_armor");
    
    public static final ModelLayerLocation CAMEL_HUSK = register("camel_husk");
    
    public static final ModelLayerLocation UNDEAD_HORSE_ARMOR = register("undead_horse_armor");
    
    public static final ModelLayerLocation NAUTILUS = register("nautilus");
    public static final ModelLayerLocation NAUTILUS_BABY = register("nautilus_baby");
    public static final ModelLayerLocation NAUTILUS_ARMOR = register("nautilus_armor");
    public static final ModelLayerLocation NAUTILUS_SADDLE = register("nautilus", "saddle");
    public static final ModelLayerLocation ZOMBIE_NAUTILUS = register("zombie_nautilus");
    public static final ModelLayerLocation ZOMBIE_NAUTILUS_CORAL = register("zombie_nautilus", "coral");
    
    // TINY TAKEOVER
    public static final ModelLayerLocation ARMADILLO_BABY = register("armadillo_baby");
    public static final ModelLayerLocation AXOLOTL_BABY = register("axolotl_baby");
    public static final ModelLayerLocation BEE_BABY = register("bee_baby");
    public static final ModelLayerLocation CAMEL_BABY = register("camel_baby");
    public static final ModelLayerLocation CAT_BABY = register("cat_baby");
    public static final ModelLayerLocation CAT_BABY_COLLAR = register("cat_baby", "collar");
    public static final ModelLayerLocation CHICKEN_BABY = register("chicken_baby");
    public static final ModelLayerLocation COW_BABY = register("cow_baby");
    public static final ModelLayerLocation COLD_COW_BABY = register("cold_cow_baby");
    public static final ModelLayerLocation DOLPHIN_BABY = register("dolphin_baby");
    public static final ModelLayerLocation DONKEY_BABY = register("donkey_baby");
    public static final ModelLayerLocation DROWNED_BABY = register("drowned_baby");
    public static final ModelLayerLocation DROWNED_BABY_OUTER_LAYER = register("drowned_baby", "outer_layer");
    public static final ModelLayerLocation GOAT_BABY = register("goat_baby");
    public static final ModelLayerLocation HOGLIN_BABY = register("hoglin_baby");
    public static final ModelLayerLocation HORSE_BABY = register("horse_baby");
    public static final ModelLayerLocation HUSK_BABY = register("husk_baby");
    public static final ModelLayerLocation FOX_BABY = register("fox_baby");
    public static final ModelLayerLocation FROSTBITE_BABY = register("frostbite_baby");
    public static final ModelLayerLocation LLAMA_BABY = register("llama_baby");
    public static final ModelLayerLocation LLAMA_BABY_DECOR = register("llama_baby", "decor");
    public static final ModelLayerLocation MULE_BABY = register("mule_baby");
    public static final ModelLayerLocation MUSHROOM_COW_BABY = register("mushroom_cow_baby");
    public static final ModelLayerLocation OCELOT_BABY = register("ocelot_baby");
    public static final ModelLayerLocation PANDA_BABY = register("panda_baby");
    public static final ModelLayerLocation POLAR_BEAR_BABY = register("polar_bear_baby");
    public static final ModelLayerLocation PIG_BABY = register("pig_baby");
    public static final ModelLayerLocation PIGLIN_BABY = register("piglin_baby");
    public static final ModelLayerLocation RABBIT_ADULT = register("rabbit_adult");
    public static final ModelLayerLocation RABBIT_BABY = register("rabbit_baby");
    public static final ModelLayerLocation STRIDER_BABY = register("strider_baby");
    public static final ModelLayerLocation WARM_COW_BABY = register("warm_cow_baby");
    public static final ModelLayerLocation GLOW_SQUID_BABY = register("glow_squid_baby");
    public static final ModelLayerLocation SKELETON_HORSE_BABY = register("skeleton_horse_baby");
    public static final ModelLayerLocation SHEEP_BABY = register("sheep_baby");
    public static final ModelLayerLocation SHEEP_BABY_WOOL = register("sheep_baby", "wool");
    public static final ModelLayerLocation SNIFFLET = register("snifflet");
    public static final ModelLayerLocation SQUID_BABY = register("squid_baby");
    public static final ModelLayerLocation TURTLE_BABY = register("turtle_baby");
    public static final ModelLayerLocation VILLAGER_BABY = register("villager_baby");
    public static final ModelLayerLocation WOLF_BABY = register("wolf_baby");
    public static final ModelLayerLocation ZOGLIN_BABY = register("zoglin_baby");
    public static final ModelLayerLocation ZOMBIE_BABY = register("zombie_baby");
    public static final ModelLayerLocation ZOMBIE_HORSE_BABY = register("zombie_horse_baby");
    public static final ModelLayerLocation ZOMBIE_VILLAGER_BABY = register("zombie_villager_baby");
    public static final ModelLayerLocation ZOMBIFIED_PIGLIN_BABY = register("zombified_piglin_baby");
    
    // CHAOS CUBED
    public static final ModelLayerLocation SULFUR_CUBE = register("sulfur_cube");
    public static final ModelLayerLocation SULFUR_CUBE_INNER = register("sulfur_cube", "inner");
    public static final ModelLayerLocation SULFUR_CUBE_SMALL = register("sulfur_cube_small");
    public static final ModelLayerLocation SULFUR_CUBE_SMALL_INNER = register("sulfur_cube_small", "inner");
    
    // WILDERNESS BOUND
    public static final ModelLayerLocation CUSHION = register("cushion");
    
    // MISCELLANEOUS
    public static final ModelLayerLocation FROSTBITE = register("frostbite");
    public static final ModelLayerLocation FROSTBITE_OUTER_LAYER = register("frostbite", "outer");
    public static final ModelLayerLocation FROSTBITE_INNER_ARMOR = register("frostbite", "inner_armor");
    public static final ModelLayerLocation FROSTBITE_OUTER_ARMOR = register("frostbite", "outer_armor");
    
    private static ModelLayerLocation register(String name) {
        return register(name, "main");
    }

    private static ModelLayerLocation register(String name, String layer) {
        return new ModelLayerLocation(new ResourceLocation(name), layer);
    }

    private static ModelLayerLocation registerBuiltIn(String name) {
        return registerBuiltIn(name, "main");
    }

    private static ModelLayerLocation registerBuiltIn(String name, String layer) {
        return new ModelLayerLocation(VanillaBackport.resource(name), layer);
    }
}