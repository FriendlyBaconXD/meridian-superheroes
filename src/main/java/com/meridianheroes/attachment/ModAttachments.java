package com.meridianheroes.attachment;

import com.meridianheroes.MeridianHeroes;
import com.mojang.serialization.Codec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MeridianHeroes.MODID);

    public static final Supplier<AttachmentType<Float>> SURGE =
            ATTACHMENTS.register("surge",
                    () -> AttachmentType.builder(() -> 0.0f)
                            .serialize(Codec.FLOAT)
                            .copyOnDeath()
                            .build());

    private ModAttachments() {
    }

    public static void register(IEventBus bus) {
        ATTACHMENTS.register(bus);
    }
}
