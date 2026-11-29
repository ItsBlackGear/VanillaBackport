package com.blackgear.vanillabackport.data.server.advancement;

import com.blackgear.vanillabackport.common.level.blocks.CopperBulbBlock;
import com.blackgear.vanillabackport.common.level.blocks.VaultBlock;
import com.blackgear.vanillabackport.common.triggers.CrafterRecipeCraftedTrigger;
import com.blackgear.vanillabackport.common.triggers.FallAfterExplosionTrigger;
import com.blackgear.vanillabackport.common.triggers.PlayerShearedEquipmentTrigger;
import com.blackgear.vanillabackport.common.level.blocks.CreakingHeartBlock;
import com.blackgear.vanillabackport.common.level.blocks.CreakingHeartState;
import com.blackgear.vanillabackport.common.level.entities.mob.animal.wolf.WolfVariants;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockStateProperties;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlocks;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import com.blackgear.vanillabackport.common.registries.items.ModItems;
import com.blackgear.vanillabackport.common.triggers.SpearMobsTrigger;
import com.blackgear.vanillabackport.common.worldgen.structures.TrickyTrialsStructures;
import com.blackgear.vanillabackport.core.data.tags.ModBlockTags;
import com.blackgear.vanillabackport.core.data.tags.ModDamageTypeTags;
import com.blackgear.vanillabackport.core.data.tags.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.predicates.*;

