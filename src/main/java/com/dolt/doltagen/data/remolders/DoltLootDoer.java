package com.dolt.doltagen.data.remolders;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyExplosionDecay;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;

import static com.teamabnormals.blueprint.common.remolder.util.LootRemolders.addPool;

public class DoltLootDoer extends RemolderProvider {
    public DoltLootDoer(GatherDataEvent event) {
        super(Doltagen.MOD_ID, PackOutput.Target.DATA_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        this.entry("loot_table/blocks/pale_cherry_leaves")
                .path("nomansland:loot_table/blocks/pale_cherry_leaves")
                .remolder(addPool(LootPool.lootPool().name("environmental:cherries")
                        .setRolls(ConstantValue.exactly(1.0F))
                        .when(this.doesNotHaveShearsOrSilkTouch(provider))
                        .add(LootItem.lootTableItem(Consts.CHERRIES.item())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                .apply(ApplyExplosionDecay.explosionDecay())
                                .when(BonusLevelTableCondition.bonusLevelFlatChance(provider.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE), 0.05F, 0.055555557F, 0.0625F, 0.08333334F, 0.25F)))
                        .build()));
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch(HolderLookup.Provider provider) {
        return MatchTool.toolMatches(ItemPredicate.Builder.item().of(net.neoforged.neoforge.common.Tags.Items.TOOLS_SHEAR)).or(this.hasSilkTouch(provider));
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch(HolderLookup.Provider provider) {
        return this.hasShearsOrSilkTouch(provider).invert();
    }

    protected LootItemCondition.Builder hasSilkTouch(HolderLookup.Provider provider) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = provider.lookupOrThrow(Registries.ENCHANTMENT);
        return MatchTool.toolMatches(ItemPredicate.Builder.item()
                .withSubPredicate(ItemSubPredicates.ENCHANTMENTS, ItemEnchantmentsPredicate
                        .enchantments(List.of(new EnchantmentPredicate(registrylookup
                                .getOrThrow(Enchantments.SILK_TOUCH), MinMaxBounds.Ints.atLeast(1))))));
    }

    @Override
    public String getName() {
        return "Remolders(LOOT DATA PACK): " + this.modId;
    }
}
