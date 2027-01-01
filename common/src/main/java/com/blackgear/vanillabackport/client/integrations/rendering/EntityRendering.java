package com.blackgear.vanillabackport.client.integrations.rendering;

import com.blackgear.platform.client.event.rendering.LivingEntityRendererCallback.LayerAppender;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.DynamicEntityRenderers;
import com.blackgear.vanillabackport.client.api.modules.mob_rendering.RenderConditions;
import com.blackgear.vanillabackport.client.level.layer.SheepWoolUndercoatLayer;
import com.blackgear.vanillabackport.client.level.layer.UndeadHorseArmorLayer;
import com.blackgear.vanillabackport.client.level.layer.WolfArmorLayer;
import com.blackgear.vanillabackport.client.level.model.entity.*;
import com.blackgear.vanillabackport.client.level.model.entity.BabySheepModel;
import com.blackgear.vanillabackport.client.level.model.entity.BatModel;
import com.blackgear.vanillabackport.client.level.model.entity.baby.*;
import com.blackgear.vanillabackport.client.level.model.entity.chicken.ColdChickenModel;
import com.blackgear.vanillabackport.client.level.model.entity.cow.ColdCowModel;
import com.blackgear.vanillabackport.client.level.model.entity.cow.WarmCowModel;
import com.blackgear.vanillabackport.client.level.model.entity.happy_ghast.HappyGhastHarnessModel;
import com.blackgear.vanillabackport.client.level.model.entity.happy_ghast.HappyGhastModel;
import com.blackgear.vanillabackport.client.level.model.entity.mob.FrostbiteRenderer;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.NautilusModel;
import com.blackgear.vanillabackport.client.level.model.entity.nautilus.ZombieNautilusCoralModel;
import com.blackgear.vanillabackport.client.level.model.entity.pig.ColdPigModel;
import com.blackgear.vanillabackport.client.level.model.entity.sulfur_cube.SmallSulfurCubeModel;
import com.blackgear.vanillabackport.client.level.model.entity.sulfur_cube.SulfurCubeModel;
import com.blackgear.vanillabackport.client.level.model.entity.wolf.WolfArmorModel;
import com.blackgear.vanillabackport.client.level.model.object.CushionModel;
import com.blackgear.vanillabackport.client.level.model.object.WindChargeModel;
import com.blackgear.vanillabackport.client.level.renderer.entity.OminousItemSpawnerRenderer;
import com.blackgear.vanillabackport.client.level.renderer.entity.WindChargeRenderer;
import com.blackgear.vanillabackport.client.level.renderer.entity.mob.*;
import com.blackgear.vanillabackport.client.level.renderer.object.CushionRenderer;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import static com.blackgear.platform.client.GameRendering.*;

