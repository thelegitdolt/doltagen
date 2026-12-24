package com.dolt.doltagen.utils;

import com.dolt.doltagen.Doltagen;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;

public record AdvancementKey(Consts.ModId modid, String category, String name) {
    public AdvancementKey(String category, String name) {
        this(new Consts.ModId(Doltagen.MOD_ID), category, name);
    }

    public Advancement.Builder goal(ResourceLocation parent, ItemLike icon) {
        return createAdvancement(parent, icon, AdvancementType.TASK, true, true, false, 0);
    }

    public Advancement.Builder challenge(ResourceLocation parent, ItemLike icon) {
        return createAdvancement(parent, icon, AdvancementType.CHALLENGE, true, true, false, 100);
    }

    public ResourceLocation loc() {
        if (category.isEmpty()) {
            return modid.rl(name);
        }
        return modid.rl(category + "/" + name);
    }

    public ResourceLocation realPath() {
        if (category.isEmpty()) {
            return modid.rl("advancement/" + name);
        }
        return modid.rl("advancement/" + category + "/" + name);
    }

    public String str() {
        return loc().toString();
    }

    public Advancement.Builder root(ItemLike icon, ResourceLocation background) {
        return Advancement.Builder.advancement().display(icon.asItem(),
                modid.translatable("advancements.%s." + category + "." + name + ".title"),
                modid.translatable("advancements.%s." + category + "." + name + ".description"),
                background, AdvancementType.TASK, false, false, false);
    }

    public Advancement.Builder createAdvancement(ResourceLocation parent, ItemLike icon, AdvancementType frame, boolean showToast, boolean announceToChat, boolean hidden, int xpLevel) {
        AdvancementRewards rewards = xpLevel != 0 ? AdvancementRewards.Builder.experience(xpLevel).build() : AdvancementRewards.EMPTY;
        return Advancement.Builder.advancement().parent(Advancement.Builder.advancement().build(parent)).display(icon.asItem(),
                Doltagen.translatable("advancements.%s." + category + "." + name + ".title"),
                Doltagen.translatable("advancements.%s." + category + "." + name + ".description"),
                null, frame, showToast, announceToChat, hidden).rewards(rewards);
    }
}