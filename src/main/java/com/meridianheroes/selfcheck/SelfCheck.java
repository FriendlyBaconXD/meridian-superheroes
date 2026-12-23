package com.meridianheroes.selfcheck;

import com.meridianheroes.MeridianHeroes;
import com.meridianheroes.attachment.ModAttachments;
import com.meridianheroes.block.HeroArchiveBlockEntity;
import com.meridianheroes.block.ModBlocks;
import com.meridianheroes.event.SurgeEvents;
import com.meridianheroes.item.ModItems;
import com.meridianheroes.suit.SuitData;
import com.meridianheroes.suit.SuitRegistry;
import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * In-game self-check suite. Runs inside a real dedicated server when started with
 * -Dmeridian.selfcheck=true (Gradle task: runSelfCheck) and exits with a non-zero
 * status if any check fails, so CI can trust the result.
 */
@EventBusSubscriber(modid = MeridianHeroes.MODID)
public final class SelfCheck {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final List<String> FAILURES = new ArrayList<>();
    private static int passed;
    private static int total;

    private SelfCheck() {
    }

    private static void check(String name, boolean condition) {
        total++;
        if (condition) {
            passed++;
            LOGGER.info("MERIDIAN SELF-CHECK [PASS] {}", name);
        } else {
            FAILURES.add(name);
            LOGGER.error("MERIDIAN SELF-CHECK [FAIL] {}", name);
        }
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("meridian.selfcheck")) {
            return;
        }

        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();

        // 1. Registries
        check("item registry contains rook emblem",
                BuiltInRegistries.ITEM.containsKey(MeridianHeroes.id("rook_emblem")));
        check("block registry contains hero archive",
                BuiltInRegistries.BLOCK.containsKey(MeridianHeroes.id("hero_archive")));
        check("hero archive has a block item",
                ModItems.HERO_ARCHIVE_ITEM.get() instanceof BlockItem);

        // 2. Hero Archive block entity container round-trip
        BlockPos pos = new BlockPos(0, 100, 0);
        level.setBlockAndUpdate(pos, ModBlocks.HERO_ARCHIVE.get().defaultBlockState());
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof HeroArchiveBlockEntity archive) {
            ItemStack remainder = archive.getInventory()
                    .insertItem(0, new ItemStack(ModItems.ROOK_EMBLEM.get()), false);
            boolean stored = remainder.isEmpty()
                    && archive.getInventory().getStackInSlot(0).getCount() == 1;
            ItemStack extracted = archive.getInventory().extractItem(0, 1, false);
            check("hero archive container round-trips an item",
                    stored && extracted.getCount() == 1
                            && archive.getInventory().getStackInSlot(0).isEmpty());
        } else {
            check("hero archive block entity is created", false);
        }
        level.removeBlock(pos, false);

        // 3. Surge attachment on a real server-side player (FakePlayer)
        ServerPlayer fake = FakePlayerFactory.getMinecraft(level);
        fake.setData(ModAttachments.SURGE.get(), 10.0f);
        float after = SurgeEvents.tickSurge(fake);
        check("surge regenerates below the cap", after > 10.0f && after < SurgeEvents.MAX_SURGE);
        fake.setData(ModAttachments.SURGE.get(), SurgeEvents.MAX_SURGE);
        check("surge is capped at the maximum",
                SurgeEvents.tickSurge(fake) == SurgeEvents.MAX_SURGE);

        // 4. Data-driven suit registry (data/meridianheroes/suits/*.json)
        SuitData rook = SuitRegistry.get(MeridianHeroes.id("rook"));
        check("suit registry loaded the Rook suit",
                rook != null && rook.tier() == 2 && rook.powers().size() == 2);
        check("suit registry has exactly one built-in suit", SuitRegistry.all().size() == 1);

        LOGGER.info("MERIDIAN SELF-CHECK: {}/{} checks passed", passed, total);
        LOGGER.info("MERIDIAN SELF-CHECK: {}", FAILURES.isEmpty() ? "PASSED" : "FAILED");

        // halt() gives a deterministic process exit code for CI, without waiting on
        // the server's shutdown hooks (the test world is disposable).
        Runtime.getRuntime().halt(FAILURES.isEmpty() ? 0 : 1);
    }
}
