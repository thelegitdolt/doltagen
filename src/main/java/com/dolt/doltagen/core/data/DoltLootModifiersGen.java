package com.dolt.doltagen.core.data;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.common.loot.EntityIDCondition;
import com.dolt.doltagen.common.loot.RandomCondition;
import com.dolt.doltagen.common.loot.RandomlyRemoveItemsModifier;
import com.dolt.doltagen.data.tag.DoltTags;
import com.dolt.doltagen.utils.Consts;
import com.dolthhaven.dolt_mod_how.common.loot.condition.TrichotomyLootCondition;
import com.farcr.nomansland.common.registry.blocks.NMLBlocks;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.DamageSourceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import vectorwing.farmersdelight.common.loot.modifier.AddItemModifier;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.ArrayList;
import java.util.List;

public class DoltLootModifiersGen extends GlobalLootModifierProvider {
    public DoltLootModifiersGen(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    @Override
    protected void start() {
        this.add("villager_drop_entrails", addItemOnKnifeKill(Consts.ENTRAILS.item(),EntityType.VILLAGER));
        this.add("zombitos_drop_canvas", addItemOn(ModItems.CANVAS.get(), 0.10f,
                array(Consts.CHILLED.loc()), array(EntityType.ZOMBIE, EntityType.HUSK, EntityType.ZOMBIE_VILLAGER)));

        this.add("cherry_stuff_stop", new RandomlyRemoveItemsModifier(
                array(new TrichotomyLootCondition(List.of(
                        Blocks.CHERRY_LEAVES.defaultBlockState().getBlockHolder(),
                        NMLBlocks.PALE_CHERRY_LEAVES.block().defaultBlockState().getBlockHolder()),
                        List.of(), List.of())), 0.5f, ItemPredicate.Builder.item().of(Consts.CHERRIES.item()).build()));
    }

    @SafeVarargs
    private static <E> E[] array(E... e) { return e; }

    private AddItemModifier addItemOn(Item item, float chance, ResourceLocation[] locations, EntityType<?>[] entities) {
        LootItemCondition[] entityConditions = new LootItemCondition[]{
                EntityIDCondition.of(locations), new RandomCondition(chance)
        };
        return new AddItemModifier(entityConditions, item, 1);

    }

    private AddItemModifier addItemOnKnifeKill(Item item, EntityType<?>... entity) {
        LootItemCondition.Builder[] entityConditions = new LootItemCondition.Builder[entity.length];
        for (int i = 0; i < entity.length; i++) {
            entityConditions[i] = LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                    EntityPredicate.Builder.entity().of(entity[i]).build());
        }

        List<LootItemCondition> conditions = new ArrayList<>();
        conditions.add(AnyOfCondition.anyOf(
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER,
                        EntityPredicate.Builder.entity().equipment(EntityEquipmentPredicate.Builder.equipment().mainhand(
                                ItemPredicate.Builder.item().of(ModTags.Items.KNIVES)).build()).build()),
                DamageSourceCondition.hasDamageSource(
                        DamageSourcePredicate.Builder.damageType()
                                .tag(TagPredicate.is(DoltTags.DamageTypes.IS_CRUSH)))).build());
        conditions.add(entityConditions.length > 1 ? AnyOfCondition.anyOf(entityConditions).build() : entityConditions[0].build());
        return new AddItemModifier(conditions.toArray(LootItemCondition[]::new), item, 1);
    }
}
