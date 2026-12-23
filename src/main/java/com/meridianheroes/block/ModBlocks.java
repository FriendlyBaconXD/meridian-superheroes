package com.meridianheroes.block;

import com.meridianheroes.MeridianHeroes;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Registries.BLOCK, MeridianHeroes.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MeridianHeroes.MODID);

    public static final DeferredHolder<Block, HeroArchiveBlock> HERO_ARCHIVE =
            BLOCKS.register("hero_archive",
                    () -> new HeroArchiveBlock(BlockBehaviour.Properties.of()
                            .strength(3.0f, 6.0f)
                            .requiresCorrectToolForDrops()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HeroArchiveBlockEntity>> HERO_ARCHIVE_BE =
            BLOCK_ENTITIES.register("hero_archive",
                    () -> BlockEntityType.Builder.of(HeroArchiveBlockEntity::new, HERO_ARCHIVE.get()).build(null));

    private ModBlocks() {
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        BLOCK_ENTITIES.register(bus);
    }
}
