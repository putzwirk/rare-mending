package com.neuromuser.raremending;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(RareMending.MOD_ID)
@PrefixGameTestTemplate(false)
public class RareMendingNeoForgeGameTest {
    @GameTest(template = "empty", timeoutTicks = 200)
    public static void librarianTradesNeverSellMendingBook(GameTestHelper helper) {
        RareMendingGameTests.librarianTradesNeverSellMendingBook(helper);
    }

    @GameTest(template = "empty", timeoutTicks = 200)
    public static void chestLootContainsMendingBook(GameTestHelper helper) {
        RareMendingGameTests.chestLootContainsMendingBook(helper);
    }
}
