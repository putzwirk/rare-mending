package com.neuromuser.raremending;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(RareMending.MOD_ID)
public class RareMendingForge {
    public RareMendingForge() {
        RareMending.init();
        MinecraftForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        if (LootHandler.isChestLootTable(event.getName(), RareMending.CONFIG)) {
            event.getTable().addPool(LootHandler.buildPool(RareMending.CONFIG).build());
        }
    }
}
