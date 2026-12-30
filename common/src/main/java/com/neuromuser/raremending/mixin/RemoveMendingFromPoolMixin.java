package com.neuromuser.raremending.mixin;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;

@Mixin(targets = "net.minecraft.world.entity.npc.VillagerTrades$EnchantBookForEmeralds")
public abstract class RemoveMendingFromPoolMixin {
    @ModifyVariable(
            method = "getOffer",
            at = @At(value = "STORE", ordinal = 0),
            ordinal = 0
    )
    private List<Enchantment> raremending$removeMending(List<Enchantment> enchantments) {
        List<Enchantment> filtered = enchantments.stream()
                .filter(e -> !e.equals(Enchantments.MENDING))
                .toList();
        return filtered.isEmpty() ? enchantments : filtered;
    }
}
