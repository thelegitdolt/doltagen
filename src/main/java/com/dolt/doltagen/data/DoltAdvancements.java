package com.dolt.doltagen.data;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.advancements.BreakBlockTrigger;
import com.dolt.doltagen.utils.Consts;
import com.jcraft.jorbis.Block;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.electrum.index.ElectrumItems;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class DoltAdvancements implements AdvancementProvider.AdvancementGenerator {
    public static AdvancementProvider create(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup) {
        return new AdvancementProvider(event.getGenerator().getPackOutput(), lookup, event.getExistingFileHelper(), List.of(new DoltAdvancements()));
    }

    public record AdvancementKey(String category, String name) {
        public Advancement.Builder goal(ResourceLocation parent, ItemLike icon) {
            return createAdvancement(name, category, parent, icon, AdvancementType.TASK, true, true, false, 0);
        }

        public Advancement.Builder challenge(ResourceLocation parent, ItemLike icon) {
            return createAdvancement(name, category, parent, icon, AdvancementType.CHALLENGE, true, true, false, 100);
        }

        public ResourceLocation loc() {
            return Doltagen.rl(category + "/" + name);
        }

        public String str() {
            return loc().toString();
        }

        private Advancement.Builder root(ItemLike icon, ResourceLocation background) {
            return Advancement.Builder.advancement().display(icon.asItem(),
                    Doltagen.translatable("advancements.%s." + category + "." + name + ".title"),
                    Doltagen.translatable("advancements.%s." + category + "." + name + ".description"),
                    background, AdvancementType.TASK, false, false, false);
        }
    }

    public static final AdvancementKey KILL_SEAHORSE_JOCKEY = new AdvancementKey("adventure", "kill_seahorse_jockey");

    public static final AdvancementKey MINING_ROOT = new AdvancementKey("mining", "root");
    public static final AdvancementKey MINE_TIN = new AdvancementKey("mining", "mine_tin");
    public static final AdvancementKey OBTAIN_ELECTRUM = new AdvancementKey("mining", "obtain_electrum");
    public static final AdvancementKey SLABRAVE = new AdvancementKey("husbandry", "slabrave");


    @Override
    public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {
        KILL_SEAHORSE_JOCKEY.goal(Consts.MINECRAFT.rl("adventure/root"), Consts.SEAHORSE_BUCKET::item)
                .addCriterion("kill_john_jockey", KilledTrigger.TriggerInstance.playerKilledEntity(
                        Optional.of(reqRider(reqType(begin(), EntityType.DROWNED), Consts.SEAHORSE).build()),
                        Optional.empty())).save(consumer, KILL_SEAHORSE_JOCKEY.str());

        MINING_ROOT.root(() -> Items.STONE_PICKAXE, Consts.MINECRAFT.rl("textures/block/deepslate.png"))
                .addCriterion("have_pickaxe", InventoryChangeTrigger.TriggerInstance.hasItems(Items.STONE_PICKAXE))
                .save(consumer, MINING_ROOT.str());
        MINE_TIN.goal(MINING_ROOT.loc(), CCBlocks.TIN_ORE)
                .addCriterion("mine_tin_ore", BreakBlockTrigger.TriggerInstance.breakBlock(CCBlocks.TIN_ORE.get()))
                .save(consumer, MINE_TIN.str());
        OBTAIN_ELECTRUM.goal(MINING_ROOT.loc(), ElectrumItems.ELECTRUM_INGOT)
                .addCriterion("have_electrum", InventoryChangeTrigger.TriggerInstance.hasItems(ElectrumItems.ELECTRUM_INGOT))
                .save(consumer, OBTAIN_ELECTRUM.str());

        SLABRAVE.goal(Consts.ENVIRONMENTAL.rl("husbandry/backpack_slabfish"), Consts.MUSIC_DISC_SLABRAVE.item())
                .addCriterion("start_slabrave", PlayerInteractTrigger.
                        TriggerInstance.itemUsedOnEntity(ItemPredicate.Builder.item().of(ItemTags.CREEPER_DROP_MUSIC_DISCS),
                        entityHasCond(reqType(begin(), Consts.SLABFISH.entity())))).save(consumer, SLABRAVE.str());

    }

    private static String adventure(String name) {
        return Doltagen.rl("adventure/" + name).toString();
    }

    private static String other(String name) {
        return Doltagen.rl("other/" + name).toString();
    }

    private static String husbandry(String name) {
        return Doltagen.rl("husbandry/" + name).toString();
    }

    private static String nether(String name) {
        return Doltagen.rl("nether/" + name).toString();
    }

    private static Optional<ContextAwarePredicate> entityHasCond(EntityPredicate.Builder predicate) {
        return Optional.of(ContextAwarePredicate.create(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, predicate).build()));
    }

    private static EntityPredicate.Builder begin() {
        return EntityPredicate.Builder.entity();
    }

    private static EntityPredicate.Builder reqRider(EntityPredicate.Builder predicate, EntityType<?> entityType) {
        return predicate.vehicle(reqType(begin(), entityType));
    }

    private static EntityPredicate.Builder reqRider(EntityPredicate.Builder predicate, Consts.ModResource resource) {
        return predicate.vehicle(reqType(begin(), resource));
    }

    private static EntityPredicate.Builder reqType(EntityPredicate.Builder predicate, Consts.ModResource resource) {
        return predicate.entityType(EntityTypePredicate.of(resource.entity()));
    }

    private static EntityPredicate.Builder reqType(EntityPredicate.Builder predicate, EntityType<?> entity) {
        return predicate.entityType(EntityTypePredicate.of(entity));
    }


    private static Advancement.Builder createAdvancement(String name, String category, ResourceLocation parent, ItemLike icon, AdvancementType frame, boolean showToast, boolean announceToChat, boolean hidden, int xpLevel) {
        AdvancementRewards rewards = xpLevel != 0 ? AdvancementRewards.Builder.experience(xpLevel).build() : AdvancementRewards.EMPTY;
        return Advancement.Builder.advancement().parent(Advancement.Builder.advancement().build(parent)).display(icon.asItem(),
                Doltagen.translatable("advancements.%s." + category + "." + name + ".title"),
                Doltagen.translatable("advancements.%s." + category + "." + name + ".description"),
                null, frame, showToast, announceToChat, hidden).rewards(rewards);
    }

    private static Optional<ContextAwarePredicate> pred(LootItemCondition... conditions) {
        return Optional.of(ContextAwarePredicate.create(conditions));
    }

    private static LootItemCondition reqHoldingItem(Item item) {
        return new AnyOfCondition.Builder(
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                new EntityEquipmentPredicate.Builder().mainhand(ItemPredicate.Builder.item().of(item)))
                                .build()),
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                        new EntityEquipmentPredicate.Builder().offhand(ItemPredicate.Builder.item().of(item)))
                                .build())
        ).build();

    }
}