import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class AdvancementGenerator extends FabricAdvancementProvider {
    private static final Item[] WAX_SCRAPING_TOOLS = new Item[] {
        Items.WOODEN_AXE,
        Items.GOLDEN_AXE,
        Items.STONE_AXE,
        ModItems.COPPER_AXE.get(),
        Items.IRON_AXE,
        Items.DIAMOND_AXE,
        Items.NETHERITE_AXE
    };
    
    public AdvancementGenerator(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateAdvancement(Consumer<Advancement> writer) {
        // Adventure advancements
        Advancement adventure = Advancement.Builder.advancement().build(new ResourceLocation("adventure/root"));

        Advancement.Builder.advancement()
            .parent(adventure)
            .display(
                ModItems.ARMADILLO_SCUTE.get(),
                Component.translatable("advancements.adventure.brush_armadillo.title"),
                Component.translatable("advancements.adventure.brush_armadillo.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("brush_armadillo", PlayerInteractTrigger.TriggerInstance.itemUsedOnEntity(
                ItemPredicate.Builder.item().of(Items.BRUSH),
                EntityPredicate.wrap(EntityPredicate.Builder.entity().of(ModEntityTypes.ARMADILLO.get()).build())
            ))
            .save(writer, "adventure/brush_armadillo");
        
        Advancement minecraftTrialsEdition = Advancement.Builder.advancement()
            .parent(adventure)
            .display(
                ModBlocks.CHISELED_TUFF.get(),
                Component.translatable("advancements.adventure.minecraft_trials_edition.title"),
                Component.translatable("advancements.adventure.minecraft_trials_edition.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("minecraft_trials_edition", PlayerTrigger.TriggerInstance.located(
                LocationPredicate.Builder.location()
                    .setStructure(TrickyTrialsStructures.TRIAL_CHAMBERS)
                    .build()
            ))
            .save(writer, "adventure/minecraft_trials_edition");

        Advancement.Builder.advancement()
            .parent(minecraftTrialsEdition)
            .display(
                ModBlocks.COPPER_BULB.get(),
                Component.translatable("advancements.adventure.lighten_up.title"),
                Component.translatable("advancements.adventure.lighten_up.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("lighten_up", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                LocationPredicate.Builder.location().setBlock(
                    BlockPredicate.Builder.block().of(
                        ModBlocks.OXIDIZED_COPPER_BULB.get(),
                        ModBlocks.WEATHERED_COPPER_BULB.get(),
                        ModBlocks.EXPOSED_COPPER_BULB.get(),
                        ModBlocks.WAXED_OXIDIZED_COPPER_BULB.get(),
                        ModBlocks.WAXED_WEATHERED_COPPER_BULB.get(),
                        ModBlocks.WAXED_EXPOSED_COPPER_BULB.get()
                    )
                    .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(CopperBulbBlock.LIT, true).build()).build()
                ),
                ItemPredicate.Builder.item().of(WAX_SCRAPING_TOOLS)
            ))
            .save(writer, "adventure/lighten_up");
        
        Advancement underLockAndKey = Advancement.Builder.advancement()
            .parent(minecraftTrialsEdition)
            .display(
                ModItems.TRIAL_KEY.get(),
                Component.translatable("advancements.adventure.under_lock_and_key.title"),
                Component.translatable("advancements.adventure.under_lock_and_key.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("under_lock_and_key", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                LocationPredicate.Builder.location().setBlock(
                    BlockPredicate.Builder.block()
                        .of(ModBlocks.VAULT.get())
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(VaultBlock.OMINOUS, false).build()).build()
                ),
                ItemPredicate.Builder.item().of(ModItems.TRIAL_KEY.get())
            ))
            .save(writer, "adventure/under_lock_and_key");
        
        Advancement.Builder.advancement()
            .parent(underLockAndKey)
            .display(
                ModItems.OMINOUS_TRIAL_KEY.get(),
                Component.translatable("advancements.adventure.revaulting.title"),
                Component.translatable("advancements.adventure.revaulting.description"),
                null,
                FrameType.GOAL,
                true,
                true,
                false
            )
            .addCriterion("revaulting", ItemUsedOnLocationTrigger.TriggerInstance.itemUsedOnBlock(
                LocationPredicate.Builder.location().setBlock(
                    BlockPredicate.Builder.block()
                        .of(ModBlocks.VAULT.get())
                        .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(VaultBlock.OMINOUS, true).build()).build()
                ),
                ItemPredicate.Builder.item().of(ModItems.OMINOUS_TRIAL_KEY.get())
            ))
            .save(writer, "adventure/revaulting");
        
        Advancement.Builder.advancement()
            .parent(minecraftTrialsEdition)
            .display(
                ModItems.WIND_CHARGE.get(),
                Component.translatable("advancements.adventure.blowback.title"),
                Component.translatable("advancements.adventure.blowback.description"),
                null,
                FrameType.CHALLENGE,
                true,
                true,
                false
            )
            .rewards(AdvancementRewards.Builder.experience(40))
            .addCriterion("blowback", KilledTrigger.TriggerInstance.playerKilledEntity(
                EntityPredicate.Builder.entity().of(ModEntityTypes.BREEZE.get()),
                DamageSourcePredicate.Builder.damageType()
                    .tag(TagPredicate.is(DamageTypeTags.IS_PROJECTILE))
                    .direct(EntityPredicate.Builder.entity().of(ModEntityTypes.BREEZE_WIND_CHARGE.get()))
            ))
            .save(writer, "adventure/blowback");
        
        Advancement.Builder.advancement()
            .parent(adventure)
            .display(
                ModBlocks.CRAFTER.get(),
                Component.translatable("advancements.adventure.crafters_crafting_crafters.title"),
                Component.translatable("advancements.adventure.crafters_crafting_crafters.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("crafter_crafted_crafter", CrafterRecipeCraftedTrigger.TriggerInstance.craftedItem(new ResourceLocation("crafter")))
            .save(writer, "adventure/crafters_crafting_crafters");
        
        Advancement.Builder.advancement()
            .parent(adventure)
            .display(
                ModItems.WIND_CHARGE.get(),
                Component.translatable("advancements.adventure.who_needs_rockets.title"),
                Component.translatable("advancements.adventure.who_needs_rockets.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("who_needs_rockets", FallAfterExplosionTrigger.TriggerInstance.fallAfterExplosion(
                DistancePredicate.vertical(MinMaxBounds.Doubles.atLeast(7.0)),
                EntityPredicate.Builder.entity().of(ModEntityTypes.WIND_CHARGE.get())
            ))
            .save(writer, "adventure/who_needs_rockets");
        
        Advancement.Builder.advancement()
            .parent(minecraftTrialsEdition)
            .display(
                ModItems.MACE.get(),
                Component.translatable("advancements.adventure.overoverkill.title"),
                Component.translatable("advancements.adventure.overoverkill.description"),
                null,
                FrameType.CHALLENGE,
                true,
                true,
                false
            )
            .rewards(AdvancementRewards.Builder.experience(50))
            .addCriterion("overoverkill", PlayerHurtEntityTrigger.TriggerInstance.playerHurtEntity(
                DamagePredicate.Builder.damageInstance()
                    .dealtDamage(MinMaxBounds.Doubles.atLeast(100.0))
                    .type(DamageSourcePredicate.Builder.damageType()
                        .tag(TagPredicate.is(ModDamageTypeTags.IS_PLAYER_ATTACK))
                        .direct(EntityPredicate.Builder.entity()
                            .of(EntityType.PLAYER)
                            .equipment(EntityEquipmentPredicate.Builder.equipment()
                                .mainhand(ItemPredicate.Builder.item()
                                    .of(ModItems.MACE.get())
                                    .build()
                                ).build()
                            )
                        )
                    )
                )
            )
            .save(writer, "adventure/overoverkill");
        
        Advancement.Builder.advancement()
            .parent(adventure)
            .display(
                ModBlocks.CREAKING_HEART.get(),
                Component.translatable("advancements.adventure.heart_transplanter.title"),
                Component.translatable("advancements.adventure.heart_transplanter.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .requirements(RequirementsStrategy.OR)
            .addCriterion(
                "place_creaking_heart_dormant",
                placedBlockWithProperties(ModBlocks.CREAKING_HEART.get(), ModBlockStateProperties.CREAKING_HEART_STATE, CreakingHeartState.DORMANT)
            )
            .addCriterion(
                "place_creaking_heart_awake",
                placedBlockWithProperties(ModBlocks.CREAKING_HEART.get(), ModBlockStateProperties.CREAKING_HEART_STATE, CreakingHeartState.AWAKE)
            )
            .addCriterion(
                "place_pale_oak_log", placedBlockActivatesCreakingHeart(ModBlockTags.PALE_OAK_LOGS)
            )
            .save(writer, "adventure/heart_transplanter");
        
        Advancement killAMob = Advancement.Builder.advancement().build(new ResourceLocation("adventure/kill_a_mob"));
        Advancement.Builder.advancement()
            .parent(killAMob)
            .display(
                ModItems.IRON_SPEAR.get(),
                Component.translatable("advancements.adventure.spear_many_mobs.title"),
                Component.translatable("advancements.adventure.spear_many_mobs.description"),
                null,
                FrameType.GOAL,
                true,
                true,
                false
            )
            .addCriterion("spear_many_mobs", SpearMobsTrigger.TriggerInstance.spearMobs(5))
            .save(writer, "adventure/spear_many_mobs");
        
        Advancement.Builder.advancement()
            .parent(killAMob)
            .display(
                ModItems.ICE_BALL.get(),
                Component.translatable("advancements.adventure.what_goes_around_comes_around.title"),
                Component.translatable("advancements.adventure.what_goes_around_comes_around.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("kill_frostbite_with_iceball", KilledTrigger.TriggerInstance.playerKilledEntity(
                EntityPredicate.Builder.entity()
                    .of(ModEntityTypes.FROSTBITE.get()),
                DamageSourcePredicate.Builder.damageType()
                    .tag(TagPredicate.is(DamageTypeTags.IS_PROJECTILE))
                    .direct(EntityPredicate.Builder.entity().of(ModEntityTypes.ICE_BALL.get()))
            ))
            .save(writer, "adventure/what_goes_around_comes_around");

        // Husbandry advancements
        Advancement husbandry = Advancement.Builder.advancement().build(new ResourceLocation("husbandry/root"));

        Advancement tameAnAnimal = Advancement.Builder.advancement().build(new ResourceLocation("husbandry/tame_an_animal"));

        addWolfVariants(Advancement.Builder.advancement())
            .parent(tameAnAnimal)
            .display(
                Items.BONE,
                Component.translatable("advancements.husbandry.whole_pack.title"),
                Component.translatable("advancements.husbandry.whole_pack.description"),
                null,
                FrameType.CHALLENGE,
                true,
                true,
                false
            )
            .rewards(AdvancementRewards.Builder.experience(50))
            .save(writer, "husbandry/whole_pack");

        Advancement.Builder.advancement()
            .parent(tameAnAnimal)
            .display(
                Items.SHEARS,
                Component.translatable("advancements.husbandry.remove_wolf_armor.title"),
                Component.translatable("advancements.husbandry.remove_wolf_armor.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("remove_wolf_armor", PlayerShearedEquipmentTrigger.TriggerInstance.equipmentSheared(
                ItemPredicate.Builder.item().of(ModItems.WOLF_ARMOR.get()),
                EntityPredicate.wrap(EntityPredicate.Builder.entity().of(EntityType.WOLF).build())
            ))
            .save(writer, "husbandry/remove_wolf_armor");

        Advancement.Builder.advancement()
            .parent(tameAnAnimal)
            .display(
                ModItems.WOLF_ARMOR.get(),
                Component.translatable("advancements.husbandry.repair_wolf_armor.title"),
                Component.translatable("advancements.husbandry.repair_wolf_armor.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("repair_wolf_armor", PlayerInteractTrigger.TriggerInstance.itemUsedOnEntity(
                ItemPredicate.Builder.item().of(ModItems.ARMADILLO_SCUTE.get()),
                EntityPredicate.wrap(EntityPredicate.Builder.entity()
                    .of(EntityType.WOLF)
                    .equipment(EntityEquipmentPredicate.Builder.equipment()
                        .chest(ItemPredicate.Builder.item()
                            .of(ModItems.WOLF_ARMOR.get())
                            .hasNbt(getNbt(tag -> tag.putInt("Damage", 0)))
                            .build()
                        ).build()
                    ).build()
                )
            ))
            .save(writer, "husbandry/repair_wolf_armor");

        Advancement.Builder.advancement()
            .parent(husbandry)
            .display(
                ModBlocks.DRIED_GHAST.get(),
                Component.translatable("advancements.husbandry.place_dried_ghast_in_water.title"),
                Component.translatable("advancements.husbandry.place_dried_ghast_in_water.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .addCriterion("place_dried_ghast_on_water",
                placedBlockWithProperties(ModBlocks.DRIED_GHAST.get(), BlockStateProperties.WATERLOGGED, String.valueOf(true))
            )
            .save(writer, "husbandry/place_dried_ghast_in_water");

        Advancement.Builder.advancement()
            .parent(husbandry)
            .display(
                Items.TNT,
                Component.translatable("advancements.husbandry.uh_oh.title"),
                Component.translatable("advancements.husbandry.uh_oh.description"),
                null,
                FrameType.TASK,
                true,
                true,
                false
            )
            .requirements(RequirementsStrategy.OR)
            .addCriterion("pick_up_dropped_tnt", PickedUpItemTrigger.TriggerInstance.thrownItemPickedUpByEntity(
                ContextAwarePredicate.ANY,
                ItemPredicate.Builder.item()
                    .of(ModItemTags.SULFUR_CUBE_ARCHETYPE_EXPLOSIVE)
                    .build(),
                EntityPredicate.wrap(EntityPredicate.Builder.entity()
                    .of(ModEntityTypes.SULFUR_CUBE.get())
                    .flags(EntityFlagsPredicate.Builder.flags().setIsBaby(false).build())
                    .build()
                )
            ))
            .addCriterion("give_tnt_directly", PlayerInteractTrigger.TriggerInstance.itemUsedOnEntity(
                ContextAwarePredicate.ANY,
                ItemPredicate.Builder.item()
                    .of(ModItemTags.SULFUR_CUBE_ARCHETYPE_EXPLOSIVE),
                EntityPredicate.wrap(EntityPredicate.Builder.entity()
                    .of(ModEntityTypes.SULFUR_CUBE.get())
                    .flags(EntityFlagsPredicate.Builder.flags().setIsBaby(false).build())
                    .build()
                )
            ))
            .save(writer, "husbandry/uh_oh");
    }

    private static CompoundTag getNbt(Consumer<CompoundTag> consumer) {
        CompoundTag tag = new CompoundTag();
        consumer.accept(tag);
        return tag;
    }

    private static Advancement.Builder addWolfVariants(Advancement.Builder builder) {
        WolfVariants.REGISTRIES.entries().entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                ResourceLocation key = entry.getKey();
                CompoundTag nbt = getNbt(tag -> tag.putString("variant", key.toString()));
                builder.addCriterion(key.toString(), TameAnimalTrigger.TriggerInstance.tamedAnimal(
                    EntityPredicate.Builder.entity()
                        .of(EntityType.WOLF)
                        .nbt(new NbtPredicate(nbt)).build()
                ));
        });
        return builder;
    }

    private ItemUsedOnLocationTrigger.TriggerInstance placedBlockActivatesCreakingHeart(TagKey<Block> block) {
        LootItemCondition.Builder[] conditions = Stream.of(Direction.values()).map(direction -> {
            StatePropertiesPredicate.Builder creakingHeartProperties = StatePropertiesPredicate.Builder.properties().hasProperty(CreakingHeartBlock.AXIS, direction.getAxis());
            BlockPredicate.Builder placedPaleOakLogBlock = BlockPredicate.Builder.block().of(block).setProperties(creakingHeartProperties.build());
            Vec3i blockOffset = direction.getNormal();
            LootItemCondition.Builder placedPaleOakLogTest = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(placedPaleOakLogBlock.build()));
            LootItemCondition.Builder creakingHeartBlockTest = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(BlockPredicate.Builder.block().of(ModBlocks.CREAKING_HEART.get()).setProperties(creakingHeartProperties.build()).build()), new BlockPos(blockOffset));
            LootItemCondition.Builder existingPaleOakLogTest = LocationCheck.checkLocation(LocationPredicate.Builder.location().setBlock(placedPaleOakLogBlock.build()), new BlockPos(blockOffset.multiply(2)));
            return AllOfCondition.allOf(placedPaleOakLogTest, creakingHeartBlockTest, existingPaleOakLogTest);
        }).toArray(LootItemCondition.Builder[]::new);
        return ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(AnyOfCondition.anyOf(conditions));
    }

    private static <T extends Comparable<T>> ItemUsedOnLocationTrigger.TriggerInstance placedBlockWithProperties(Block block, Property<T> property, String value) {
        StatePropertiesPredicate.Builder builder = StatePropertiesPredicate.Builder.properties().hasProperty(property, value);
        ContextAwarePredicate location = ContextAwarePredicate.create(new LootItemBlockStatePropertyCondition.Builder(block).setProperties(builder).build());
        return new ItemUsedOnLocationTrigger.TriggerInstance(CriteriaTriggers.PLACED_BLOCK.getId(), ContextAwarePredicate.ANY, location);
    }

    private static <T extends Comparable<T> & StringRepresentable> ItemUsedOnLocationTrigger.TriggerInstance placedBlockWithProperties(Block block, Property<T> property, T value) {
        return placedBlockWithProperties(block, property, value.getSerializedName());
    }
}