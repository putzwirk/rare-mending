package com.neuromuser.raremending;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;

public class RareMendingFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        RareMending.init();
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (LootHandler.isChestLootTable(key.location(), RareMending.CONFIG)) {
                tableBuilder.withPool(LootHandler.buildPool(RareMending.CONFIG, registries));
            }
        });
    }
}
