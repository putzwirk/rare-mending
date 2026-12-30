package com.neuromuser.raremending.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;
import java.util.Optional;

@Mixin(targets = "net.minecraft.world.entity.npc.VillagerTrades$EnchantBookForEmeralds")
public abstract class RemoveMendingFromPoolMixin {
    @Redirect(
            method = "getOffer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/Registry;getRandomElementOf(Lnet/minecraft/tags/TagKey;Lnet/minecraft/util/RandomSource;)Ljava/util/Optional;"
            )
    )
    private Optional<Holder<Enchantment>> raremending$removeMending(
            Registry<Enchantment> registry,
            TagKey<Enchantment> tag,
            RandomSource random
    ) {
        List<Holder<Enchantment>> candidates = registry.getTag(tag)
                .map(named -> named.stream()
                        .filter(holder -> !holder.is(Enchantments.MENDING))
                        .toList())
                .orElse(List.of());
        if (candidates.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(candidates.get(random.nextInt(candidates.size())));
    }
}
