package com.blackgear.vanillabackport.core.util.codec;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

public class EquipmentCodecs {
    public static final Codec<EquipmentSlot> CODEC = StringRepresentable.fromEnum(EquipmentParser::values).xmap(EquipmentParser::getSlot, slot -> {
        for (EquipmentParser parser : EquipmentParser.values()) {
            if (parser.getSlot() == slot) return parser;
        }

        throw new IllegalArgumentException("Unknown slot: " + slot);
    });
    public static final List<EquipmentSlot> VALUES = List.of(EquipmentSlot.values());

    private enum EquipmentParser implements StringRepresentable {
        MAINHAND("mainhand", EquipmentSlot.MAINHAND),
        OFFHAND("offhand", EquipmentSlot.OFFHAND),
        FEET("feet", EquipmentSlot.FEET),
        LEGS("legs", EquipmentSlot.LEGS),
        CHEST("chest", EquipmentSlot.CHEST),
        HEAD("head", EquipmentSlot.HEAD);

        private final String name;
        private final EquipmentSlot slot;

        EquipmentParser(String name, EquipmentSlot slot) {
            this.name = name;
            this.slot = slot;
        }

        public EquipmentSlot getSlot() {
            return this.slot;
        }

        @Override
        public String getSerializedName() {
            return this.name;
        }
    }
}