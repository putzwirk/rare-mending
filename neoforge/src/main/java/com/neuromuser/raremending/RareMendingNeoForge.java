package com.neuromuser.raremending;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@Mod(RareMending.MOD_ID)
public class RareMendingNeoForge {
    public RareMendingNeoForge(IEventBus eventBus) {
        RareMending.init();
        NeoForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        if (LootHandler.isChestLootTable(event.getName(), RareMending.CONFIG)) {
            event.getTable().addPool(LootHandler.buildPool(RareMending.CONFIG, event.getRegistries()).build());
        }
    }
}
