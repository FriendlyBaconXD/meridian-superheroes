package com.meridianheroes.item;

import com.meridianheroes.MeridianHeroes;
import com.meridianheroes.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, MeridianHeroes.MODID);

    public static final DeferredHolder<Item, Item> ROOK_EMBLEM =
            ITEMS.register("rook_emblem", () -> new Item(new Item.Properties()));

    public static final DeferredHolder<Item, Item> HERO_DRIVE =
            ITEMS.register("hero_drive", () -> new Item(new Item.Properties().stacksTo(1)));

    public static final DeferredHolder<Item, BlockItem> HERO_ARCHIVE_ITEM =
            ITEMS.register("hero_archive", () -> new BlockItem(ModBlocks.HERO_ARCHIVE.get(), new Item.Properties()));

    private ModItems() {
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
