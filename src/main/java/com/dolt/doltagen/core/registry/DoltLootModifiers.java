package com.dolt.doltagen.core.registry;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.common.loot.RandomlyRemoveItemsModifier;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class DoltLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Doltagen.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, ?> REMOVE_WITH_CHANCE = LOOT_MODIFIERS.register("randomly_remove_items", () -> RandomlyRemoveItemsModifier.CODEC);
}
