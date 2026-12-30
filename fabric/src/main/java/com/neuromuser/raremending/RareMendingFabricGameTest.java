package com.neuromuser.raremending;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public class RareMendingFabricGameTest implements FabricGameTest {
    @GameTest(template = FabricGameTest.EMPTY_STRUCTURE, timeoutTicks = 200)
    public static void librarianTradesNeverSellMendingBook(GameTestHelper helper) {
        RareMendingGameTests.librarianTradesNeverSellMendingBook(helper);
    }

    @GameTest(template = FabricGameTest.EMPTY_STRUCTURE, timeoutTicks = 200)
    public static void chestLootContainsMendingBook(GameTestHelper helper) {
        RareMendingGameTests.chestLootContainsMendingBook(helper);
    }
}
