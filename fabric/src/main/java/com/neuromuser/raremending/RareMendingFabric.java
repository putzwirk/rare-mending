package com.neuromuser.raremending;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;

public class RareMendingFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        RareMending.init();
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            if (LootHandler.isChestLootTable(id, RareMending.CONFIG)) {
                tableBuilder.withPool(LootHandler.buildPool(RareMending.CONFIG));
            }
        });
    }
}