@Environment(EnvType.CLIENT)
public class EntityRendering {
    public static void modelLayers(ModelLayerEvent event) {
        LayerDefinition outerArmorDefinition = LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(1.0F)), 64, 32);
        LayerDefinition innerArmorDefinition = LayerDefinition.create(HumanoidArmorModel.createBodyLayer(new CubeDeformation(0.5F)), 64, 32);
        
        // Bats & Pots
        event.register(ModModelLayers.BAT, BatModel::createBodyLayer);
        
        // Armored Paws
        event.register(ModModelLayers.ARMADILLO, ArmadilloModel::createBodyLayer);
        event.register(ModModelLayers.WOLF_ARMOR, () -> LayerDefinition.create(WolfArmorModel.createMeshDefinition(new CubeDeformation(0.2F)), 64, 32));
        
        // Tricky Trials
        event.register(ModModelLayers.WIND_CHARGE, WindChargeModel::createBodyLayer);
        event.register(ModModelLayers.BOGGED, BoggedModel::createBodyLayer);
        event.register(ModModelLayers.BOGGED_OUTER_LAYER, () -> LayerDefinition.create(HumanoidModel.createMesh(new CubeDeformation(0.2F), 0.0F), 64, 32));
        event.register(ModModelLayers.BOGGED_INNER_ARMOR, () -> innerArmorDefinition);
        event.register(ModModelLayers.BOGGED_OUTER_ARMOR, () -> outerArmorDefinition);
        event.register(ModModelLayers.BREEZE, () -> BreezeModel.createBodyLayer(32, 32));
        event.register(ModModelLayers.BREEZE_WIND, () -> BreezeModel.createBodyLayer(128, 128));
        
        // The Garden Awakens
        event.register(ModModelLayers.CREAKING, CreakingModel::createBodyLayer);
        event.register(ModModelLayers.CUSTOM_BOAT, BoatModel::createBodyModel);
        event.register(ModModelLayers.CUSTOM_CHEST_BOAT, ChestBoatModel::createBodyModel);
        
        // Spring to Life
        event.register(ModModelLayers.COLD_PIG, ColdPigModel::createBodyLayer);
        event.register(ModModelLayers.COLD_CHICKEN, ColdChickenModel::createBodyLayer);
        event.register(ModModelLayers.COLD_COW, ColdCowModel::createBodyLayer);
        event.register(ModModelLayers.WARM_COW, WarmCowModel::createBodyLayer);
        
        // Chase the Skies
        event.register(ModModelLayers.HAPPY_GHAST, () -> HappyGhastModel.createBodyLayer(CubeDeformation.NONE));
        event.register(ModModelLayers.HAPPY_GHAST_HARNESS, HappyGhastHarnessModel::createHarnessLayer);
        event.register(ModModelLayers.HAPPY_GHAST_ROPES, () -> HappyGhastModel.createBodyLayer(new CubeDeformation(0.2F)));
        
        // Copper Age
        event.register(ModModelLayers.COPPER_GOLEM, CopperGolemModel::createBodyLayer);
        event.register(ModModelLayers.COPPER_GOLEM_RUNNING, CopperGolemModel::createRunningPoseBodyLayer);
        event.register(ModModelLayers.COPPER_GOLEM_SITTING, CopperGolemModel::createSittingPoseBodyLayer);
        event.register(ModModelLayers.COPPER_GOLEM_STAR, CopperGolemModel::createStarPoseBodyLayer);
        
        // Mounts of Mayhem
        event.register(ModModelLayers.PARCHED, ParchedRenderer::createSingleModelDualBodyLayer);
        event.register(ModModelLayers.PARCHED_OUTER_ARMOR, () -> outerArmorDefinition);
        event.register(ModModelLayers.PARCHED_INNER_ARMOR, () -> innerArmorDefinition);
        event.register(ModModelLayers.CAMEL_HUSK, CamelModel::createBodyLayer);
        event.register(ModModelLayers.UNDEAD_HORSE_ARMOR, () -> LayerDefinition.create(HorseModel.createBodyMesh(new CubeDeformation(0.1F)), 64, 64));
        event.register(ModModelLayers.NAUTILUS, NautilusModel::createBodyLayer);
        event.register(ModModelLayers.NAUTILUS_BABY, NautilusModel::createBabyBodyLayer);
        event.register(ModModelLayers.NAUTILUS_SADDLE, NautilusModel::createSaddleLayer);
        event.register(ModModelLayers.NAUTILUS_ARMOR, NautilusModel::createBodyArmorLayer);
        event.register(ModModelLayers.ZOMBIE_NAUTILUS, NautilusModel::createBodyLayer);
        event.register(ModModelLayers.ZOMBIE_NAUTILUS_CORAL, ZombieNautilusCoralModel::createBodyLayer);
        
        // Tiny Takeover
        event.register(ModModelLayers.ARMADILLO_BABY, BabyArmadilloModel::createBodyLayer);
        event.register(ModModelLayers.AXOLOTL_BABY, BabyAxolotlModel::createBodyLayer);
        event.register(ModModelLayers.BEE_BABY, BabyBeeModel::createBodyLayer);
        event.register(ModModelLayers.CAMEL_BABY, BabyCamelModel::createBodyLayer);
        event.register(ModModelLayers.CAT_BABY, BabyCatModel::createBodyLayer);
        event.register(ModModelLayers.CAT_BABY_COLLAR, BabyCatModel::createCollarLayer);
        event.register(ModModelLayers.CHICKEN_BABY, BabyChickenModel::createBodyLayer);
        event.register(ModModelLayers.COW_BABY, BabyCowModel::createBodyLayer);
        event.register(ModModelLayers.COLD_COW_BABY, BabyCowModel::createBodyLayer);
        event.register(ModModelLayers.WARM_COW_BABY, BabyCowModel::createBodyLayer);
        event.register(ModModelLayers.DOLPHIN_BABY, BabyDolphinModel::createBodyLayer);
        event.register(ModModelLayers.DONKEY_BABY, BabyDonkeyModel::createBodyLayer);
        event.register(ModModelLayers.DROWNED_BABY, BabyDrownedModel::createBodyLayer);
        event.register(ModModelLayers.DROWNED_BABY_OUTER_LAYER, () -> BabyDrownedModel.createBodyLayer(new CubeDeformation(0.25F)));
        event.register(ModModelLayers.GOAT_BABY, BabyGoatModel::createBodyLayer);
        event.register(ModModelLayers.HOGLIN_BABY, BabyHoglinModel::createBodyLayer);
        event.register(ModModelLayers.HORSE_BABY, BabyHorseModel::createBodyLayer);
        event.register(ModModelLayers.HUSK_BABY, BabyZombieModel::createBodyLayer);
        event.register(ModModelLayers.FOX_BABY, BabyFoxModel::createBodyLayer);
        event.register(ModModelLayers.FROSTBITE_BABY, BabyZombieModel::createBodyLayer);
        event.register(ModModelLayers.LLAMA_BABY, BabyLlamaModel::createBodyLayer);
        event.register(ModModelLayers.LLAMA_BABY_DECOR, () -> BabyLlamaModel.createDecorLayer(new CubeDeformation(0.2F)));
        event.register(ModModelLayers.MULE_BABY, BabyDonkeyModel::createBodyLayer);
        event.register(ModModelLayers.MUSHROOM_COW_BABY, BabyCowModel::createBodyLayer);
        event.register(ModModelLayers.OCELOT_BABY, BabyOcelotModel::createBodyLayer);
        event.register(ModModelLayers.PANDA_BABY, BabyPandaModel::createBodyLayer);
        event.register(ModModelLayers.POLAR_BEAR_BABY, BabyPolarBearModel::createBodyLayer);
        event.register(ModModelLayers.PIG_BABY, BabyPigModel::createBodyLayer);
        event.register(ModModelLayers.PIGLIN_BABY, BabyPiglinModel::createBodyLayer);
        event.register(ModModelLayers.GLOW_SQUID_BABY, BabySquidModel::createBodyLayer);
        event.register(ModModelLayers.SKELETON_HORSE_BABY, BabyHorseModel::createBodyLayer);
        event.register(ModModelLayers.SHEEP_BABY, BabySheepModel::createBodyLayer);
        event.register(ModModelLayers.SHEEP_BABY_WOOL, BabySheepModel::createBodyLayer);
        event.register(ModModelLayers.SNIFFLET, SniffletModel::createBodyLayer);
        event.register(ModModelLayers.SQUID_BABY, BabySquidModel::createBodyLayer);
        event.register(ModModelLayers.RABBIT_ADULT, AdultRabbitModel::createBodyLayer);
        event.register(ModModelLayers.RABBIT_BABY, BabyRabbitModel::createBodyLayer);
        event.register(ModModelLayers.STRIDER_BABY, BabyStriderModel::createBodyLayer);
        event.register(ModModelLayers.TURTLE_BABY, BabyTurtleModel::createBodyLayer);
        event.register(ModModelLayers.VILLAGER_BABY, BabyVillagerModel::createBodyLayer);
        event.register(ModModelLayers.WOLF_BABY, BabyWolfModel::createBodyLayer);
        event.register(ModModelLayers.ZOGLIN_BABY, BabyHoglinModel::createBodyLayer);
        event.register(ModModelLayers.ZOMBIE_BABY, BabyZombieModel::createBodyLayer);
        event.register(ModModelLayers.ZOMBIE_HORSE_BABY, BabyHorseModel::createBodyLayer);
        event.register(ModModelLayers.ZOMBIE_VILLAGER_BABY, BabyZombieVillagerModel::createBodyLayer);
        event.register(ModModelLayers.ZOMBIFIED_PIGLIN_BABY, BabyPiglinModel::createBodyLayer);
        
        // Chaos Cubed
        event.register(ModModelLayers.SULFUR_CUBE, SulfurCubeModel::createOuterBodyLayer);
        event.register(ModModelLayers.SULFUR_CUBE_INNER, SulfurCubeModel::createInnerBodyLayer);
        event.register(ModModelLayers.SULFUR_CUBE_SMALL, SmallSulfurCubeModel::createOuterBodyLayer);
        event.register(ModModelLayers.SULFUR_CUBE_SMALL_INNER, SmallSulfurCubeModel::createInnerBodyLayer);
        
        // Wilderness Bound
        event.register(ModModelLayers.CUSHION, CushionModel::createBodyLayer);
        
        // Deep Freeze
        event.register(ModModelLayers.FROSTBITE, () -> DrownedModel.createBodyLayer(CubeDeformation.NONE));
        event.register(ModModelLayers.FROSTBITE_OUTER_LAYER, () -> DrownedModel.createBodyLayer(new CubeDeformation(0.25F)));
        event.register(ModModelLayers.FROSTBITE_OUTER_ARMOR, () -> outerArmorDefinition);
        event.register(ModModelLayers.FROSTBITE_INNER_ARMOR, () -> innerArmorDefinition);
    }
    
    public static void renderers(EntityRendererEvent event) {
        event.register(ModEntityTypes.ARMADILLO.get(), ArmadilloRenderer::new);
        
        event.register(ModEntityTypes.WIND_CHARGE.get(), WindChargeRenderer::new);
        event.register(ModEntityTypes.OMINOUS_ITEM_SPAWNER.get(), OminousItemSpawnerRenderer::new);
        event.register(ModEntityTypes.BREEZE_WIND_CHARGE.get(), WindChargeRenderer::new);
        
        event.register(ModEntityTypes.BOGGED.get(), BoggedRenderer::new);
        event.register(ModEntityTypes.BREEZE.get(), BreezeRenderer::new);
        
        event.register(ModEntityTypes.CREAKING.get(), CreakingRenderer::new);
        
        event.register(ModEntityTypes.HAPPY_GHAST.get(), HappyGhastRenderer::new);
        
        event.register(ModEntityTypes.COPPER_GOLEM.get(), CopperGolemRenderer::new);
        event.register(ModEntityTypes.PARCHED.get(), ParchedRenderer::new);
        event.register(ModEntityTypes.CAMEL_HUSK.get(), CamelHuskRenderer::new);
        
        event.register(ModEntityTypes.CUSHION.get(), CushionRenderer::new);
        event.register(ModEntityTypes.NAUTILUS.get(), NautilusRenderer::new);
        event.register(ModEntityTypes.ZOMBIE_NAUTILUS.get(), ZombieNautilusRenderer::new);
        
        event.register(ModEntityTypes.SULFUR_CUBE.get(), SulfurCubeRenderer::new);
        
        event.register(ModEntityTypes.ICE_BALL.get(), ThrownItemRenderer::new);
        event.register(ModEntityTypes.FROSTBITE.get(), FrostbiteRenderer::new);
    }
    
    public static void renderLayers(EntityType<? extends LivingEntity> entity, LivingEntityRenderer<?, ?> renderer, LayerAppender appender, EntityRendererProvider.Context context) {
        DynamicEntityRenderers.append(renderer, WolfRenderer.class, r -> new WolfArmorLayer(r, context.getModelSet()), appender::addLayer);
        DynamicEntityRenderers.append(renderer, SheepRenderer.class, RenderConditions.SHEEP_UNDERCOAT, r -> new SheepWoolUndercoatLayer(r, context.getModelSet()), appender::addLayer);
        DynamicEntityRenderers.append(renderer, UndeadHorseRenderer.class, r -> new UndeadHorseArmorLayer(r, context.getModelSet()), appender::addLayer);
    }
}