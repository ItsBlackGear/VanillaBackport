package com.blackgear.vanillabackport.common.level.block_entities.trial_spawner;

import com.blackgear.platform.core.BuiltInCoreRegistry;
import com.blackgear.platform.core.api.RegistryKey;
import com.blackgear.vanillabackport.common.api.extensions.entity.EquipmentSpawnData;
import com.blackgear.vanillabackport.common.level.entities.EquipmentTable;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.data.ModBuiltInLootTables;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.SpawnData;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Consumer;

public class TrialSpawnerConfigs {
    public static final BuiltInCoreRegistry<TrialSpawnerConfig> REGISTRIES = BuiltInCoreRegistry.create(new ResourceLocation("trial_spawner"), VanillaBackport.NAMESPACE);
    
    private static final Keys TRIAL_CHAMBER_BREEZE = register("trial_chamber/breeze",
        TrialSpawnerConfig.builder()
            .simultaneousMobs(1.0F)
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20)
            .totalMobs(2.0F)
            .totalMobsAddedPerPlayer(1.0F)
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BLAZE)))
//            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BREEZE)))
            .build(),
        TrialSpawnerConfig.builder()
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20)
            .totalMobs(4.0F)
            .totalMobsAddedPerPlayer(1.0F)
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BLAZE)))
//            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BREEZE)))
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_MELEE_HUSK = register("trial_chamber/melee/husk",
        trialChamberBase()
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.HUSK)))
            .build(),
        trialChamberBase()
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.HUSK, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_MELEE)))
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_MELEE_SPIDER = register("trial_chamber/melee/spider",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SPIDER))).build(),
        trialChamberMeleeOminous()
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SPIDER)))
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_MELEE_ZOMBIE = register("trial_chamber/melee/zombie",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.ZOMBIE))).build(),
        trialChamberBase()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.ZOMBIE, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_MELEE)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_RANGED_POISON_SKELETON = register("trial_chamber/ranged/poison_skeleton",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SKELETON))).build(),
//        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BOGGED))).build(),
        trialChamberBase()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.SKELETON, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
//            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.BOGGED, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_RANGED_SKELETON = register("trial_chamber/ranged/skeleton",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SKELETON))).build(),
        trialChamberBase()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.SKELETON, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_RANGED_STRAY = register("trial_chamber/ranged/stray",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.STRAY))).build(),
        trialChamberBase()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.STRAY, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SLOW_RANGED_POISON_SKELETON = register("trial_chamber/slow_ranged/poison_skeleton",
        trialChamberSlowRanged().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SKELETON))).build(),
//        trialChamberSlowRanged().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.BOGGED))).build(),
        trialChamberSlowRanged()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.SKELETON, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
