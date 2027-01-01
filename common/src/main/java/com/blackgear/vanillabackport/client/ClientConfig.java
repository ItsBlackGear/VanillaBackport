package com.blackgear.vanillabackport.client;

import com.blackgear.platform.core.util.config.ConfigBuilder;

public class ClientConfig {
    // Bats and Pots
    public final ConfigBuilder.ConfigValue<Boolean> hasUpdatedBatModel;

    // Bundles of Bravery
    public final ConfigBuilder.ConfigValue<Boolean> endlessBundleUi;
    public final ConfigBuilder.ConfigValue<Boolean> hasModernBundleModels;
    public final ConfigBuilder.ConfigValue<Boolean> hasModernRedstoneTorchModels;
    public final ConfigBuilder.ConfigValue<Boolean> hasModernBannerPatternTextures;

    // Spring to Life
    public final ConfigBuilder.ConfigValue<Boolean> hasFallingLeaves;
    public final ConfigBuilder.ConfigValue<Double> fallingLeavesFrequency;
    public final ConfigBuilder.ConfigValue<Boolean> useLegacySpawnEggs;
    public final ConfigBuilder.ConfigValue<Boolean> useSheepWoolUndercoat;
    
    // Chase the Skies
    public final ConfigBuilder.ConfigValue<Boolean> enableLocatorBar;
    public final ConfigBuilder.ConfigValue<Boolean> extendedCloudReach;
    public final ConfigBuilder.ConfigValue<Boolean> locatorDisplayInfoBar;
    public final ConfigBuilder.ConfigValue<Boolean> locatorDisplayCompassInfo;
    public final ConfigBuilder.ConfigValue<Boolean> locatorDisplayPlayerHeads;
    public final ConfigBuilder.ConfigValue<Boolean> locatorDisplayCardinalPoints;
    
    // Copper Age
    public final ConfigBuilder.ConfigValue<Boolean> enableDyePalettes;
    public final ConfigBuilder.ConfigValue<Boolean> enableModernDyeTextures;
    public final ConfigBuilder.ConfigValue<Boolean> endFlashSkyVisuals;
    public final ConfigBuilder.ConfigValue<Boolean> endFlashTerrainVisuals;
    
    // Mounts of Mayhem
    public final ConfigBuilder.ConfigValue<Boolean> hasZombieHorseRetexture;
    
    // Tiny Takeover
    public final ConfigBuilder.ConfigValue<Boolean> babyArmadillos;
    public final ConfigBuilder.ConfigValue<Boolean> babyAxolotls;
    public final ConfigBuilder.ConfigValue<Boolean> babyBees;
    public final ConfigBuilder.ConfigValue<Boolean> babyCamels;
    public final ConfigBuilder.ConfigValue<Boolean> babyCats;
    public final ConfigBuilder.ConfigValue<Boolean> babyChickens;
    public final ConfigBuilder.ConfigValue<Boolean> babyCows;
    public final ConfigBuilder.ConfigValue<Boolean> babyDonkeys;
    public final ConfigBuilder.ConfigValue<Boolean> babyDolphins;
    public final ConfigBuilder.ConfigValue<Boolean> babyFoxes;
    public final ConfigBuilder.ConfigValue<Boolean> babyGoats;
    public final ConfigBuilder.ConfigValue<Boolean> babyHoglins;
    public final ConfigBuilder.ConfigValue<Boolean> babyHorses;
    public final ConfigBuilder.ConfigValue<Boolean> babyLlamas;
    public final ConfigBuilder.ConfigValue<Boolean> babyMooshrooms;
    public final ConfigBuilder.ConfigValue<Boolean> babyOcelots;
    public final ConfigBuilder.ConfigValue<Boolean> babyPandas;
    public final ConfigBuilder.ConfigValue<Boolean> babyPigs;
    public final ConfigBuilder.ConfigValue<Boolean> babyPiglins;
    public final ConfigBuilder.ConfigValue<Boolean> babyPolarBears;
    public final ConfigBuilder.ConfigValue<Boolean> babyRabbits;
    public final ConfigBuilder.ConfigValue<Boolean> babySniffer;
    public final ConfigBuilder.ConfigValue<Boolean> babyStrider;
    public final ConfigBuilder.ConfigValue<Boolean> babySheep;
    public final ConfigBuilder.ConfigValue<Boolean> babySquids;
    public final ConfigBuilder.ConfigValue<Boolean> babyTurtles;
    public final ConfigBuilder.ConfigValue<Boolean> babyVillagers;
    public final ConfigBuilder.ConfigValue<Boolean> babyWolves;
    public final ConfigBuilder.ConfigValue<Boolean> babyZombies;
    
