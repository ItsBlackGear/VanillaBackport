package com.blackgear.vanillabackport.client.registries;

import com.blackgear.platform.core.helper.SoundRegistry;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.cow.CowSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant;
import com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant;
import com.blackgear.vanillabackport.core.VanillaBackport;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

import java.util.function.Supplier;

import static com.blackgear.vanillabackport.common.api.modules.sound_variant.cat.CatSoundVariant.*;
import static com.blackgear.vanillabackport.common.api.modules.sound_variant.chicken.ChickenSoundVariant.*;
import static com.blackgear.vanillabackport.common.api.modules.sound_variant.pig.PigSoundVariant.*;
import static com.blackgear.vanillabackport.common.api.modules.sound_variant.wolf.WolfSoundVariant.*;

public class ModSoundEvents {
    public static final SoundRegistry REGISTRIES = SoundRegistry.create(VanillaBackport.NAMESPACE);

    
    // Bats and Pots
    
    public static final Supplier<SoundEvent> DECORATED_POT_INSERT = REGISTRIES.register("block.decorated_pot.insert");
    public static final Supplier<SoundEvent> DECORATED_POT_INSERT_FAIL = REGISTRIES.register("block.decorated_pot.insert_fail");
    
    
    // Armored Paws
    
    public static final Supplier<SoundEvent> ARMADILLO_EAT = REGISTRIES.register("entity.armadillo.eat");
    public static final Supplier<SoundEvent> ARMADILLO_HURT = REGISTRIES.register("entity.armadillo.hurt");
    public static final Supplier<SoundEvent> ARMADILLO_HURT_REDUCED = REGISTRIES.register("entity.armadillo.hurt_reduced");
    public static final Supplier<SoundEvent> ARMADILLO_AMBIENT = REGISTRIES.register("entity.armadillo.ambient");
    public static final Supplier<SoundEvent> ARMADILLO_STEP = REGISTRIES.register("entity.armadillo.step");
    public static final Supplier<SoundEvent> ARMADILLO_DEATH = REGISTRIES.register("entity.armadillo.death");
    public static final Supplier<SoundEvent> ARMADILLO_ROLL = REGISTRIES.register("entity.armadillo.roll");
    public static final Supplier<SoundEvent> ARMADILLO_LAND = REGISTRIES.register("entity.armadillo.land");
    public static final Supplier<SoundEvent> ARMADILLO_SCUTE_DROP = REGISTRIES.register("entity.armadillo.scute_drop");
    public static final Supplier<SoundEvent> ARMADILLO_UNROLL_FINISH = REGISTRIES.register("entity.armadillo.unroll_finish");
    public static final Supplier<SoundEvent> ARMADILLO_PEEK = REGISTRIES.register("entity.armadillo.peek");
    public static final Supplier<SoundEvent> ARMADILLO_UNROLL_START = REGISTRIES.register("entity.armadillo.unroll_start");
    public static final Supplier<SoundEvent> ARMADILLO_BRUSH = REGISTRIES.register("entity.armadillo.brush");
    
    public static final Supplier<SoundEvent> ARMOR_EQUIP_WOLF = REGISTRIES.register("item.armor.equip_wolf");
    public static final Supplier<SoundEvent> ARMOR_UNEQUIP_WOLF = REGISTRIES.register("item.armor.unequip_wolf");
    
    public static final Supplier<SoundEvent> WOLF_ARMOR_BREAK = REGISTRIES.register("item.wolf_armor.break");
    public static final Supplier<SoundEvent> WOLF_ARMOR_CRACK = REGISTRIES.register("item.wolf_armor.crack");
    public static final Supplier<SoundEvent> WOLF_ARMOR_DAMAGE = REGISTRIES.register("item.wolf_armor.damage");
    public static final Supplier<SoundEvent> WOLF_ARMOR_REPAIR = REGISTRIES.register("item.wolf_armor.repair");
    
    
    // Tricky Trials
    
    public static final Supplier<SoundEvent> CRAFTER_CRAFT = REGISTRIES.register("block.crafter.craft");
    public static final Supplier<SoundEvent> CRAFTER_FAIL = REGISTRIES.register("block.crafter.fail");
    
    public static final Supplier<SoundEvent> COPPER_BULB_BREAK = REGISTRIES.register("block.copper_bulb.break");
    public static final Supplier<SoundEvent> COPPER_BULB_STEP = REGISTRIES.register("block.copper_bulb.step");
    public static final Supplier<SoundEvent> COPPER_BULB_PLACE = REGISTRIES.register("block.copper_bulb.place");
    public static final Supplier<SoundEvent> COPPER_BULB_HIT = REGISTRIES.register("block.copper_bulb.hit");
    public static final Supplier<SoundEvent> COPPER_BULB_FALL = REGISTRIES.register("block.copper_bulb.fall");
    public static final Supplier<SoundEvent> COPPER_BULB_TURN_ON = REGISTRIES.register("block.copper_bulb.turn_on");
    public static final Supplier<SoundEvent> COPPER_BULB_TURN_OFF = REGISTRIES.register("block.copper_bulb.turn_off");
    
    public static final Supplier<SoundEvent> COPPER_DOOR_CLOSE = REGISTRIES.register("block.copper_door.close");
    public static final Supplier<SoundEvent> COPPER_DOOR_OPEN = REGISTRIES.register("block.copper_door.open");
    
    public static final Supplier<SoundEvent> COPPER_GRATE_BREAK = REGISTRIES.register("block.copper_grate.break");
    public static final Supplier<SoundEvent> COPPER_GRATE_STEP = REGISTRIES.register("block.copper_grate.step");
    public static final Supplier<SoundEvent> COPPER_GRATE_PLACE = REGISTRIES.register("block.copper_grate.place");
    public static final Supplier<SoundEvent> COPPER_GRATE_HIT = REGISTRIES.register("block.copper_grate.hit");
    public static final Supplier<SoundEvent> COPPER_GRATE_FALL = REGISTRIES.register("block.copper_grate.fall");
    
    public static final Supplier<SoundEvent> COPPER_TRAPDOOR_CLOSE = REGISTRIES.register("block.copper_trapdoor.close");
    public static final Supplier<SoundEvent> COPPER_TRAPDOOR_OPEN = REGISTRIES.register("block.copper_trapdoor.open");
    
    public static final Supplier<SoundEvent> TUFF_BRICKS_BREAK = REGISTRIES.register("block.tuff_bricks.break");
    public static final Supplier<SoundEvent> TUFF_BRICKS_FALL = REGISTRIES.register("block.tuff_bricks.fall");
    public static final Supplier<SoundEvent> TUFF_BRICKS_HIT = REGISTRIES.register("block.tuff_bricks.hit");
    public static final Supplier<SoundEvent> TUFF_BRICKS_PLACE = REGISTRIES.register("block.tuff_bricks.place");
    public static final Supplier<SoundEvent> TUFF_BRICKS_STEP = REGISTRIES.register("block.tuff_bricks.step");
    
    public static final Supplier<SoundEvent> POLISHED_TUFF_BREAK = REGISTRIES.register("block.polished_tuff.break");
    public static final Supplier<SoundEvent> POLISHED_TUFF_FALL = REGISTRIES.register("block.polished_tuff.fall");
    public static final Supplier<SoundEvent> POLISHED_TUFF_HIT = REGISTRIES.register("block.polished_tuff.hit");
    public static final Supplier<SoundEvent> POLISHED_TUFF_PLACE = REGISTRIES.register("block.polished_tuff.place");
    public static final Supplier<SoundEvent> POLISHED_TUFF_STEP = REGISTRIES.register("block.polished_tuff.step");
    
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_BREAK = REGISTRIES.register("block.trial_spawner.break");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_STEP = REGISTRIES.register("block.trial_spawner.step");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_PLACE = REGISTRIES.register("block.trial_spawner.place");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_HIT = REGISTRIES.register("block.trial_spawner.hit");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_FALL = REGISTRIES.register("block.trial_spawner.fall");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_SPAWN_MOB = REGISTRIES.register("block.trial_spawner.spawn_mob");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_ABOUT_TO_SPAWN_ITEM = REGISTRIES.register("block.trial_spawner.about_to_spawn_item");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_SPAWN_ITEM = REGISTRIES.register("block.trial_spawner.spawn_item");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_SPAWN_ITEM_BEGIN = REGISTRIES.register("block.trial_spawner.spawn_item_begin");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_DETECT_PLAYER = REGISTRIES.register("block.trial_spawner.detect_player");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_OMINOUS_ACTIVATE = REGISTRIES.register("block.trial_spawner.ominous_activate");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_AMBIENT = REGISTRIES.register("block.trial_spawner.ambient");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_AMBIENT_OMINOUS = REGISTRIES.register("block.trial_spawner.ambient_ominous");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_OPEN_SHUTTER = REGISTRIES.register("block.trial_spawner.open_shutter");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_CLOSE_SHUTTER = REGISTRIES.register("block.trial_spawner.close_shutter");
    public static final Supplier<SoundEvent> TRIAL_SPAWNER_EJECT_ITEM = REGISTRIES.register("block.trial_spawner.eject_item");
    
