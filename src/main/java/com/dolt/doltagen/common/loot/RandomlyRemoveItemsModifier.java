package com.dolt.doltagen.common.loot;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class RandomlyRemoveItemsModifier extends LootModifier {
    private final float chance;
    private final ItemPredicate item;

    public static final MapCodec<RandomlyRemoveItemsModifier> CODEC = RecordCodecBuilder.mapCodec(inst -> codecStart(inst)
            .and(inst.group(
                    Codec.FLOAT.fieldOf("chance").forGetter(RandomlyRemoveItemsModifier::chance),
                    ItemPredicate.CODEC.fieldOf("itemPredicate").forGetter(RandomlyRemoveItemsModifier::item)
                )).apply(inst, RandomlyRemoveItemsModifier::new));

    public RandomlyRemoveItemsModifier(LootItemCondition[] conditionsIn, float chance, ItemPredicate item) {
        super(conditionsIn);
        this.chance = chance;
        this.item = item;
    }

    public float chance() {
        return chance;
    }

    public ItemPredicate item() {
        return item;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        ObjectArrayList<ItemStack> newList = new ObjectArrayList<>();

        for (ItemStack stack : generatedLoot) {
            ItemStack newStack;
            if (item().test(stack)) {
                newStack = stack.copyWithCount(weightedRound(context.getRandom(), stack.getCount() * chance));
            } else newStack = stack;
            newList.add(newStack);
        }
        return newList;
    }

    private int weightedRound(RandomSource random, float v) {
        float flour = Mth.floor(v);
        float fraction = v - flour;
        int hi = random.nextDouble() > fraction ? 0 : 1;
        return (int) flour + hi;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
