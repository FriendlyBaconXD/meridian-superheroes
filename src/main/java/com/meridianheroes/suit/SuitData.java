package com.meridianheroes.suit;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

/**
 * Data-driven definition of a suit, loaded from data/&lt;namespace&gt;/suits/*.json.
 * This is the mod's equivalent of a hero pack entry.
 */
public record SuitData(int tier, float maxSurge, List<String> powers) {
    public static final Codec<SuitData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.intRange(0, 10).fieldOf("tier").forGetter(SuitData::tier),
            Codec.FLOAT.optionalFieldOf("max_surge", 100.0f).forGetter(SuitData::maxSurge),
            Codec.STRING.listOf().fieldOf("powers").forGetter(SuitData::powers)
    ).apply(instance, SuitData::new));
}
