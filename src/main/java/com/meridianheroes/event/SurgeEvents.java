package com.meridianheroes.event;

import com.meridianheroes.MeridianHeroes;
import com.meridianheroes.attachment.ModAttachments;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = MeridianHeroes.MODID)
public final class SurgeEvents {
    public static final float MAX_SURGE = 100.0f;
    public static final float REGEN_PER_TICK = 0.1f;

    private SurgeEvents() {
    }

    /** Regenerates one tick of Surge and returns the new value. Shared by gameplay and self-checks. */
    public static float tickSurge(Player player) {
        float surge = player.getData(ModAttachments.SURGE.get());
        if (surge < MAX_SURGE) {
            surge = Math.min(MAX_SURGE, surge + REGEN_PER_TICK);
            player.setData(ModAttachments.SURGE.get(), surge);
        }
        return surge;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            tickSurge(player);
        }
    }
}
