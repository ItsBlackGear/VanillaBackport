package com.blackgear.vanillabackport.client.api.modules.mob_rendering;

import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.BabyMobRenderer;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.DynamicEntityRenderer;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.EntityTextures;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.SimpleDynamicRenderer;
import com.blackgear.vanillabackport.client.api.modules.tiny_takeover.renderers.*;
import com.blackgear.vanillabackport.client.level.model.entity.BatModel;
import com.blackgear.vanillabackport.client.level.model.entity.baby.*;
import com.blackgear.vanillabackport.client.registries.ModModelLayers;
import com.blackgear.vanillabackport.common.registries.entities.ModEntityTypes;
import com.blackgear.vanillabackport.core.VanillaBackport;
import com.blackgear.vanillabackport.core.mixin.access.RenderLayerAccessor;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HorseModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import org.jetbrains.annotations.Nullable;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;

@SuppressWarnings({"unchecked", "rawtypes"})
@Environment(EnvType.CLIENT)
public class DynamicEntityRenderers {
    private static final Map<EntityType<?>, Function<EntityRendererProvider.Context, DynamicEntityRenderer<?, ?>>> FACTORIES = new IdentityHashMap<>();
    private static final Map<EntityType<?>, BooleanSupplier> CONDITIONS = new IdentityHashMap<>();
    
    public static <T extends LivingEntity, M extends EntityModel<T>> void register(EntityType<T> type, Function<EntityRendererProvider.Context, DynamicEntityRenderer<T, M>> factory) {
        FACTORIES.put(type, (Function) factory);
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> void register(EntityType<T> type, Function<EntityRendererProvider.Context, DynamicEntityRenderer<T, M>> factory, BooleanSupplier condition) {
        register(type, factory);
        CONDITIONS.put(type, condition);
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> @Nullable DynamicEntityRenderer<T, M> create(EntityType<T> type, EntityRendererProvider.Context context) {
        BooleanSupplier enabled = CONDITIONS.get(type);
        if (enabled == null || enabled.getAsBoolean()) {
            Function<EntityRendererProvider.Context, DynamicEntityRenderer<?, ?>> factory = FACTORIES.get(type);
            return factory != null ? (DynamicEntityRenderer<T, M>) factory.apply(context) : null;
        }
        return null;
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> @Nullable DynamicEntityRenderer<T, M> get(RenderLayer<T, M> layer) {
        RenderLayerParent<T, M> renderer = ((RenderLayerAccessor<T, M>) layer).getRenderer();
        return renderer instanceof RendererAccess<?, ?> access ? (DynamicEntityRenderer<T, M>) access.vb$getDynamicRenderer() : null;
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> @Nullable Skin<M> resolve(RenderLayer<T, M> layer, T entity) {
        DynamicEntityRenderer<T, M> renderer = get(layer);
        return renderer != null ? renderer.resolve(entity) : null;
    }
    
    public static <T extends LivingEntity, M extends EntityModel<T>> boolean hasDynamicModel(RenderLayer<T, M> layer, T entity) {
        Skin<M> skin = resolve(layer, entity);
        return skin != null && skin.model() != null;
    }
    
    public static <R extends LivingEntityRenderer<?, ?>, L> void append(LivingEntityRenderer<?, ?> renderer, Class<R> clazz, RenderConditions condition, Function<R, L> factory, Consumer<L> appender) {
        if (clazz.isInstance(renderer) && condition.apply()) {
            appender.accept(factory.apply(clazz.cast(renderer)));
        }
    }
    
    public static <R extends LivingEntityRenderer<?, ?>, L> void append(LivingEntityRenderer<?, ?> renderer, Class<R> clazz, Function<R, L> factory, Consumer<L> appender) {
        append(renderer, clazz, RenderConditions.DEFAULT, factory, appender);
    }
    
    public static void bootstrap() {
        register(ModEntityTypes.ARMADILLO.get(), ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyArmadillos::get,
            EntityTextures.ARMADILLO_BABY,
            new BabyArmadilloModel(ctx.bakeLayer(ModModelLayers.ARMADILLO_BABY))
        ));
        
        register(EntityType.BAT, ctx -> SimpleDynamicRenderer.when(
            RenderConditions.BATS,
            bat -> Skin.<EntityModel<Bat>>builder()
                .texture(EntityTextures.BAT)
                .model(new BatModel(ctx.bakeLayer(ModModelLayers.BAT)))
                .suppressScale()
                .build()
        ));
        
        register(EntityType.AXOLOTL, DynamicAxolotlRenderer::new);
        
        register(EntityType.BEE, ctx -> new BabyMobRenderer<>(
            new BabyBeeModel<>(ctx.bakeLayer(ModModelLayers.BEE_BABY)),
            bee -> {
                if (!VanillaBackport.CLIENT_CONFIG.babyBees.get()) return null;
                return bee.isAngry()
                    ? (bee.hasNectar() ? EntityTextures.BEE_ANGRY_NECTAR_BABY : EntityTextures.BEE_ANGRY_BABY)
                    : (bee.hasNectar() ? EntityTextures.BEE_NECTAR_BABY : EntityTextures.BEE_NORMAL_BABY);
            }
        ));
        
        register(EntityType.CAMEL, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyCamels::get,
            EntityTextures.CAMEL_BABY,
            new BabyCamelModel<>(ctx.bakeLayer(ModModelLayers.CAMEL_BABY))
        ));
        
        register(EntityType.CAT, DynamicCatRenderer::new);
        register(EntityType.CHICKEN, DynamicChickenRenderer::new);
        register(EntityType.COW, DynamicCowRenderer::new);
        
        register(EntityType.DROWNED, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyZombies::get,
            EntityTextures.DROWNED_BABY,
            new BabyDrownedModel<>(ctx.bakeLayer(ModModelLayers.DROWNED_BABY))
        ));
        
        register(EntityType.DONKEY, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyDonkeys::get,
            EntityTextures.DONKEY_BABY,
            new BabyDonkeyModel<>(ctx.bakeLayer(ModModelLayers.DONKEY_BABY))
        ));
        
        register(EntityType.DOLPHIN, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyDolphins::get,
            EntityTextures.DOLPHIN_BABY,
            new BabyDolphinModel<>(ctx.bakeLayer(ModModelLayers.DOLPHIN_BABY))
        ));
        
