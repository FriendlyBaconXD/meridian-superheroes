package com.meridianheroes;

import com.meridianheroes.attachment.ModAttachments;
import com.meridianheroes.block.ModBlocks;
import com.meridianheroes.item.ModItems;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(MeridianHeroes.MODID)
public class MeridianHeroes {
    public static final String MODID = "meridianheroes";

    public MeridianHeroes(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModAttachments.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
