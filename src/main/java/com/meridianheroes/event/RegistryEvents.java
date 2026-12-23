package com.meridianheroes.event;

import com.meridianheroes.MeridianHeroes;
import com.meridianheroes.suit.SuitRegistry;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddReloadListenerEvent;

@EventBusSubscriber(modid = MeridianHeroes.MODID)
public final class RegistryEvents {
    private RegistryEvents() {
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new SuitRegistry());
    }
}
