package com.dolt.doltagen.core.registry;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.common.loot.EntityIDCondition;
import com.dolt.doltagen.common.loot.RandomCondition;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DoltLootConditions {
    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, Doltagen.MOD_ID);

    public static final DeferredHolder<LootItemConditionType, ?> MATCHES_ID = LOOT_CONDITIONS.register("matches_id", () -> new LootItemConditionType(EntityIDCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, ?> RANDOM = LOOT_CONDITIONS.register("random", () -> new LootItemConditionType(RandomCondition.CODEC));
}
