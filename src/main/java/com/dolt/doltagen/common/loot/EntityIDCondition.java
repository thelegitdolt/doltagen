package com.dolt.doltagen.common.loot;

import com.dolt.doltagen.core.registry.DoltLootConditions;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

import java.util.Arrays;
import java.util.List;

public record EntityIDCondition(List<ResourceLocation> ids) implements LootItemCondition {
    public static final MapCodec<EntityIDCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            ResourceLocation.CODEC.listOf().fieldOf("id").forGetter(EntityIDCondition::ids)
    ).apply(inst, EntityIDCondition::new));

    @Override
    public LootItemConditionType getType() {
        return DoltLootConditions.MATCHES_ID.get();
    }

    @Override
    public boolean test(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (entity != null) {
            return ids.contains(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()));
        }
        return false;
    }

    public static EntityIDCondition of(ResourceLocation... locations) {
        return new EntityIDCondition(List.of(locations));
    }
}