    public static final Supplier<SoundEvent> VAULT_ACTIVATE = REGISTRIES.register("block.vault.activate");
    public static final Supplier<SoundEvent> VAULT_AMBIENT = REGISTRIES.register("block.vault.ambient");
    public static final Supplier<SoundEvent> VAULT_BREAK = REGISTRIES.register("block.vault.break");
    public static final Supplier<SoundEvent> VAULT_CLOSE_SHUTTER = REGISTRIES.register("block.vault.close_shutter");
    public static final Supplier<SoundEvent> VAULT_DEACTIVATE = REGISTRIES.register("block.vault.deactivate");
    public static final Supplier<SoundEvent> VAULT_EJECT_ITEM = REGISTRIES.register("block.vault.eject_item");
    public static final Supplier<SoundEvent> VAULT_REJECT_REWARDED_PLAYER = REGISTRIES.register("block.vault.reject_rewarded_player");
    public static final Supplier<SoundEvent> VAULT_FALL = REGISTRIES.register("block.vault.fall");
    public static final Supplier<SoundEvent> VAULT_HIT = REGISTRIES.register("block.vault.hit");
    public static final Supplier<SoundEvent> VAULT_INSERT_ITEM = REGISTRIES.register("block.vault.insert_item");
    public static final Supplier<SoundEvent> VAULT_INSERT_ITEM_FAIL = REGISTRIES.register("block.vault.insert_item_fail");
    public static final Supplier<SoundEvent> VAULT_OPEN_SHUTTER = REGISTRIES.register("block.vault.open_shutter");
    public static final Supplier<SoundEvent> VAULT_PLACE = REGISTRIES.register("block.vault.place");
    public static final Supplier<SoundEvent> VAULT_STEP = REGISTRIES.register("block.vault.step");
    
    public static final Supplier<SoundEvent> HEAVY_CORE_BREAK = REGISTRIES.register("block.heavy_core.break");
    public static final Supplier<SoundEvent> HEAVY_CORE_FALL = REGISTRIES.register("block.heavy_core.fall");
    public static final Supplier<SoundEvent> HEAVY_CORE_HIT = REGISTRIES.register("block.heavy_core.hit");
    public static final Supplier<SoundEvent> HEAVY_CORE_PLACE = REGISTRIES.register("block.heavy_core.place");
    public static final Supplier<SoundEvent> HEAVY_CORE_STEP = REGISTRIES.register("block.heavy_core.step");
    
    public static final Supplier<SoundEvent> BREEZE_CHARGE = REGISTRIES.register("entity.breeze.charge");
    public static final Supplier<SoundEvent> BREEZE_DEFLECT = REGISTRIES.register("entity.breeze.deflect");
    public static final Supplier<SoundEvent> BREEZE_INHALE = REGISTRIES.register("entity.breeze.inhale");
    public static final Supplier<SoundEvent> BREEZE_IDLE_GROUND = REGISTRIES.register("entity.breeze.idle_ground");
    public static final Supplier<SoundEvent> BREEZE_IDLE_AIR = REGISTRIES.register("entity.breeze.idle_air");
    public static final Supplier<SoundEvent> BREEZE_SHOOT = REGISTRIES.register("entity.breeze.shoot");
    public static final Supplier<SoundEvent> BREEZE_JUMP = REGISTRIES.register("entity.breeze.jump");
    public static final Supplier<SoundEvent> BREEZE_LAND = REGISTRIES.register("entity.breeze.land");
    public static final Supplier<SoundEvent> BREEZE_SLIDE = REGISTRIES.register("entity.breeze.slide");
    public static final Supplier<SoundEvent> BREEZE_DEATH = REGISTRIES.register("entity.breeze.death");
    public static final Supplier<SoundEvent> BREEZE_HURT = REGISTRIES.register("entity.breeze.hurt");
    public static final Supplier<SoundEvent> BREEZE_WHIRL = REGISTRIES.register("entity.breeze.whirl");
    public static final Holder<SoundEvent> BREEZE_WIND_CHARGE_BURST = REGISTRIES.holder("entity.breeze.wind_burst");
    
    public static final Supplier<SoundEvent> BOGGED_AMBIENT = REGISTRIES.register("entity.bogged.ambient");
    public static final Supplier<SoundEvent> BOGGED_DEATH = REGISTRIES.register("entity.bogged.death");
    public static final Supplier<SoundEvent> BOGGED_HURT = REGISTRIES.register("entity.bogged.hurt");
    public static final Supplier<SoundEvent> BOGGED_SHEAR = REGISTRIES.register("entity.bogged.shear");
    public static final Supplier<SoundEvent> BOGGED_STEP = REGISTRIES.register("entity.bogged.step");
    
    public static final Supplier<SoundEvent> PARROT_IMITATE_BREEZE = REGISTRIES.register("entity.parrot.imitate.breeze");
    public static final Supplier<SoundEvent> PARROT_IMITATE_BOGGED = REGISTRIES.register("entity.parrot.imitate.bogged");
    
    public static final Holder<SoundEvent> WIND_CHARGE_BURST = REGISTRIES.holder("entity.wind_charge.wind_burst");
    public static final Supplier<SoundEvent> WIND_CHARGE_THROW = REGISTRIES.register("entity.wind_charge.throw");
    
    public static final Supplier<SoundEvent> MACE_SMASH_AIR = REGISTRIES.register("item.mace.smash_air");
    public static final Supplier<SoundEvent> MACE_SMASH_GROUND = REGISTRIES.register("item.mace.smash_ground");
    public static final Supplier<SoundEvent> MACE_SMASH_GROUND_HEAVY = REGISTRIES.register("item.mace.smash_ground_heavy");
    
    public static final Supplier<SoundEvent> APPLY_EFFECT_TRIAL_OMEN = REGISTRIES.register("event.mob_effect.trial_omen");
    
    public static final Supplier<SoundEvent> MUSIC_DISC_CREATOR = REGISTRIES.register("music_disc.creator");
    public static final Supplier<SoundEvent> MUSIC_DISC_CREATOR_MUSIC_BOX = REGISTRIES.register("music_disc.creator_music_box");
    public static final Supplier<SoundEvent> MUSIC_DISC_PRECIPICE = REGISTRIES.register("music_disc.precipice");
    
    
    // Bundles of Bravery
    
    public static final Supplier<SoundEvent> BUNDLE_INSERT_FAIL = REGISTRIES.register("item.bundle.insert_fail");
    
    
    // The Garden Awakens
    
    public static final Supplier<SoundEvent> CREAKING_HEART_BREAK = REGISTRIES.register("block.creaking_heart.break");
    public static final Supplier<SoundEvent> CREAKING_HEART_FALL = REGISTRIES.register("block.creaking_heart.fall");
    public static final Supplier<SoundEvent> CREAKING_HEART_HIT = REGISTRIES.register("block.creaking_heart.hit");
    public static final Supplier<SoundEvent> CREAKING_HEART_HURT = REGISTRIES.register("block.creaking_heart.hurt");
    public static final Supplier<SoundEvent> CREAKING_HEART_PLACE = REGISTRIES.register("block.creaking_heart.place");
    public static final Supplier<SoundEvent> CREAKING_HEART_STEP = REGISTRIES.register("block.creaking_heart.step");
    public static final Supplier<SoundEvent> CREAKING_HEART_IDLE = REGISTRIES.register("block.creaking_heart.idle");
    public static final Supplier<SoundEvent> CREAKING_HEART_SPAWN = REGISTRIES.register("block.creaking_heart.spawn");
    
    public static final Supplier<SoundEvent> EYEBLOSSOM_OPEN_LONG = REGISTRIES.register("block.eyeblossom.open_long");
    public static final Supplier<SoundEvent> EYEBLOSSOM_OPEN = REGISTRIES.register("block.eyeblossom.open");
    public static final Supplier<SoundEvent> EYEBLOSSOM_CLOSE_LONG = REGISTRIES.register("block.eyeblossom.close_long");
    public static final Supplier<SoundEvent> EYEBLOSSOM_CLOSE = REGISTRIES.register("block.eyeblossom.close");
    public static final Supplier<SoundEvent> EYEBLOSSOM_IDLE = REGISTRIES.register("block.eyeblossom.idle");
    
    public static final Supplier<SoundEvent> PALE_HANGING_MOSS_IDLE = REGISTRIES.register("block.pale_hanging_moss.idle");

    public static final Supplier<SoundEvent> RESIN_BREAK = REGISTRIES.register("block.resin.break");
    public static final Supplier<SoundEvent> RESIN_FALL = REGISTRIES.register("block.resin.fall");
    public static final Supplier<SoundEvent> RESIN_PLACE = REGISTRIES.register("block.resin.place");
    public static final Supplier<SoundEvent> RESIN_STEP = REGISTRIES.register("block.resin.step");

    public static final Supplier<SoundEvent> RESIN_BRICKS_BREAK = REGISTRIES.register("block.resin_bricks.break");
    public static final Supplier<SoundEvent> RESIN_BRICKS_FALL = REGISTRIES.register("block.resin_bricks.fall");
    public static final Supplier<SoundEvent> RESIN_BRICKS_HIT = REGISTRIES.register("block.resin_bricks.hit");
    public static final Supplier<SoundEvent> RESIN_BRICKS_PLACE = REGISTRIES.register("block.resin_bricks.place");
    public static final Supplier<SoundEvent> RESIN_BRICKS_STEP = REGISTRIES.register("block.resin_bricks.step");
    
