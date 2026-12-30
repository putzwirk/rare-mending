package com.neuromuser.raremending;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;

public final class RareMendingGameTests {
    private static final int CHEST_ROLLS = 2000;
    private static final int TRADE_ROLLS_PER_LISTING = 3000;

    private RareMendingGameTests() {
    }

    public static void librarianTradesNeverSellMendingBook(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        Villager villager = EntityType.VILLAGER.create(level);
        if (villager == null) {
            helper.fail("could not create a villager for trade generation");
            return;
        }
        if (!Enchantments.MENDING.isTradeable()) {
            helper.fail("precondition failed: mending enchantment is no longer tradeable");
            return;
        }

        Int2ObjectMap<VillagerTrades.ItemListing[]> librarianTrades = VillagerTrades.TRADES.get(VillagerProfession.LIBRARIAN);
        if (librarianTrades == null) {
            helper.fail("librarian trade table is missing");
            return;
        }

        RandomSource random = RandomSource.create(0x5EEDL);
        int enchantBookOffers = 0;
        for (VillagerTrades.ItemListing[] listings : librarianTrades.values()) {
            for (VillagerTrades.ItemListing listing : listings) {
                for (int i = 0; i < TRADE_ROLLS_PER_LISTING; i++) {
                    MerchantOffer offer = listing.getOffer(villager, random);
                    if (offer == null) {
                        continue;
                    }
                    ItemStack result = offer.getResult();
                    if (!result.is(Items.ENCHANTED_BOOK)) {
                        continue;
                    }
                    enchantBookOffers++;
                    if (EnchantmentHelper.getEnchantments(result).containsKey(Enchantments.MENDING)) {
                        helper.fail("librarian offered a Mending book: " + result);
                        return;
                    }
                }
            }
        }

        if (enchantBookOffers == 0) {
            helper.fail("no enchanted book offers were generated; the trade test did not exercise the book pool");
            return;
        }
        helper.succeed();
    }

    public static void chestLootContainsMendingBook(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        helper.setBlock(1, 1, 1, Blocks.CHEST);
        ChestBlockEntity chest = (ChestBlockEntity) helper.getBlockEntity(new BlockPos(1, 1, 1));
        if (chest == null) {
            helper.fail("could not create a chest block entity");
            return;
        }

        ResourceLocation tableId = new ResourceLocation("minecraft", "chests/simple_dungeon");
        RandomSource random = RandomSource.create(0xC0FFEEL);

        for (int roll = 0; roll < CHEST_ROLLS; roll++) {
            chest.clearContent();
            RandomizableContainerBlockEntity.setLootTable(level, random, chest.getBlockPos(), tableId);
            chest.unpackLootTable(null);

            for (int slot = 0; slot < chest.getContainerSize(); slot++) {
                ItemStack stack = chest.getItem(slot);
                if (!stack.is(Items.ENCHANTED_BOOK)) {
                    continue;
                }
                int enchantmentLevel = EnchantmentHelper.getEnchantments(stack).getOrDefault(Enchantments.MENDING, 0);
                if (enchantmentLevel > 0) {
                    if (enchantmentLevel != 1) {
                        helper.fail("chest Mending book should have level 1, got " + enchantmentLevel);
                        return;
                    }
                    helper.succeed();
                    return;
                }
            }
        }

        helper.fail("rolled " + CHEST_ROLLS + " simple_dungeon chests and never found a Mending book");
    }
}
