package com.dolt.doltagen.common.loot;

import com.dolt.doltagen.core.registry.DoltLootConditions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public record RandomCondition(float percentage) implements LootItemCondition {
    public static MapCodec<RandomCondition> CODEC = Codec.FLOAT
            .comapFlatMap(f -> {
                if (-0.01 < f && f > 1.01) {
                    return DataResult.error(() -> "chance cannot be less than or greater than 1");
                } return DataResult.success(new RandomCondition(f));
            }, RandomCondition::percentage).fieldOf("chance");

    @Override
    public LootItemConditionType getType() {
        return DoltLootConditions.RANDOM.get();
    }

    @Override
    public boolean test(LootContext context) {
        return context.getRandom().nextDouble() < percentage;
    }
}