    public final ConfigBuilder.ConfigValue<Boolean> hasUpdatedBabyModels;
    public final ConfigBuilder.ConfigValue<Boolean> hasUpdatedRabbitRendering;
    
    // Wilderness Bound
    public final ConfigBuilder.ConfigValue<Boolean> hasModernHayBaleTexture;
    public final ConfigBuilder.ConfigValue<Boolean> hasModernMapPlayerMarkerTextures;
    public final ConfigBuilder.ConfigValue<Boolean> hasModernMapTextures;

    // Miscellaneous
    public final ConfigBuilder.ConfigValue<Boolean> hasModernJukeboxTexture;

    public ClientConfig(ConfigBuilder builder) {
        builder.push("Bats and Pots");
            this.hasUpdatedBatModel = builder.comment("Use the updated bat model for bats")
                .define("updated_bat_model", true);
        builder.pop();

        builder.push("Bundles of Bravery");
            this.endlessBundleUi = builder.comment("allow access to all items in a Bundle instead of only the first 12")
                .define("endless_bundle_ui", false);
            this.hasModernBundleModels = builder.comment("enable modern bundle models")
                .define("has_modern_bundle_models", true);
            this.hasModernRedstoneTorchModels = builder.comment("enable modern redstone torch models (also effects repeaters and comparators)")
                .define("has_modern_redstone_torch_models", true);
            this.hasModernBannerPatternTextures = builder.comment("enable modern banner pattern textures")
            .define("has_modern_banner_pattern_textures", true);
        builder.pop();
        
        builder.push("Spring to Life");
            this.hasFallingLeaves = builder.comment("enable falling leaves particles")
                .define("falling_leaves", true);
            this.fallingLeavesFrequency = builder.comment("chance for falling leaf particles to appear")
                .defineInRange("falling_leaves_frequency", 0.01, 0.0, 1.0);
            this.useLegacySpawnEggs = builder.comment("use the legacy spawn egg textures")
                .define("use_legacy_spawn_eggs", false);
            this.useSheepWoolUndercoat = builder.comment("use the modern colored wool undercoat for sheep")
                .define("use_sheep_wool_undercoat", false);
        builder.pop();
        
        builder.push("Chase the Skies");
            this.enableLocatorBar = builder.comment("enable the Locator Bar; disabling it on your client does not make you invisible on the server")
                .define("enable_locator_bar", true);
            this.locatorDisplayInfoBar = builder.comment("keep the experience bar and jump bar visible")
                .define("locator_display_info_bar", false);
            this.locatorDisplayCompassInfo = builder.comment("display compass targets such as Lodestones and death locations")
                .define("locator_display_compass_info", false);
            this.locatorDisplayPlayerHeads = builder.comment("display player heads instead of colored player markers")
                .define("locator_display_player_heads", false);
            this.locatorDisplayCardinalPoints = builder.comment("display cardinal directions [N, S, E, W]")
                .define("locator_display_cardinal_points", false);
            this.extendedCloudReach = builder.comment("extend cloud rendering to match your render distance")
                .define("extended_cloud_reach", true);
        builder.pop();
        
        builder.push("Copper Age");
            this.enableDyePalettes = builder.comment("enable a brown palette to render for each dye")
                .define("enable_dye_palettes", true);
            this.enableModernDyeTextures = builder.comment("enable modern dye textures")
                .define("enable_modern_dye_textures", true);
            this.endFlashSkyVisuals = builder.comment("enable End Flash sky effects")
                .define("end_flash_sky_visuals", true);
            this.endFlashTerrainVisuals = builder.comment("enable End Flash terrain effects")
                .define("end_flash_terrain_visuals", true);
        builder.pop();
        
        builder.push("Mounts of Mayhem");
            this.hasZombieHorseRetexture = builder.comment("toggles the modern Zombie Horse texture")
                .define("has_zombie_horse_retexture", true);
        builder.pop();
        
        builder.push("Tiny Takeover");
        this.babyArmadillos = builder.comment("toggle baby armadillo rendering")
            .define("baby_armadillos", true);
        this.babyAxolotls = builder.comment("toggle baby axolotl rendering")
            .define("baby_axolotls", true);
        this.babyBees = builder.comment("toggle baby bee rendering")
            .define("baby_bees", true);
        this.babyCamels = builder.comment("toggle baby camel rendering")
            .define("baby_camels", true);
        this.babyCats = builder.comment("toggle baby cat rendering")
            .define("baby_cats", true);
        this.babyChickens = builder.comment("toggle baby chicken rendering")
            .define("baby_chickens", true);
        this.babyCows = builder.comment("toggle baby cow rendering")
            .define("baby_cows", true);
        this.babyDonkeys = builder.comment("toggle baby donkey rendering")
            .define("baby_donkeys", true);
        this.babyDolphins = builder.comment("toggle baby dolphin rendering")
            .define("baby_dolphins", true);
        this.babyFoxes = builder.comment("toggle baby fox rendering")
            .define("baby_foxes", true);
        this.babyGoats = builder.comment("toggle baby goat rendering")
            .define("baby_goats", true);
        this.babyHoglins = builder.comment("toggle baby hoglin rendering")
            .define("baby_hoglins", true);
        this.babyHorses = builder.comment("toggle baby horse rendering")
            .define("baby_horses", true);
        this.babyLlamas = builder.comment("toggle baby llama rendering")
            .define("baby_llamas", true);
        this.babyMooshrooms = builder.comment("toggle baby mooshroom rendering")
            .define("baby_mooshrooms", true);
        this.babyOcelots = builder.comment("toggle baby ocelot rendering")
            .define("baby_ocelots", true);
        this.babyPandas = builder.comment("toggle baby panda rendering")
            .define("baby_pandas", true);
        this.babyPigs = builder.comment("toggle baby pig rendering")
            .define("baby_pigs", true);
        this.babyPiglins = builder.comment("toggle baby piglin rendering")
            .define("baby_piglins", true);
        this.babyPolarBears = builder.comment("toggle baby polar bear rendering")
            .define("baby_polar_bears", true);
        this.babyRabbits = builder.comment("toggle baby rabbit rendering")
            .define("baby_rabbits", true);
        this.babySniffer = builder.comment("toggle baby sniffer rendering")
            .define("baby_sniffers", true);
        this.babyStrider = builder.comment("toggle baby strider rendering")
            .define("baby_strider", true);
        this.babySheep = builder.comment("toggle baby sheep rendering")
            .define("baby_sheep", true);
        this.babySquids = builder.comment("toggle baby squid rendering")
            .define("baby_squids", true);
        this.babyTurtles = builder.comment("toggle baby turtle rendering")
            .define("baby_turtles", true);
        this.babyVillagers = builder.comment("toggle baby villager rendering")
            .define("baby_villagers", true);
        this.babyWolves = builder.comment("toggle baby wolf rendering")
            .define("baby_wolves", true);
        this.babyZombies = builder.comment("toggle baby zombie rendering")
            .define("baby_zombies", true);
        
        this.hasUpdatedBabyModels = builder.comment("toggle tiny takeover baby models globally")
            .define("updated_baby_models", true);
        this.hasUpdatedRabbitRendering = builder.comment("toggles the modern rabbit rendering")
            .define("updated_rabbit_rendering", true);
        builder.pop();

        builder.push("Wilderness Bound");
            this.hasModernHayBaleTexture = builder.comment("enable modern hay bale texture that is aligned with the straw bed")
                .define("has_modern_hay_bale_texture", true);
            this.hasModernMapPlayerMarkerTextures = builder.comment("enable modern player markers on maps")
                .define("has_modern_map_player_marker_textures", true);
            this.hasModernMapTextures = builder.comment("enable modern map textures")
                .define("has_modern_map_textures", true);
        builder.pop();
        
        builder.push("Miscellaneous");
            this.hasModernJukeboxTexture = builder.comment("enable modern jukebox texture")
                .define("has_modern_jukebox_texture", true);
        builder.pop();
    }
}