//            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.BOGGED, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SLOW_RANGED_SKELETON = register("trial_chamber/slow_ranged/skeleton",
        trialChamberSlowRanged().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SKELETON))).build(),
        trialChamberSlowRanged()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.SKELETON, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SLOW_RANGED_STRAY = register("trial_chamber/slow_ranged/stray",
        trialChamberSlowRanged().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.STRAY))).build(),
        trialChamberSlowRanged()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnDataWithEquipment(EntityType.STRAY, ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_RANGED)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SMALL_MELEE_BABY_ZOMBIE = register("trial_chamber/small_melee/baby_zombie",
        TrialSpawnerConfig.builder()
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20)
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(customSpawnDataWithEquipment(EntityType.ZOMBIE, tag -> tag.putBoolean("IsBaby", true), null)))
            .build(),
        TrialSpawnerConfig.builder()
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20)
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(
                SimpleWeightedRandomList.single(customSpawnDataWithEquipment(EntityType.ZOMBIE, tag -> tag.putBoolean("IsBaby", true), ModBuiltInLootTables.EQUIPMENT_TRIAL_CHAMBER_MELEE))
            )
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SMALL_MELEE_CAVE_SPIDER = register("trial_chamber/small_melee/cave_spider",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.CAVE_SPIDER))).build(),
        trialChamberMeleeOminous()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.CAVE_SPIDER)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SMALL_MELEE_SILVERFISH = register("trial_chamber/small_melee/silverfish",
        trialChamberBase().spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SILVERFISH))).build(),
        trialChamberMeleeOminous()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(SimpleWeightedRandomList.single(spawnData(EntityType.SILVERFISH)))
            .build()
    );
    
    private static final Keys TRIAL_CHAMBER_SMALL_MELEE_SLIME = register("trial_chamber/small_melee/slime",
        trialChamberBase()
            .spawnPotentialsDefinition(
                SimpleWeightedRandomList.<SpawnData>builder()
                    .add(customSpawnData(EntityType.SLIME, tag -> tag.putByte("Size", (byte)1)), 3)
                    .add(customSpawnData(EntityType.SLIME, tag -> tag.putByte("Size", (byte)2)), 1)
                    .build()
            )
            .build(),
        trialChamberMeleeOminous()
            .lootTablesToEject(
                SimpleWeightedRandomList.<ResourceLocation>builder()
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_KEY, 3)
                    .add(ModBuiltInLootTables.SPAWNER_OMINOUS_TRIAL_CHAMBER_CONSUMABLES, 7)
                    .build()
            )
            .spawnPotentialsDefinition(
                SimpleWeightedRandomList.<SpawnData>builder()
                    .add(customSpawnData(EntityType.SLIME, tag -> tag.putByte("Size", (byte)1)), 3)
                    .add(customSpawnData(EntityType.SLIME, tag -> tag.putByte("Size", (byte)2)), 1)
                    .build()
            )
            .build()
    );
    
    private static <T extends Entity> SpawnData spawnData(EntityType<T> type) {
        return customSpawnDataWithEquipment(type, tag -> {}, null);
    }
    
    private static <T extends Entity> SpawnData customSpawnData(EntityType<T> type, Consumer<CompoundTag> tagModifier) {
        return customSpawnDataWithEquipment(type, tagModifier, null);
    }
    
    private static <T extends Entity> SpawnData spawnDataWithEquipment(EntityType<T> type, ResourceLocation equipmentLootTable) {
        return customSpawnDataWithEquipment(type, tag -> {}, equipmentLootTable);
    }
    
    private static <T extends Entity> SpawnData customSpawnDataWithEquipment(EntityType<T> type, Consumer<CompoundTag> tagModifier, @Nullable ResourceLocation equipmentLootTable) {
        CompoundTag tag = new CompoundTag();
        tag.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(type).toString());
        tagModifier.accept(tag);
        Optional<EquipmentTable> table = Optional.ofNullable(equipmentLootTable).map(loot -> new EquipmentTable(loot, 0.0F));
        SpawnData data = new SpawnData(tag, Optional.empty());
        ((EquipmentSpawnData) (Object) data).vb$setEquipment(table);
        return data;
    }

    private static Keys register(String id, TrialSpawnerConfig normalConfig, TrialSpawnerConfig ominousConfig) {
        Keys keys = Keys.of(id);
        REGISTRIES.registerKey(keys.normal.location().getPath(), normalConfig);
        REGISTRIES.registerKey(keys.ominous.location().getPath(), ominousConfig);
        return keys;
    }
    
    private static TrialSpawnerConfig.Builder trialChamberMeleeOminous() {
        return TrialSpawnerConfig.builder()
            .simultaneousMobs(4.0F)
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20)
            .totalMobs(12.0F);
    }
    
    private static TrialSpawnerConfig.Builder trialChamberSlowRanged() {
        return TrialSpawnerConfig.builder()
            .simultaneousMobs(4.0F)
            .simultaneousMobsAddedPerPlayer(2.0F)
            .ticksBetweenSpawn(160);
    }
    
    private static TrialSpawnerConfig.Builder trialChamberBase() {
        return TrialSpawnerConfig.builder()
            .simultaneousMobs(3.0F)
            .simultaneousMobsAddedPerPlayer(0.5F)
            .ticksBetweenSpawn(20);
    }
    
    private record Keys(RegistryKey<TrialSpawnerConfig> normal, RegistryKey<TrialSpawnerConfig> ominous) {
        public static Keys of(String id) {
            return new Keys(RegistryKey.of(new ResourceLocation(id + "/normal")), RegistryKey.of(new ResourceLocation(id + "/ominous")));
        }
    }
}