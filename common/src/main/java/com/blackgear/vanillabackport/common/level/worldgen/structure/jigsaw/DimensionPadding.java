package com.blackgear.vanillabackport.common.level.worldgen.structure.jigsaw;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;

import java.util.function.Function;

public record DimensionPadding(int bottom, int top) {
	private static final Codec<DimensionPadding> RECORD_CODEC = RecordCodecBuilder.create(instance -> instance.group(
		ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("bottom", 0).forGetter(r -> r.bottom),
		ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("top", 0).forGetter(r -> r.top)
	).apply(instance, DimensionPadding::new));
	public static final Codec<DimensionPadding> CODEC = Codec.either(ExtraCodecs.NON_NEGATIVE_INT, RECORD_CODEC)
		.xmap(
			either -> either.map(DimensionPadding::new, Function.identity()),
			padding -> padding.hasEqualTopAndBottom() ? Either.left(padding.bottom) : Either.right(padding)
		);
	
	public static final DimensionPadding ZERO = new DimensionPadding(0);

	public DimensionPadding(int value) {
		this(value, value);
	}

	public boolean hasEqualTopAndBottom() {
		return this.top == this.bottom;
	}
}