    public static final Supplier<SoundEvent> CREAKING_AMBIENT = REGISTRIES.register("entity.creaking.ambient");
    public static final Supplier<SoundEvent> CREAKING_ACTIVATE = REGISTRIES.register("entity.creaking.activate");
    public static final Supplier<SoundEvent> CREAKING_DEACTIVATE = REGISTRIES.register("entity.creaking.deactivate");
    public static final Supplier<SoundEvent> CREAKING_ATTACK = REGISTRIES.register("entity.creaking.attack");
    public static final Supplier<SoundEvent> CREAKING_DEATH = REGISTRIES.register("entity.creaking.death");
    public static final Supplier<SoundEvent> CREAKING_STEP = REGISTRIES.register("entity.creaking.step");
    public static final Supplier<SoundEvent> CREAKING_FREEZE = REGISTRIES.register("entity.creaking.freeze");
    public static final Supplier<SoundEvent> CREAKING_UNFREEZE = REGISTRIES.register("entity.creaking.unfreeze");
    public static final Supplier<SoundEvent> CREAKING_SPAWN = REGISTRIES.register("entity.creaking.spawn");
    public static final Supplier<SoundEvent> CREAKING_SWAY = REGISTRIES.register("entity.creaking.sway");
    public static final Supplier<SoundEvent> CREAKING_TWITCH = REGISTRIES.register("entity.creaking.twitch");
    
    public static final Supplier<SoundEvent> PARROT_IMITATE_CREAKING = REGISTRIES.register("entity.parrot.imitate.creaking");
    
    
    // Spring to Life
    
    public static final Supplier<SoundEvent> CACTUS_FLOWER_BREAK = REGISTRIES.register("block.cactus_flower.break");
    public static final Supplier<SoundEvent> CACTUS_FLOWER_PLACE = REGISTRIES.register("block.cactus_flower.place");
    
    public static final Supplier<SoundEvent> DEAD_BUSH_IDLE = REGISTRIES.register("block.deadbush.idle");
    public static final Supplier<SoundEvent> DRY_GRASS = REGISTRIES.register("block.dry_grass.ambient");
    
    public static final Supplier<SoundEvent> FIREFLY_BUSH_IDLE = REGISTRIES.register("block.firefly_bush.idle");
    
    public static final Supplier<SoundEvent> LEAF_LITTER_BREAK = REGISTRIES.register("block.leaf_litter.break");
    public static final Supplier<SoundEvent> LEAF_LITTER_STEP = REGISTRIES.register("block.leaf_litter.step");
    public static final Supplier<SoundEvent> LEAF_LITTER_PLACE = REGISTRIES.register("block.leaf_litter.place");
    public static final Supplier<SoundEvent> LEAF_LITTER_HIT = REGISTRIES.register("block.leaf_litter.hit");
    public static final Supplier<SoundEvent> LEAF_LITTER_FALL = REGISTRIES.register("block.leaf_litter.fall");
    
    public static final Supplier<SoundEvent> SAND_IDLE = REGISTRIES.register("block.sand.idle");
    
    public static final Supplier<SoundEvent> WOLF_PUGLIN_AMBIENT = REGISTRIES.register("entity.wolf_puglin.ambient");
    public static final Supplier<SoundEvent> WOLF_PUGLIN_DEATH = REGISTRIES.register("entity.wolf_puglin.death");
    public static final Supplier<SoundEvent> WOLF_PUGLIN_GROWL = REGISTRIES.register("entity.wolf_puglin.growl");
    public static final Supplier<SoundEvent> WOLF_PUGLIN_HURT = REGISTRIES.register("entity.wolf_puglin.hurt");
    public static final Supplier<SoundEvent> WOLF_PUGLIN_PANT = REGISTRIES.register("entity.wolf_puglin.pant");
    public static final Supplier<SoundEvent> WOLF_PUGLIN_WHINE = REGISTRIES.register("entity.wolf_puglin.whine");
    
    public static final Supplier<SoundEvent> WOLF_SAD_AMBIENT = REGISTRIES.register("entity.wolf_sad.ambient");
    public static final Supplier<SoundEvent> WOLF_SAD_DEATH = REGISTRIES.register("entity.wolf_sad.death");
    public static final Supplier<SoundEvent> WOLF_SAD_GROWL = REGISTRIES.register("entity.wolf_sad.growl");
    public static final Supplier<SoundEvent> WOLF_SAD_HURT = REGISTRIES.register("entity.wolf_sad.hurt");
    public static final Supplier<SoundEvent> WOLF_SAD_PANT = REGISTRIES.register("entity.wolf_sad.pant");
    public static final Supplier<SoundEvent> WOLF_SAD_WHINE = REGISTRIES.register("entity.wolf_sad.whine");
    
    public static final Supplier<SoundEvent> WOLF_ANGRY_AMBIENT = REGISTRIES.register("entity.wolf_angry.ambient");
    public static final Supplier<SoundEvent> WOLF_ANGRY_DEATH = REGISTRIES.register("entity.wolf_angry.death");
    public static final Supplier<SoundEvent> WOLF_ANGRY_GROWL = REGISTRIES.register("entity.wolf_angry.growl");
    public static final Supplier<SoundEvent> WOLF_ANGRY_HURT = REGISTRIES.register("entity.wolf_angry.hurt");
    public static final Supplier<SoundEvent> WOLF_ANGRY_PANT = REGISTRIES.register("entity.wolf_angry.pant");
    public static final Supplier<SoundEvent> WOLF_ANGRY_WHINE = REGISTRIES.register("entity.wolf_angry.whine");
    
    public static final Supplier<SoundEvent> WOLF_GRUMPY_AMBIENT = REGISTRIES.register("entity.wolf_grumpy.ambient");
    public static final Supplier<SoundEvent> WOLF_GRUMPY_DEATH = REGISTRIES.register("entity.wolf_grumpy.death");
    public static final Supplier<SoundEvent> WOLF_GRUMPY_GROWL = REGISTRIES.register("entity.wolf_grumpy.growl");
    public static final Supplier<SoundEvent> WOLF_GRUMPY_HURT = REGISTRIES.register("entity.wolf_grumpy.hurt");
    public static final Supplier<SoundEvent> WOLF_GRUMPY_PANT = REGISTRIES.register("entity.wolf_grumpy.pant");
    public static final Supplier<SoundEvent> WOLF_GRUMPY_WHINE = REGISTRIES.register("entity.wolf_grumpy.whine");
    
    public static final Supplier<SoundEvent> WOLF_BIG_AMBIENT = REGISTRIES.register("entity.wolf_big.ambient");
    public static final Supplier<SoundEvent> WOLF_BIG_DEATH = REGISTRIES.register("entity.wolf_big.death");
    public static final Supplier<SoundEvent> WOLF_BIG_GROWL = REGISTRIES.register("entity.wolf_big.growl");
    public static final Supplier<SoundEvent> WOLF_BIG_HURT = REGISTRIES.register("entity.wolf_big.hurt");
    public static final Supplier<SoundEvent> WOLF_BIG_PANT = REGISTRIES.register("entity.wolf_big.pant");
    public static final Supplier<SoundEvent> WOLF_BIG_WHINE = REGISTRIES.register("entity.wolf_big.whine");
    
    public static final Supplier<SoundEvent> WOLF_CUTE_AMBIENT = REGISTRIES.register("entity.wolf_cute.ambient");
    public static final Supplier<SoundEvent> WOLF_CUTE_DEATH = REGISTRIES.register("entity.wolf_cute.death");
    public static final Supplier<SoundEvent> WOLF_CUTE_GROWL = REGISTRIES.register("entity.wolf_cute.growl");
    public static final Supplier<SoundEvent> WOLF_CUTE_HURT = REGISTRIES.register("entity.wolf_cute.hurt");
    public static final Supplier<SoundEvent> WOLF_CUTE_PANT = REGISTRIES.register("entity.wolf_cute.pant");
    public static final Supplier<SoundEvent> WOLF_CUTE_WHINE = REGISTRIES.register("entity.wolf_cute.whine");
    
