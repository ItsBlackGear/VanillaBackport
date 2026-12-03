package com.blackgear.vanillabackport.common.integrations.worldgen;

import com.blackgear.platform.common.worldgen.placement.BiomePlacement;
import com.blackgear.platform.common.worldgen.placement.Placement;
import com.blackgear.platform.common.worldgen.placement.parameters.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate.Parameter;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

public class BiomePlacementBuilder {
    private static final Parameter FULL = Parameter.span(-1.0F, 1.0F);

    private final BiomePlacement.Event event;
    private final ResourceKey<Biome> biome;
    private final EnumMap<Axis, Parameter> axes = new EnumMap<>(Axis.class);
    private float offset = 0.0F;

    public BiomePlacementBuilder(BiomePlacement.Event event, ResourceKey<Biome> biome) {
        this.event = event;
        this.biome = biome;
        for (Axis axis : Axis.values()) this.axes.put(axis, FULL);
    }

    public BiomePlacementBuilder set(Temperature value) {
        return set(Axis.TEMPERATURE, value.parameter());
    }

    public BiomePlacementBuilder set(Humidity value) {
        return set(Axis.HUMIDITY, value.parameter());
    }

    public BiomePlacementBuilder set(Continentalness value) {
        return set(Axis.CONTINENTALNESS, value.parameter());
    }

    public BiomePlacementBuilder set(Erosion value) {
        return set(Axis.EROSION, value.parameter());
    }

    public BiomePlacementBuilder set(Weirdness value) {
        return set(Axis.WEIRDNESS, value.parameter());
    }

    public BiomePlacementBuilder set(Axis axis, Parameter parameter) {
        this.axes.put(axis, parameter);
        return this;
    }

    public BiomePlacementBuilder setAll(Map<Axis, Parameter> parameters) {
        this.axes.putAll(parameters);
        return this;
    }

    public BiomePlacementBuilder withOffset(float offset) {
        this.offset = offset;
        return this;
    }

    public PlacementScope placement(Placement placement) {
        return new PlacementScope(placement);
    }

    public class PlacementScope {
        private final Placement placement;

        private PlacementScope(Placement placement) {
            this.placement = placement;
        }

        public PlacementScope add(Consumer<RuleBuilder> configurator) {
            RuleBuilder rule = new RuleBuilder(axes);
            configurator.accept(rule);
            rule.emit(event, this.placement, offset, biome);
            return this;
        }

        public PlacementScope add(Parameter continentalness, Parameter... erosions) {
            for (Parameter erosion : erosions) {
                add(rule -> rule.continentalness(continentalness).erosion(erosion));
            }
            return this;
        }
    }

    public static class RuleBuilder {
        private final EnumMap<Axis, Parameter> axes;

        private RuleBuilder(EnumMap<Axis, Parameter> base) {
            this.axes = new EnumMap<>(base);
        }

        public RuleBuilder axis(Axis axis, Parameter parameter) {
            this.axes.put(axis, parameter);
            return this;
        }

        public RuleBuilder temperature(Parameter parameter) {
            return axis(Axis.TEMPERATURE, parameter);
        }

        public RuleBuilder humidity(Parameter parameter) {
            return axis(Axis.HUMIDITY, parameter);
        }

        public RuleBuilder continentalness(Parameter parameter) {
            return axis(Axis.CONTINENTALNESS, parameter);
        }
        
        public RuleBuilder erosion(Parameter parameter) {
            return axis(Axis.EROSION, parameter);
        }

        public RuleBuilder weirdness(Parameter parameter) {
            return axis(Axis.WEIRDNESS, parameter);
        }

        private void emit(BiomePlacement.Event event, Placement placement, float offset, ResourceKey<Biome> biome) {
            event.addSurfaceBiome(
                placement,
                this.axes.get(Axis.TEMPERATURE),
                this.axes.get(Axis.HUMIDITY),
                this.axes.get(Axis.CONTINENTALNESS),
                this.axes.get(Axis.EROSION),
                offset,
                biome
            );
        }
    }
    
    public enum Axis {
        TEMPERATURE,
        HUMIDITY,
        CONTINENTALNESS,
        EROSION,
        WEIRDNESS
    }
}