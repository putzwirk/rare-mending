package com.neuromuser.raremending;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(RareMending.MOD_ID)
@PrefixGameTestTemplate(false)
public class RareMendingForgeGameTest {
    @GameTest(template = "empty", timeoutTicks = 200)
    public static void librarianTradesNeverSellMendingBook(GameTestHelper helper) {
        RareMendingGameTests.librarianTradesNeverSellMendingBook(helper);
    }

    @GameTest(template = "empty", timeoutTicks = 200)
    public static void chestLootContainsMendingBook(GameTestHelper helper) {
        RareMendingGameTests.chestLootContainsMendingBook(helper);
    }
}
