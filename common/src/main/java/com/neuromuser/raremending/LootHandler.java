package com.neuromuser.raremending;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetEnchantmentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public final class LootHandler {
    private LootHandler() {
    }

    public static boolean isChestLootTable(ResourceLocation id, RareMendingConfig config) {
        if (id.getPath().startsWith("chests/")) {
            return true;
        }
        return config.additionalTables != null && config.additionalTables.contains(id.toString());
    }

    public static LootPool.Builder buildPool(RareMendingConfig config, HolderLookup.Provider registries) {
        Holder<Enchantment> mending = registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.MENDING);
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0F))
                .when(LootItemRandomChanceCondition.randomChance((float) config.mendingChance))
                .add(LootItem.lootTableItem(Items.BOOK)
                        .apply(new SetEnchantmentsFunction.Builder()
                                .withEnchantment(mending, ConstantValue.exactly(1.0F))));
    }
}
