package com.meridianheroes.suit;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;

/**
 * Loads suit definitions from data/&lt;namespace&gt;/suits/*.json on every datapack (re)load.
 * Mods and hero packs can add suits without touching code.
 */
public class SuitRegistry extends SimpleJsonResourceReloadListener {
    public static final String DIRECTORY = "suits";
    private static final Gson GSON = new Gson();
    private static final Logger LOGGER = LogUtils.getLogger();

    private static volatile Map<ResourceLocation, SuitData> suits = Map.of();

    public SuitRegistry() {
        super(GSON, DIRECTORY);
    }

    public static SuitData get(ResourceLocation id) {
        return suits.get(id);
    }

    public static Map<ResourceLocation, SuitData> all() {
        return suits;
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager resourceManager,
                         ProfilerFiller profiler) {
        Map<ResourceLocation, SuitData> loaded = new HashMap<>();
        objects.forEach((id, json) -> SuitData.CODEC.parse(JsonOps.INSTANCE, json)
                .resultOrPartial(error -> LOGGER.error("Failed to load suit {}: {}", id, error))
                .ifPresent(suit -> loaded.put(id, suit)));
        suits = Map.copyOf(loaded);
        LOGGER.info("Loaded {} suit(s) from data packs", suits.size());
    }
}