        register(EntityType.FOX, DynamicFoxRenderer::new);
        
        register(EntityType.FROG, ctx -> new DynamicFrogRenderer());
        
        register(ModEntityTypes.FROSTBITE.get(), ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyZombies::get,
            EntityTextures.FROSTBITE_BABY,
            new BabyZombieModel<>(ctx.bakeLayer(ModModelLayers.FROSTBITE_BABY))
        ));
        
        register(EntityType.GOAT, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyGoats::get,
            EntityTextures.GOAT_BABY,
            new BabyGoatModel<>(ctx.bakeLayer(ModModelLayers.GOAT_BABY))
        ));
        
        register(EntityType.GLOW_SQUID, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babySquids::get,
            EntityTextures.GLOW_SQUID_BABY,
            new BabySquidModel<>(ctx.bakeLayer(ModModelLayers.GLOW_SQUID_BABY))
        ));
        
        register(EntityType.HOGLIN, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyHoglins::get,
            EntityTextures.HOGLIN_BABY,
            new BabyHoglinModel<>(ctx.bakeLayer(ModModelLayers.HOGLIN_BABY))
        ));
        
        register(EntityType.HORSE, DynamicHorseRenderer::new);
        
        register(EntityType.HUSK, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyZombies::get,
            EntityTextures.HUSK_BABY,
            new BabyZombieModel<>(ctx.bakeLayer(ModModelLayers.HUSK_BABY))
        ));
        
        register(EntityType.LLAMA, DynamicLlamaRenderer::new);
        register(EntityType.MOOSHROOM, DynamicMushroomCowRenderer::new);
        
        register(EntityType.MULE, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyDonkeys::get,
            EntityTextures.MULE_BABY,
            new BabyDonkeyModel<>(ctx.bakeLayer(ModModelLayers.MULE_BABY))
        ));
        
        register(EntityType.OCELOT, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyOcelots::get,
            EntityTextures.OCELOT_BABY,
            new BabyOcelotModel<>(ctx.bakeLayer(ModModelLayers.OCELOT_BABY))
        ));
        
        register(EntityType.PANDA, DynamicPandaRenderer::new);
        register(EntityType.PIG, DynamicPigRenderer::new);
        
        register(EntityType.PIGLIN, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyPiglins::get,
            EntityTextures.PIGLIN_BABY,
            new BabyPiglinModel<>(ctx.bakeLayer(ModModelLayers.PIGLIN_BABY))
        ));
        
        register(EntityType.POLAR_BEAR, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyPolarBears::get,
            EntityTextures.POLAR_BEAR_BABY,
            new BabyPolarBearModel<>(ctx.bakeLayer(ModModelLayers.POLAR_BEAR_BABY))
        ));
        
        register(EntityType.RABBIT, DynamicRabbitRenderer::new);
        
        register(EntityType.SHEEP, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babySheep::get,
            EntityTextures.SHEEP_BABY,
            new BabySheepModel<>(ctx.bakeLayer(ModModelLayers.SHEEP_BABY))
        ));
        
        register(EntityType.SKELETON_HORSE, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyHorses::get,
            EntityTextures.SKELETON_HORSE_BABY,
            new BabyHorseModel<>(ctx.bakeLayer(ModModelLayers.SKELETON_HORSE_BABY))
        ));
        
        register(EntityType.SNIFFER, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babySniffer::get,
            EntityTextures.SNIFFLET,
            new SniffletModel<>(ctx.bakeLayer(ModModelLayers.SNIFFLET))
        ));
        
        register(EntityType.SQUID, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babySquids::get,
            EntityTextures.SQUID_BABY,
            new BabySquidModel<>(ctx.bakeLayer(ModModelLayers.SQUID_BABY))
        ));
        
        register(EntityType.STRIDER, ctx -> new BabyMobRenderer<>(
            new BabyStriderModel<>(ctx.bakeLayer(ModModelLayers.STRIDER_BABY)),
            strider -> VanillaBackport.CLIENT_CONFIG.babyStrider.get()
                ? (strider.isSuffocating() ? EntityTextures.STRIDER_COLD_BABY : EntityTextures.STRIDER_BABY)
                : null
        ));
        
        register(EntityType.TRADER_LLAMA, DynamicLlamaRenderer::new);
        
        register(EntityType.TURTLE, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyTurtles::get,
            EntityTextures.TURTLE_BABY,
            new BabyTurtleModel<>(ctx.bakeLayer(ModModelLayers.TURTLE_BABY))
        ));
        
        register(EntityType.VILLAGER, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyVillagers::get,
            EntityTextures.VILLAGER_BABY,
            new BabyVillagerModel<>(ctx.bakeLayer(ModModelLayers.VILLAGER_BABY))
        ));
        
        register(EntityType.WOLF, DynamicWolfRenderer::new);
        
        register(EntityType.ZOGLIN, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyHoglins::get,
            EntityTextures.ZOGLIN_BABY,
            new BabyHoglinModel<>(ctx.bakeLayer(ModModelLayers.ZOGLIN_BABY))
        ));
        
        register(EntityType.ZOMBIE, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyZombies::get,
            EntityTextures.ZOMBIE_BABY,
            new BabyZombieModel<>(ctx.bakeLayer(ModModelLayers.ZOMBIE_BABY))
        ));
        
        register(EntityType.ZOMBIE_HORSE, ctx -> SimpleDynamicRenderer.adultAndBaby(
            RenderConditions.ZOMBIE_HORSE,
            Skin.<HorseModel<ZombieHorse>>builder()
                .texture(EntityTextures.ZOMBIE_HORSE)
                .build(),
            VanillaBackport.CLIENT_CONFIG.babyHorses::get,
            Skin.<HorseModel<ZombieHorse>>builder()
                .texture(EntityTextures.ZOMBIE_HORSE_BABY)
                .model(new BabyHorseModel<>(ctx.bakeLayer(ModModelLayers.ZOMBIE_HORSE_BABY)))
                .suppressYouth()
                .build()
        ));
        
        register(EntityType.ZOMBIE_VILLAGER, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyVillagers::get,
            EntityTextures.ZOMBIE_VILLAGER_BABY,
            new BabyZombieVillagerModel<>(ctx.bakeLayer(ModModelLayers.ZOMBIE_VILLAGER_BABY))
        ));
        
        register(EntityType.ZOMBIFIED_PIGLIN, ctx -> SimpleDynamicRenderer.baby(
            VanillaBackport.CLIENT_CONFIG.babyPiglins::get,
            EntityTextures.ZOMBIFIED_PIGLIN_BABY,
            new BabyZombifiedPiglinModel<>(ctx.bakeLayer(ModModelLayers.ZOMBIFIED_PIGLIN_BABY))
        ));
    }
}