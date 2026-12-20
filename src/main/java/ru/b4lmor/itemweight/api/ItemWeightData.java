package ru.b4lmor.itemweight.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/** Value stored in the item_weight data map: weight of one item. Accepts {"weight": x} or a plain number. */
public record ItemWeightData(double weight) {
    private static final Codec<Double> NON_NEGATIVE = Codec.doubleRange(0.0, Double.MAX_VALUE);

    private static final Codec<ItemWeightData> OBJECT = RecordCodecBuilder.create(i -> i.group(
            NON_NEGATIVE.fieldOf("weight").forGetter(ItemWeightData::weight)
    ).apply(i, ItemWeightData::new));

    private static final Codec<ItemWeightData> NUMBER = NON_NEGATIVE.xmap(ItemWeightData::new, ItemWeightData::weight);

    public static final Codec<ItemWeightData> CODEC = Codec.withAlternative(OBJECT, NUMBER);
}