    public static final Supplier<WolfSoundSet> WOLF_CLASSIC_SOUND_SET = () -> new WolfSoundSet(SoundEvents.WOLF_AMBIENT, SoundEvents.WOLF_DEATH, SoundEvents.WOLF_GROWL, SoundEvents.WOLF_HURT, SoundEvents.WOLF_PANT, SoundEvents.WOLF_WHINE, SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_PUGLIN_SOUND_SET = () -> new WolfSoundSet(WOLF_PUGLIN_AMBIENT.get(), WOLF_PUGLIN_DEATH.get(), WOLF_PUGLIN_GROWL.get(), WOLF_PUGLIN_HURT.get(), WOLF_PUGLIN_PANT.get(), WOLF_PUGLIN_WHINE.get(), SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_SAD_SOUND_SET = () -> new WolfSoundSet(WOLF_SAD_AMBIENT.get(), WOLF_SAD_DEATH.get(), WOLF_SAD_GROWL.get(), WOLF_SAD_HURT.get(), WOLF_SAD_PANT.get(), WOLF_SAD_WHINE.get(), SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_ANGRY_SOUND_SET = () -> new WolfSoundSet(WOLF_ANGRY_AMBIENT.get(), WOLF_ANGRY_DEATH.get(), WOLF_ANGRY_GROWL.get(), WOLF_ANGRY_HURT.get(), WOLF_ANGRY_PANT.get(), WOLF_ANGRY_WHINE.get(), SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_GRUMPY_SOUND_SET = () -> new WolfSoundSet(WOLF_GRUMPY_AMBIENT.get(), WOLF_GRUMPY_DEATH.get(), WOLF_GRUMPY_GROWL.get(), WOLF_GRUMPY_HURT.get(), WOLF_GRUMPY_PANT.get(), WOLF_GRUMPY_WHINE.get(), SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_BIG_SOUND_SET = () -> new WolfSoundSet(WOLF_BIG_AMBIENT.get(), WOLF_BIG_DEATH.get(), WOLF_BIG_GROWL.get(), WOLF_BIG_HURT.get(), WOLF_BIG_PANT.get(), WOLF_BIG_WHINE.get(), SoundEvents.WOLF_STEP);
    public static final Supplier<WolfSoundSet> WOLF_CUTE_SOUND_SET = () -> new WolfSoundSet(WOLF_CUTE_AMBIENT.get(), WOLF_CUTE_DEATH.get(), WOLF_CUTE_GROWL.get(), WOLF_CUTE_HURT.get(), WOLF_CUTE_PANT.get(), WOLF_CUTE_WHINE.get(), SoundEvents.WOLF_STEP);
    
    
    // Chase the Skies
    
    public static final Supplier<SoundEvent> DRIED_GHAST_BREAK = REGISTRIES.register("block.dried_ghast.break");
    public static final Supplier<SoundEvent> DRIED_GHAST_STEP = REGISTRIES.register("block.dried_ghast.step");
    public static final Supplier<SoundEvent> DRIED_GHAST_FALL = REGISTRIES.register("block.dried_ghast.fall");
    public static final Supplier<SoundEvent> DRIED_GHAST_AMBIENT = REGISTRIES.register("block.dried_ghast.ambient");
    public static final Supplier<SoundEvent> DRIED_GHAST_AMBIENT_WATER = REGISTRIES.register("block.dried_ghast.ambient_water");
    public static final Supplier<SoundEvent> DRIED_GHAST_PLACE = REGISTRIES.register("block.dried_ghast.place");
    public static final Supplier<SoundEvent> DRIED_GHAST_PLACE_IN_WATER = REGISTRIES.register("block.dried_ghast.place_in_water");
    public static final Supplier<SoundEvent> DRIED_GHAST_TRANSITION = REGISTRIES.register("block.dried_ghast.transition");
    
    public static final Supplier<SoundEvent> GHASTLING_AMBIENT = REGISTRIES.register("entity.ghastling.ambient");
    public static final Supplier<SoundEvent> GHASTLING_DEATH = REGISTRIES.register("entity.ghastling.death");
    public static final Supplier<SoundEvent> GHASTLING_HURT = REGISTRIES.register("entity.ghastling.hurt");
    public static final Supplier<SoundEvent> GHASTLING_SPAWN = REGISTRIES.register("entity.ghastling.spawn");
    
    public static final Supplier<SoundEvent> HAPPY_GHAST_AMBIENT = REGISTRIES.register("entity.happy_ghast.ambient");
    public static final Supplier<SoundEvent> HAPPY_GHAST_DEATH = REGISTRIES.register("entity.happy_ghast.death");
    public static final Supplier<SoundEvent> HAPPY_GHAST_HURT = REGISTRIES.register("entity.happy_ghast.hurt");
    public static final Supplier<SoundEvent> HAPPY_GHAST_RIDING = REGISTRIES.register("entity.happy_ghast.riding");
    
    public static final Supplier<SoundEvent> HARNESS_EQUIP = REGISTRIES.register("entity.happy_ghast.equip");
    public static final Supplier<SoundEvent> HARNESS_UNEQUIP = REGISTRIES.register("entity.happy_ghast.unequip");
    public static final Supplier<SoundEvent> HARNESS_GOGGLES_UP = REGISTRIES.register("entity.happy_ghast.harness_goggles_up");
    public static final Supplier<SoundEvent> HARNESS_GOGGLES_DOWN = REGISTRIES.register("entity.happy_ghast.harness_goggles_down");
    
    public static final Supplier<SoundEvent> MUSIC_DISC_TEARS = REGISTRIES.register("music_disc.tears");
    
    
    // Hot as Lava
    
    public static final Supplier<SoundEvent> MUSIC_DISC_LAVA_CHICKEN = REGISTRIES.register("music_disc.lava_chicken");
    
    
    // Copper Age
    
    public static final Supplier<SoundEvent> COPPER_CHEST_CLOSE = REGISTRIES.register("block.copper_chest.close");
    public static final Supplier<SoundEvent> COPPER_CHEST_OPEN = REGISTRIES.register("block.copper_chest.open");
    public static final Supplier<SoundEvent> COPPER_CHEST_WEATHERED_CLOSE = REGISTRIES.register("block.copper_chest_weathered.close");
    public static final Supplier<SoundEvent> COPPER_CHEST_WEATHERED_OPEN = REGISTRIES.register("block.copper_chest_weathered.open");
    public static final Supplier<SoundEvent> COPPER_CHEST_OXIDIZED_CLOSE = REGISTRIES.register("block.copper_chest_oxidized.close");
    public static final Supplier<SoundEvent> COPPER_CHEST_OXIDIZED_OPEN = REGISTRIES.register("block.copper_chest_oxidized.open");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_STATUE_BREAK = REGISTRIES.register("block.copper_golem_statue.break");
    public static final Supplier<SoundEvent> COPPER_GOLEM_STATUE_PLACE = REGISTRIES.register("block.copper_golem_statue.place");
    public static final Supplier<SoundEvent> COPPER_GOLEM_STATUE_HIT = REGISTRIES.register("block.copper_golem_statue.hit");
    public static final Supplier<SoundEvent> COPPER_GOLEM_STATUE_STEP = REGISTRIES.register("block.copper_golem_statue.step");
    public static final Supplier<SoundEvent> COPPER_GOLEM_STATUE_FALL = REGISTRIES.register("block.copper_golem_statue.fall");
    
    public static final Supplier<SoundEvent> SHELF_ACTIVATE = REGISTRIES.register("block.shelf.activate");
    public static final Supplier<SoundEvent> SHELF_BREAK = REGISTRIES.register("block.shelf.break");
    public static final Supplier<SoundEvent> SHELF_DEACTIVATE = REGISTRIES.register("block.shelf.deactivate");
    public static final Supplier<SoundEvent> SHELF_FALL = REGISTRIES.register("block.shelf.fall");
    public static final Supplier<SoundEvent> SHELF_HIT = REGISTRIES.register("block.shelf.hit");
    public static final Supplier<SoundEvent> SHELF_MULTI_SWAP = REGISTRIES.register("block.shelf.multi_swap");
    public static final Supplier<SoundEvent> SHELF_PLACE = REGISTRIES.register("block.shelf.place");
    public static final Supplier<SoundEvent> SHELF_PLACE_ITEM = REGISTRIES.register("block.shelf.place_item");
    public static final Supplier<SoundEvent> SHELF_SINGLE_SWAP = REGISTRIES.register("block.shelf.single_swap");
    public static final Supplier<SoundEvent> SHELF_STEP = REGISTRIES.register("block.shelf.step");
    public static final Supplier<SoundEvent> SHELF_TAKE_ITEM = REGISTRIES.register("block.shelf.take_item");
    
    public static final Supplier<SoundEvent> ARMOR_EQUIP_COPPER = REGISTRIES.register("item.armor.equip_copper");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_STEP = REGISTRIES.register("entity.copper_golem.step");
    public static final Supplier<SoundEvent> COPPER_GOLEM_HURT = REGISTRIES.register("entity.copper_golem.hurt");
    public static final Supplier<SoundEvent> COPPER_GOLEM_DEATH = REGISTRIES.register("entity.copper_golem.death");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_WEATHERED_STEP = REGISTRIES.register("entity.copper_golem_weathered.step");
    public static final Supplier<SoundEvent> COPPER_GOLEM_WEATHERED_HURT = REGISTRIES.register("entity.copper_golem_weathered.hurt");
    public static final Supplier<SoundEvent> COPPER_GOLEM_WEATHERED_DEATH = REGISTRIES.register("entity.copper_golem_weathered.death");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_OXIDIZED_STEP = REGISTRIES.register("entity.copper_golem_oxidized.step");
    public static final Supplier<SoundEvent> COPPER_GOLEM_OXIDIZED_HURT = REGISTRIES.register("entity.copper_golem_oxidized.hurt");
    public static final Supplier<SoundEvent> COPPER_GOLEM_OXIDIZED_DEATH = REGISTRIES.register("entity.copper_golem_oxidized.death");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_SPIN = REGISTRIES.register("entity.copper_golem.spin");
    public static final Supplier<SoundEvent> COPPER_GOLEM_WEATHERED_SPIN = REGISTRIES.register("entity.copper_golem_weathered.spin");
    public static final Supplier<SoundEvent> COPPER_GOLEM_OXIDIZED_SPIN = REGISTRIES.register("entity.copper_golem_oxidized.spin");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_ITEM_GET = REGISTRIES.register("entity.copper_golem.no_item_get");
    public static final Supplier<SoundEvent> COPPER_GOLEM_ITEM_NO_GET = REGISTRIES.register("entity.copper_golem.no_item_no_get");
    public static final Supplier<SoundEvent> COPPER_GOLEM_ITEM_DROP = REGISTRIES.register("entity.copper_golem.item_drop");
    public static final Supplier<SoundEvent> COPPER_GOLEM_ITEM_NO_DROP = REGISTRIES.register("entity.copper_golem.item_no_drop");
    
    public static final Supplier<SoundEvent> COPPER_GOLEM_BECOME_STATUE = REGISTRIES.register("entity.copper_golem_become_statue");
    public static final Supplier<SoundEvent> COPPER_GOLEM_SPAWN = REGISTRIES.register("entity.copper_golem.spawn");
    public static final Supplier<SoundEvent> COPPER_GOLEM_SHEAR = REGISTRIES.register("entity.copper_golem.shear");
    
    public static final Supplier<SoundEvent> WEATHER_END_FLASH = REGISTRIES.register("weather.end_flash");
    
    
    // Mounts of Mayhem
    
    public static final Supplier<SoundEvent> LUNGE_1 = REGISTRIES.register("item.spear.lunge_1");
    public static final Supplier<SoundEvent> LUNGE_2 = REGISTRIES.register("item.spear.lunge_2");
    public static final Supplier<SoundEvent> LUNGE_3 = REGISTRIES.register("item.spear.lunge_3");
    
    public static final Holder<SoundEvent> SPEAR_USE = REGISTRIES.holder("item.spear.use");
    public static final Holder<SoundEvent> SPEAR_HIT = REGISTRIES.holder("item.spear.hit");
    public static final Holder<SoundEvent> SPEAR_ATTACK = REGISTRIES.holder("item.spear.attack");
    public static final Holder<SoundEvent> SPEAR_WOOD_USE = REGISTRIES.holder("item.spear_wood.use");
    public static final Holder<SoundEvent> SPEAR_WOOD_HIT = REGISTRIES.holder("item.spear_wood.hit");
    public static final Holder<SoundEvent> SPEAR_WOOD_ATTACK = REGISTRIES.holder("item.spear_wood.attack");
    
    public static final Supplier<SoundEvent> PARROT_IMITATE_PARCHED = REGISTRIES.register("entity.parrot.imitate.parched");
    public static final Supplier<SoundEvent> PARROT_IMITATE_CAMEL_HUSK = REGISTRIES.register("entity.parrot.imitate.camel_husk");
    
    public static final Supplier<SoundEvent> PARCHED_AMBIENT = REGISTRIES.register("entity.parched.ambient");
    public static final Supplier<SoundEvent> PARCHED_DEATH = REGISTRIES.register("entity.parched.death");
    public static final Supplier<SoundEvent> PARCHED_HURT = REGISTRIES.register("entity.parched.hurt");
    public static final Supplier<SoundEvent> PARCHED_STEP = REGISTRIES.register("entity.parched.step");
    
    public static final Supplier<SoundEvent> CAMEL_HUSK_AMBIENT = REGISTRIES.register("entity.camel_husk.ambient");
    public static final Supplier<SoundEvent> CAMEL_HUSK_DASH = REGISTRIES.register("entity.camel_husk.dash");
    public static final Supplier<SoundEvent> CAMEL_HUSK_DASH_READY = REGISTRIES.register("entity.camel_husk.dash_ready");
    public static final Supplier<SoundEvent> CAMEL_HUSK_DEATH = REGISTRIES.register("entity.camel_husk.death");
    public static final Supplier<SoundEvent> CAMEL_HUSK_EAT = REGISTRIES.register("entity.camel_husk.eat");
    public static final Supplier<SoundEvent> CAMEL_HUSK_HURT = REGISTRIES.register("entity.camel_husk.hurt");
    public static final Supplier<SoundEvent> CAMEL_HUSK_SADDLE = REGISTRIES.register("entity.camel_husk.saddle");
    public static final Supplier<SoundEvent> CAMEL_HUSK_SIT = REGISTRIES.register("entity.camel_husk.sit");
    public static final Supplier<SoundEvent> CAMEL_HUSK_STAND = REGISTRIES.register("entity.camel_husk.stand");
    public static final Supplier<SoundEvent> CAMEL_HUSK_STEP = REGISTRIES.register("entity.camel_husk.step");
    public static final Supplier<SoundEvent> CAMEL_HUSK_STEP_SAND = REGISTRIES.register("entity.camel_husk.step_sand");
    
    public static final Supplier<SoundEvent> ZOMBIE_HORSE_ANGRY = REGISTRIES.register("entity.zombie_horse.angry");
    public static final Supplier<SoundEvent> ZOMBIE_HORSE_EAT = REGISTRIES.register("entity.zombie_horse.eat");
    
    public static final Supplier<SoundEvent> NAUTILUS_AMBIENT = REGISTRIES.register("entity.nautilus.ambient");
    public static final Supplier<SoundEvent> NAUTILUS_AMBIENT_ON_LAND = REGISTRIES.register("entity.nautilus.ambient_land");
    public static final Supplier<SoundEvent> NAUTILUS_DASH = REGISTRIES.register("entity.nautilus.dash");
    public static final Supplier<SoundEvent> NAUTILUS_DASH_ON_LAND = REGISTRIES.register("entity.nautilus.dash_land");
    public static final Supplier<SoundEvent> NAUTILUS_DASH_READY = REGISTRIES.register("entity.nautilus.dash_ready");
    public static final Supplier<SoundEvent> NAUTILUS_DASH_READY_ON_LAND = REGISTRIES.register("entity.nautilus.dash_ready_land");
    public static final Supplier<SoundEvent> NAUTILUS_DEATH = REGISTRIES.register("entity.nautilus.death");
    public static final Supplier<SoundEvent> NAUTILUS_DEATH_ON_LAND = REGISTRIES.register("entity.nautilus.death_land");
    public static final Supplier<SoundEvent> NAUTILUS_EAT = REGISTRIES.register("entity.nautilus.eat");
    public static final Supplier<SoundEvent> NAUTILUS_HURT = REGISTRIES.register("entity.nautilus.hurt");
    public static final Supplier<SoundEvent> NAUTILUS_HURT_ON_LAND = REGISTRIES.register("entity.nautilus.hurt_land");
    public static final Supplier<SoundEvent> NAUTILUS_SWIM = REGISTRIES.register("entity.nautilus.swim");
    
    public static final Supplier<SoundEvent> NAUTILUS_RIDING = REGISTRIES.register("entity.nautilus.riding");
    
    public static final Supplier<SoundEvent> BABY_NAUTILUS_AMBIENT = REGISTRIES.register("entity.baby_nautilus.ambient");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_AMBIENT_ON_LAND = REGISTRIES.register("entity.baby_nautilus.ambient_land");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_DEATH = REGISTRIES.register("entity.baby_nautilus.death");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_DEATH_ON_LAND = REGISTRIES.register("entity.baby_nautilus.death_land");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_EAT = REGISTRIES.register("entity.baby_nautilus.eat");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_HURT = REGISTRIES.register("entity.baby_nautilus.hurt");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_HURT_ON_LAND = REGISTRIES.register("entity.baby_nautilus.hurt_land");
    public static final Supplier<SoundEvent> BABY_NAUTILUS_SWIM = REGISTRIES.register("entity.baby_nautilus.swim");
    
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_AMBIENT = REGISTRIES.register("entity.zombie_nautilus.ambient");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_AMBIENT_ON_LAND = REGISTRIES.register("entity.zombie_nautilus.ambient_land");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DASH = REGISTRIES.register("entity.zombie_nautilus.dash");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DASH_ON_LAND = REGISTRIES.register("entity.zombie_nautilus.dash_land");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DASH_READY = REGISTRIES.register("entity.zombie_nautilus.dash_ready");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DASH_READY_ON_LAND = REGISTRIES.register("entity.zombie_nautilus.dash_ready_land");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DEATH = REGISTRIES.register("entity.zombie_nautilus.death");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_DEATH_ON_LAND = REGISTRIES.register("entity.zombie_nautilus.death_land");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_EAT = REGISTRIES.register("entity.zombie_nautilus.eat");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_HURT = REGISTRIES.register("entity.zombie_nautilus.hurt");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_HURT_ON_LAND = REGISTRIES.register("entity.zombie_nautilus.hurt_land");
    public static final Supplier<SoundEvent> ZOMBIE_NAUTILUS_SWIM = REGISTRIES.register("entity.zombie_nautilus.swim");
    
    public static final Supplier<SoundEvent> PARROT_IMITATE_ZOMBIE_NAUTILUS = REGISTRIES.register("entity.parrot.imitate.zombie_nautilus");
    
    public static final Supplier<SoundEvent> NAUTILUS_SADDLE_UNDERWATER_EQUIP = REGISTRIES.register("item.nautilus_saddle_underwater_equip");
    public static final Supplier<SoundEvent> NAUTILUS_SADDLE_EQUIP = REGISTRIES.register("item.nautilus_saddle_equip");
    
    public static final Supplier<SoundEvent> ARMOR_EQUIP_NAUTILUS = REGISTRIES.register("item.armor.equip_nautilus");
    public static final Supplier<SoundEvent> ARMOR_UNEQUIP_NAUTILUS = REGISTRIES.register("item.armor.unequip_nautilus");
    
    
    // Tiny Takeover
    
    public static final Supplier<SoundEvent> GOLDEN_DANDELION_USE = REGISTRIES.register("item.golden_dandelion.use");
    public static final Supplier<SoundEvent> GOLDEN_DANDELION_UNUSE = REGISTRIES.register("item.golden_dandelion.unuse");
    
    public static final Supplier<SoundEvent> BABY_WOLF_AMBIENT = REGISTRIES.register("entity.baby_wolf.ambient");
    public static final Supplier<SoundEvent> BABY_WOLF_DEATH = REGISTRIES.register("entity.baby_wolf.death");
    public static final Supplier<SoundEvent> BABY_WOLF_GROWL = REGISTRIES.register("entity.baby_wolf.growl");
    public static final Supplier<SoundEvent> BABY_WOLF_HURT = REGISTRIES.register("entity.baby_wolf.hurt");
    public static final Supplier<SoundEvent> BABY_WOLF_PANT = REGISTRIES.register("entity.baby_wolf.pant");
    public static final Supplier<SoundEvent> BABY_WOLF_WHINE = REGISTRIES.register("entity.baby_wolf.whine");
    public static final Supplier<SoundEvent> BABY_WOLF_STEP = REGISTRIES.register("entity.baby_wolf.step");
    
    public static final Supplier<WolfSoundSet> BABY_WOLF_SOUND_SET = () -> new WolfSoundSet(BABY_WOLF_AMBIENT.get(), BABY_WOLF_DEATH.get(), BABY_WOLF_GROWL.get(), BABY_WOLF_HURT.get(), BABY_WOLF_PANT.get(), BABY_WOLF_WHINE.get(), BABY_WOLF_STEP.get());
    
    public static final Supplier<SoundEvent> CHICKEN_PICKY_AMBIENT = REGISTRIES.register("entity.chicken_picky.ambient");
    public static final Supplier<SoundEvent> CHICKEN_PICKY_DEATH = REGISTRIES.register("entity.chicken_picky.death");
    public static final Supplier<SoundEvent> CHICKEN_PICKY_HURT = REGISTRIES.register("entity.chicken_picky.hurt");
    
    public static final Supplier<SoundEvent> BABY_CHICKEN_AMBIENT = REGISTRIES.register("entity.baby_chicken.ambient");
    public static final Supplier<SoundEvent> BABY_CHICKEN_DEATH = REGISTRIES.register("entity.baby_chicken.death");
    public static final Supplier<SoundEvent> BABY_CHICKEN_HURT = REGISTRIES.register("entity.baby_chicken.hurt");
    public static final Supplier<SoundEvent> BABY_CHICKEN_STEP = REGISTRIES.register("entity.baby_chicken.step");
    
    public static final Supplier<ChickenSoundSet> CHICKEN_CLASSIC_SOUND_SET = () -> new ChickenSoundSet(SoundEvents.CHICKEN_AMBIENT, SoundEvents.CHICKEN_DEATH, SoundEvents.CHICKEN_HURT, SoundEvents.CHICKEN_STEP);
    public static final Supplier<ChickenSoundSet> CHICKEN_PICKY_SOUND_SET = () -> new ChickenSoundSet(CHICKEN_PICKY_AMBIENT.get(), CHICKEN_PICKY_DEATH.get(), CHICKEN_PICKY_HURT.get(), SoundEvents.CHICKEN_STEP);
    public static final Supplier<ChickenSoundSet> BABY_CHICKEN_SOUND_SET = () -> new ChickenSoundSet(BABY_CHICKEN_AMBIENT.get(), BABY_CHICKEN_DEATH.get(), BABY_CHICKEN_HURT.get(), BABY_CHICKEN_STEP.get());
    
    public static final Supplier<SoundEvent> COW_MOODY_AMBIENT = REGISTRIES.register("entity.cow_moody.ambient");
    public static final Supplier<SoundEvent> COW_MOODY_DEATH = REGISTRIES.register("entity.cow_moody.death");
    public static final Supplier<SoundEvent> COW_MOODY_HURT = REGISTRIES.register("entity.cow_moody.hurt");
    
    public static final Supplier<CowSoundVariant> COW_CLASSIC_SOUND_SET = () -> new CowSoundVariant(SoundEvents.COW_AMBIENT, SoundEvents.COW_DEATH, SoundEvents.COW_HURT, SoundEvents.COW_STEP);
    public static final Supplier<CowSoundVariant> COW_MOODY_SOUND_SET = () -> new CowSoundVariant(COW_MOODY_AMBIENT.get(), COW_MOODY_DEATH.get(), COW_MOODY_HURT.get(), SoundEvents.COW_STEP);
    
    public static final Supplier<SoundEvent> PIG_MINI_AMBIENT = REGISTRIES.register("entity.pig_mini.ambient");
    public static final Supplier<SoundEvent> PIG_MINI_DEATH = REGISTRIES.register("entity.pig_mini.death");
    public static final Supplier<SoundEvent> PIG_MINI_HURT = REGISTRIES.register("entity.pig_mini.hurt");
    
    public static final Supplier<SoundEvent> PIG_BIG_AMBIENT = REGISTRIES.register("entity.pig_big.ambient");
    public static final Supplier<SoundEvent> PIG_BIG_DEATH = REGISTRIES.register("entity.pig_big.death");
    public static final Supplier<SoundEvent> PIG_BIG_HURT = REGISTRIES.register("entity.pig_big.hurt");
    
    public static final Supplier<SoundEvent> BABY_PIG_AMBIENT = REGISTRIES.register("entity.baby_pig.ambient");
    public static final Supplier<SoundEvent> BABY_PIG_DEATH = REGISTRIES.register("entity.baby_pig.death");
    public static final Supplier<SoundEvent> BABY_PIG_HURT = REGISTRIES.register("entity.baby_pig.hurt");
    public static final Supplier<SoundEvent> BABY_PIG_STEP = REGISTRIES.register("entity.baby_pig.step");
    
    public static final Supplier<PigSoundSet> PIG_CLASSIC_SOUND_SET = () -> new PigSoundSet(SoundEvents.PIG_AMBIENT, SoundEvents.PIG_DEATH, SoundEvents.PIG_HURT, SoundEvents.PIG_STEP);
    public static final Supplier<PigSoundSet> PIG_MINI_SOUND_SET = () -> new PigSoundSet(PIG_MINI_AMBIENT.get(), PIG_MINI_DEATH.get(), PIG_MINI_HURT.get(), SoundEvents.PIG_STEP);
    public static final Supplier<PigSoundSet> PIG_BIG_SOUND_SET = () -> new PigSoundSet(PIG_BIG_AMBIENT.get(), PIG_BIG_DEATH.get(), PIG_BIG_HURT.get(), SoundEvents.PIG_STEP);
    public static final Supplier<PigSoundSet> BABY_PIG_SOUND_SET = () -> new PigSoundSet(BABY_PIG_AMBIENT.get(), BABY_PIG_DEATH.get(), BABY_PIG_HURT.get(), BABY_PIG_STEP.get());
    
    public static final Supplier<SoundEvent> CAT_ROYAL_AMBIENT = REGISTRIES.register("entity.cat_royal.ambient");
    public static final Supplier<SoundEvent> CAT_ROYAL_STRAY_AMBIENT = REGISTRIES.register("entity.cat_royal.stray_ambient");
    public static final Supplier<SoundEvent> CAT_ROYAL_HISS = REGISTRIES.register("entity.cat_royal.hiss");
    public static final Supplier<SoundEvent> CAT_ROYAL_HURT = REGISTRIES.register("entity.cat_royal.hurt");
    public static final Supplier<SoundEvent> CAT_ROYAL_DEATH = REGISTRIES.register("entity.cat_royal.death");
    public static final Supplier<SoundEvent> CAT_ROYAL_EAT = REGISTRIES.register("entity.cat_royal.eat");
    public static final Supplier<SoundEvent> CAT_ROYAL_BEG_FOR_FOOD = REGISTRIES.register("entity.cat_royal.beg_for_food");
    public static final Supplier<SoundEvent> CAT_ROYAL_PURR = REGISTRIES.register("entity.cat_royal.purr");
    public static final Supplier<SoundEvent> CAT_ROYAL_PURREOW = REGISTRIES.register("entity.cat_royal.purreow");
    
    public static final Supplier<SoundEvent> BABY_CAT_AMBIENT = REGISTRIES.register("entity.baby_cat.ambient");
    public static final Supplier<SoundEvent> BABY_CAT_STRAY_AMBIENT = REGISTRIES.register("entity.baby_cat.stray_ambient");
    public static final Supplier<SoundEvent> BABY_CAT_HISS = REGISTRIES.register("entity.baby_cat.hiss");
    public static final Supplier<SoundEvent> BABY_CAT_HURT = REGISTRIES.register("entity.baby_cat.hurt");
    public static final Supplier<SoundEvent> BABY_CAT_DEATH = REGISTRIES.register("entity.baby_cat.death");
    public static final Supplier<SoundEvent> BABY_CAT_EAT = REGISTRIES.register("entity.baby_cat.eat");
    public static final Supplier<SoundEvent> BABY_CAT_BEG_FOR_FOOD = REGISTRIES.register("entity.baby_cat.beg_for_food");
    public static final Supplier<SoundEvent> BABY_CAT_PURR = REGISTRIES.register("entity.baby_cat.purr");
    public static final Supplier<SoundEvent> BABY_CAT_PURREOW = REGISTRIES.register("entity.baby_cat.purreow");
    
    public static final Supplier<CatSoundSet> CAT_CLASSIC_SOUND_SET = () -> new CatSoundSet(SoundEvents.CAT_AMBIENT, SoundEvents.CAT_STRAY_AMBIENT, SoundEvents.CAT_HISS, SoundEvents.CAT_HURT, SoundEvents.CAT_DEATH, SoundEvents.CAT_EAT, SoundEvents.CAT_BEG_FOR_FOOD, SoundEvents.CAT_PURR, SoundEvents.CAT_PURREOW);
    public static final Supplier<CatSoundSet> CAT_ROYAL_SOUND_SET = () -> new CatSoundSet(CAT_ROYAL_AMBIENT.get(), CAT_ROYAL_STRAY_AMBIENT.get(), CAT_ROYAL_HISS.get(), CAT_ROYAL_HURT.get(), CAT_ROYAL_DEATH.get(), CAT_ROYAL_EAT.get(), CAT_ROYAL_BEG_FOR_FOOD.get(), CAT_ROYAL_PURR.get(), CAT_ROYAL_PURREOW.get());
    public static final Supplier<CatSoundSet> BABY_CAT_SOUND_SET = () -> new CatSoundSet(BABY_CAT_AMBIENT.get(), BABY_CAT_STRAY_AMBIENT.get(), BABY_CAT_HISS.get(), BABY_CAT_HURT.get(), BABY_CAT_DEATH.get(), BABY_CAT_EAT.get(), BABY_CAT_BEG_FOR_FOOD.get(), BABY_CAT_PURR.get(), BABY_CAT_PURREOW.get());
    
    
    // Chaos Cubed
    
    public static final Supplier<SoundEvent> CINNABAR_BREAK = REGISTRIES.register("block.cinnabar.break");
    public static final Supplier<SoundEvent> CINNABAR_STEP = REGISTRIES.register("block.cinnabar.step");
    public static final Supplier<SoundEvent> CINNABAR_PLACE = REGISTRIES.register("block.cinnabar.place");
    public static final Supplier<SoundEvent> CINNABAR_HIT = REGISTRIES.register("block.cinnabar.hit");
    public static final Supplier<SoundEvent> CINNABAR_FALL = REGISTRIES.register("block.cinnabar.fall");
    
    public static final Supplier<SoundEvent> SULFUR_BREAK = REGISTRIES.register("block.sulfur.break");
    public static final Supplier<SoundEvent> SULFUR_STEP = REGISTRIES.register("block.sulfur.step");
    public static final Supplier<SoundEvent> SULFUR_PLACE = REGISTRIES.register("block.sulfur.place");
    public static final Supplier<SoundEvent> SULFUR_HIT = REGISTRIES.register("block.sulfur.hit");
    public static final Supplier<SoundEvent> SULFUR_FALL = REGISTRIES.register("block.sulfur.fall");
    
    public static final Supplier<SoundEvent> SULFUR_SPIKE_BREAK = REGISTRIES.register("block.sulfur_spike.break");
    public static final Supplier<SoundEvent> SULFUR_SPIKE_STEP = REGISTRIES.register("block.sulfur_spike.step");
    public static final Supplier<SoundEvent> SULFUR_SPIKE_PLACE = REGISTRIES.register("block.sulfur_spike.place");
    public static final Supplier<SoundEvent> SULFUR_SPIKE_HIT = REGISTRIES.register("block.sulfur_spike.hit");
    public static final Supplier<SoundEvent> SULFUR_SPIKE_FALL = REGISTRIES.register("block.sulfur_spike.fall");
    public static final Supplier<SoundEvent> SULFUR_SPIKE_LAND = REGISTRIES.register("block.sulfur_spike.land");

    public static final Supplier<SoundEvent> POTENT_SULFUR_BREAK = REGISTRIES.register("block.potent_sulfur.break");
    public static final Supplier<SoundEvent> POTENT_SULFUR_STEP = REGISTRIES.register("block.potent_sulfur.step");
    public static final Supplier<SoundEvent> POTENT_SULFUR_PLACE = REGISTRIES.register("block.potent_sulfur.place");
    public static final Supplier<SoundEvent> POTENT_SULFUR_HIT = REGISTRIES.register("block.potent_sulfur.hit");
    public static final Supplier<SoundEvent> POTENT_SULFUR_FALL = REGISTRIES.register("block.potent_sulfur.fall");

    public static final Supplier<SoundEvent> NOXIOUS_GAS = REGISTRIES.register("block.potent_sulfur.noxious_gas");
    
    public static final Supplier<SoundEvent> GEYSER_ERUPTION_START = REGISTRIES.register("block.potent_sulfur.geyser_eruption");
    public static final Supplier<SoundEvent> GEYSER_ERUPTION_ACTIVE = REGISTRIES.register("block.potent_sulfur.geyser_eruption_active");

    public static final Supplier<SoundEvent> GEYSER_CONTINUOUS_START = REGISTRIES.register("block.potent_sulfur.geyser_continuous_eruption");
    public static final Supplier<SoundEvent> GEYSER_CONTINUOUS_ACTIVE = REGISTRIES.register("block.potent_sulfur.geyser_continuous_eruption_active");
    
    public static final Supplier<SoundEvent> BUCKET_EMPTY_SULFUR_CUBE = REGISTRIES.register("item.bucket.empty_sulfur_cube");
    public static final Supplier<SoundEvent> BUCKET_FILL_SULFUR_CUBE = REGISTRIES.register("item.bucket.fill_sulfur_cube");
    
    public static final Supplier<SoundEvent> SULFUR_CUBE_ABSORB = REGISTRIES.register("entity.sulfur_cube.absorb");
    public static final Supplier<SoundEvent> SULFUR_CUBE_BOUNCE = REGISTRIES.register("entity.sulfur_cube.bounce");
    public static final Supplier<SoundEvent> SULFUR_CUBE_DEATH = REGISTRIES.register("entity.sulfur_cube.death");
    public static final Supplier<SoundEvent> SULFUR_CUBE_EJECT = REGISTRIES.register("entity.sulfur_cube.eject");
    public static final Supplier<SoundEvent> SULFUR_CUBE_HURT = REGISTRIES.register("entity.sulfur_cube.hurt");
    public static final Supplier<SoundEvent> SULFUR_CUBE_JUMP = REGISTRIES.register("entity.sulfur_cube.jump");
    public static final Supplier<SoundEvent> SULFUR_CUBE_SQUISH = REGISTRIES.register("entity.sulfur_cube.squish");
    
    public static final Supplier<SoundEvent> SULFUR_CUBE_SMALL_DEATH = REGISTRIES.register("entity.small_sulfur_cube.death");
    public static final Supplier<SoundEvent> SULFUR_CUBE_SMALL_HURT = REGISTRIES.register("entity.small_sulfur_cube.hurt");
    public static final Supplier<SoundEvent> SULFUR_CUBE_SMALL_JUMP = REGISTRIES.register("entity.small_sulfur_cube.jump");
    public static final Supplier<SoundEvent> SULFUR_CUBE_SMALL_SQUISH = REGISTRIES.register("entity.small_sulfur_cube.squish");
    public static final Supplier<SoundEvent> SULFUR_CUBE_SMALL_EAT = REGISTRIES.register("entity.small_sulfur_cube.eat");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_REGULAR_HIT = REGISTRIES.holder("entity.sulfur_cube.regular.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_REGULAR_PUSH = REGISTRIES.holder("entity.sulfur_cube.regular.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_BOUNCY_HIT = REGISTRIES.holder("entity.sulfur_cube.bouncy.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_BOUNCY_PUSH = REGISTRIES.holder("entity.sulfur_cube.bouncy.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_BOUNCY_HIT = REGISTRIES.holder("entity.sulfur_cube.slow_bouncy.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_BOUNCY_PUSH = REGISTRIES.holder("entity.sulfur_cube.slow_bouncy.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_FLAT_HIT = REGISTRIES.holder("entity.sulfur_cube.slow_flat.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_FLAT_PUSH = REGISTRIES.holder("entity.sulfur_cube.slow_flat.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_FAST_FLAT_HIT = REGISTRIES.holder("entity.sulfur_cube.fast_flat.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_FAST_FLAT_PUSH = REGISTRIES.holder("entity.sulfur_cube.fast_flat.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_LIGHT_HIT = REGISTRIES.holder("entity.sulfur_cube.light.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_LIGHT_PUSH = REGISTRIES.holder("entity.sulfur_cube.light.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_FAST_SLIDING_HIT = REGISTRIES.holder("entity.sulfur_cube.fast_sliding.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_FAST_SLIDING_PUSH = REGISTRIES.holder("entity.sulfur_cube.fast_sliding.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_SLIDING_HIT = REGISTRIES.holder("entity.sulfur_cube.slow_sliding.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_SLOW_SLIDING_PUSH = REGISTRIES.holder("entity.sulfur_cube.slow_sliding.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_STICKY_HIT = REGISTRIES.holder("entity.sulfur_cube.sticky.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_STICKY_PUSH = REGISTRIES.holder("entity.sulfur_cube.sticky.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_HIGH_RESISTANCE_HIT = REGISTRIES.holder("entity.sulfur_cube.high_resistance.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_HIGH_RESISTANCE_PUSH = REGISTRIES.holder("entity.sulfur_cube.high_resistance.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_EXPLOSIVE_HIT = REGISTRIES.holder("entity.sulfur_cube.explosive.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_EXPLOSIVE_PUSH = REGISTRIES.holder("entity.sulfur_cube.explosive.push");
    
    public static final Holder<SoundEvent> SULFUR_CUBE_HOT_HIT = REGISTRIES.holder("entity.sulfur_cube.hot.hit");
    public static final Holder<SoundEvent> SULFUR_CUBE_HOT_PUSH = REGISTRIES.holder("entity.sulfur_cube.hot.push");
    
    public static final Holder<SoundEvent> MUSIC_BIOME_SULFUR_CAVES = REGISTRIES.holder("music.overworld.sulfur_caves");
    
    public static final Supplier<SoundEvent> MUSIC_DISC_BOUNCE = REGISTRIES.register("music_disc.bounce");
    
    
    // Wilderness Bound
    
    public static final Supplier<SoundEvent> POPLAR_LEAVES_BREAK = REGISTRIES.register("block.poplar_leaves.break");
    public static final Supplier<SoundEvent> POPLAR_LEAVES_HIT = REGISTRIES.register("block.poplar_leaves.hit");
    public static final Supplier<SoundEvent> POPLAR_LEAVES_FALL = REGISTRIES.register("block.poplar_leaves.fall");
    public static final Supplier<SoundEvent> POPLAR_LEAVES_PLACE = REGISTRIES.register("block.poplar_leaves.place");
    public static final Supplier<SoundEvent> POPLAR_LEAVES_STEP = REGISTRIES.register("block.poplar_leaves.step");
    public static final Holder<SoundEvent> POPLAR_LEAVES_AMBIENT = REGISTRIES.holder("block.poplar_leaves.ambient");
    
    public static final Supplier<SoundEvent> RED_SHRUB_BREAK = REGISTRIES.register("block.red_shrub.break");
    public static final Supplier<SoundEvent> RED_SHRUB_PLACE = REGISTRIES.register("block.red_shrub.place");
    
    public static final Supplier<SoundEvent> SHELF_MUSHROOM_BREAK = REGISTRIES.register("block.shelf_mushroom.break");
    public static final Supplier<SoundEvent> SHELF_MUSHROOM_FALL = REGISTRIES.register("block.shelf_mushroom.fall");
    public static final Supplier<SoundEvent> SHELF_MUSHROOM_PLACE = REGISTRIES.register("block.shelf_mushroom.place");
    public static final Supplier<SoundEvent> SHELF_MUSHROOM_STEP = REGISTRIES.register("block.shelf_mushroom.step");
    public static final Supplier<SoundEvent> SHELF_MUSHROOM_BOUNCE = REGISTRIES.register("block.shelf_mushroom.bounce");
    
    public static final Supplier<SoundEvent> STRAW_BED_BREAK = REGISTRIES.register("block.straw_bed.break");
    public static final Supplier<SoundEvent> STRAW_BED_BREAK_LEAVE = REGISTRIES.register("block.straw_bed.break_leave");
    public static final Supplier<SoundEvent> STRAW_BED_STEP = REGISTRIES.register("block.straw_bed.step");
    public static final Supplier<SoundEvent> STRAW_BED_PLACE = REGISTRIES.register("block.straw_bed.place");
    public static final Supplier<SoundEvent> STRAW_BED_HIT = REGISTRIES.register("block.straw_bed.hit");
    public static final Supplier<SoundEvent> STRAW_BED_FALL = REGISTRIES.register("block.straw_bed.fall");
    
    public static final Supplier<SoundEvent> CUSHION_BREAK = REGISTRIES.register("entity.cushion.break");
    public static final Supplier<SoundEvent> CUSHION_PLACE = REGISTRIES.register("entity.cushion.place");
    public static final Supplier<SoundEvent> CUSHION_SIT = REGISTRIES.register("entity.cushion.sit");
    public static final Supplier<SoundEvent> CUSHION_GET_UP = REGISTRIES.register("entity.cushion.get_up");
    
    
    // Deep Freeze
    
    public static final Supplier<SoundEvent> BLUE_ICE_BREAK = REGISTRIES.register("block.blue_ice.break");
    public static final Supplier<SoundEvent> BLUE_ICE_STEP = REGISTRIES.register("block.blue_ice.step");
    public static final Supplier<SoundEvent> BLUE_ICE_PLACE = REGISTRIES.register("block.blue_ice.place");
    public static final Supplier<SoundEvent> BLUE_ICE_HIT = REGISTRIES.register("block.blue_ice.hit");
    public static final Supplier<SoundEvent> BLUE_ICE_FALL = REGISTRIES.register("block.blue_ice.fall");
    
    public static final Supplier<SoundEvent> BRITTLE_ICE_BREAK = REGISTRIES.register("block.brittle_ice.break");
    public static final Supplier<SoundEvent> BRITTLE_ICE_STEP = REGISTRIES.register("block.brittle_ice.step");
    public static final Supplier<SoundEvent> BRITTLE_ICE_PLACE = REGISTRIES.register("block.brittle_ice.place");
    public static final Supplier<SoundEvent> BRITTLE_ICE_HIT = REGISTRIES.register("block.brittle_ice.hit");
    public static final Supplier<SoundEvent> BRITTLE_ICE_FALL = REGISTRIES.register("block.brittle_ice.fall");
    public static final Supplier<SoundEvent> BRITTLE_ICE_CRACK = REGISTRIES.register("block.brittle_ice.crack");
    
    public static final Supplier<SoundEvent> CHISELED_SOULSHALE_BREAK = REGISTRIES.register("block.chiseled_soulshale.break");
    public static final Supplier<SoundEvent> CHISELED_SOULSHALE_STEP = REGISTRIES.register("block.chiseled_soulshale.step");
    public static final Supplier<SoundEvent> CHISELED_SOULSHALE_PLACE = REGISTRIES.register("block.chiseled_soulshale.place");
    public static final Supplier<SoundEvent> CHISELED_SOULSHALE_HIT = REGISTRIES.register("block.chiseled_soulshale.hit");
    public static final Supplier<SoundEvent> CHISELED_SOULSHALE_FALL = REGISTRIES.register("block.chiseled_soulshale.fall");
    
    public static final Supplier<SoundEvent> FROSTED_ICE_BREAK = REGISTRIES.register("block.frosted_ice.break");
    public static final Supplier<SoundEvent> FROSTED_ICE_STEP = REGISTRIES.register("block.frosted_ice.step");
    public static final Supplier<SoundEvent> FROSTED_ICE_PLACE = REGISTRIES.register("block.frosted_ice.place");
    public static final Supplier<SoundEvent> FROSTED_ICE_HIT = REGISTRIES.register("block.frosted_ice.hit");
    public static final Supplier<SoundEvent> FROSTED_ICE_FALL = REGISTRIES.register("block.frosted_ice.fall");
    
    public static final Supplier<SoundEvent> ICE_BREAK = REGISTRIES.register("block.ice.break");
    public static final Supplier<SoundEvent> ICE_STEP = REGISTRIES.register("block.ice.step");
    public static final Supplier<SoundEvent> ICE_PLACE = REGISTRIES.register("block.ice.place");
    public static final Supplier<SoundEvent> ICE_HIT = REGISTRIES.register("block.ice.hit");
    public static final Supplier<SoundEvent> ICE_FALL = REGISTRIES.register("block.ice.fall");
    public static final Supplier<SoundEvent> ICE_BLOCK_AMBIENT = REGISTRIES.register("block.ice.ambient");
    
    public static final Supplier<SoundEvent> ICE_CRYSTAL_BREAK = REGISTRIES.register("block.ice_crystal.break");
    public static final Supplier<SoundEvent> ICE_CRYSTAL_STEP = REGISTRIES.register("block.ice_crystal.step");
    public static final Supplier<SoundEvent> ICE_CRYSTAL_PLACE = REGISTRIES.register("block.ice_crystal.place");
    public static final Supplier<SoundEvent> ICE_CRYSTAL_HIT = REGISTRIES.register("block.ice_crystal.hit");
    public static final Supplier<SoundEvent> ICE_CRYSTAL_FALL = REGISTRIES.register("block.ice_crystal.fall");
    public static final Supplier<SoundEvent> ICE_CRYSTAL_AMBIENT = REGISTRIES.register("block.ice_crystal.ambient");
    
    public static final Supplier<SoundEvent> ICICLE_LAND = REGISTRIES.register("block.icicle.land");
    public static final Supplier<SoundEvent> ICICLE_BREAK = REGISTRIES.register("block.icicle.break");
    public static final Supplier<SoundEvent> ICICLE_STEP = REGISTRIES.register("block.icicle.step");
    public static final Supplier<SoundEvent> ICICLE_PLACE = REGISTRIES.register("block.icicle.place");
    public static final Supplier<SoundEvent> ICICLE_HIT = REGISTRIES.register("block.icicle.hit");
    public static final Supplier<SoundEvent> ICICLE_FALL = REGISTRIES.register("block.icicle.fall");
    
    public static final Supplier<SoundEvent> PACKED_ICE_BREAK = REGISTRIES.register("block.packed_ice.break");
    public static final Supplier<SoundEvent> PACKED_ICE_STEP = REGISTRIES.register("block.packed_ice.step");
    public static final Supplier<SoundEvent> PACKED_ICE_PLACE = REGISTRIES.register("block.packed_ice.place");
    public static final Supplier<SoundEvent> PACKED_ICE_HIT = REGISTRIES.register("block.packed_ice.hit");
    public static final Supplier<SoundEvent> PACKED_ICE_FALL = REGISTRIES.register("block.packed_ice.fall");
    
    public static final Supplier<SoundEvent> ICE_BALL_THROW = REGISTRIES.register("entity.ice_ball.throw");
    public static final Supplier<SoundEvent> ICE_BALL_BREAK = REGISTRIES.register("entity.ice_ball.break");
    
    public static final Supplier<SoundEvent> FROSTBITE_AMBIENT = REGISTRIES.register("entity.frostbite.ambient");
    public static final Supplier<SoundEvent> FROSTBITE_HURT = REGISTRIES.register("entity.frostbite.hurt");
    public static final Supplier<SoundEvent> FROSTBITE_DEATH = REGISTRIES.register("entity.frostbite.death");
    public static final Supplier<SoundEvent> FROSTBITE_STEP = REGISTRIES.register("entity.frostbite.step");
    
    public static final Supplier<SoundEvent> FROSTBITE_CONVERTED_TO_ZOMBIE = REGISTRIES.register("entity.frostbite.converted_to_zombie");
    public static final Supplier<SoundEvent> ZOMBIE_CONVERTED_TO_FROSTBITE = REGISTRIES.register("entity.zombie.converted_to_frostbite");
    
    public static final Supplier<SoundEvent> APPLY_EFFECT_FREEZING = REGISTRIES.register("event.mob_effect.freezing");
    
    public static final Supplier<SoundEvent> MUSIC_DISC_FLURRY = REGISTRIES.register("music_disc.flurry");
}