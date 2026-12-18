package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.Zip;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.ItemApplicationRecipeGen;
import com.simibubi.create.content.kinetics.deployer.ItemApplicationRecipe;
import com.simibubi.create.content.kinetics.deployer.ManualApplicationRecipe;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.FalseCondition;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;

import static net.minecraft.world.item.crafting.Ingredient.of;


public class DoltItemInteractionRecipe extends ItemApplicationRecipeGen {
    public DoltItemInteractionRecipe(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    {
        Zip.of("andesite", of(AllItems.ANDESITE_ALLOY), "copper", of(Tags.Items.INGOTS_COPPER), "brass", of(AllItems.BRASS_INGOT))
                .forEach((mat, item) -> {
                    removeRecipe(mat + "_casing_from_wood");
                    removeRecipe(mat + "_casing_from_log");
                    create(mat + "_casing_better", b -> b
                            .require(ItemTags.PLANKS)
                            .require(item)
                            .output(Consts.CREATE.item(mat + "_casing")));
                });
    }

    private void removeRecipe(String recipe) {
        create(Consts.CREATE.rl(recipe), b -> b.withCondition(FalseCondition.INSTANCE));
    }

    private GeneratedRecipe override(String toOveride, ItemLike item, UnaryOperator<ItemApplicationRecipe.Builder<ManualApplicationRecipe>> trans) {
        return create(Consts.CREATE.rl("item_applications/" + toOveride), b -> trans.apply(b).output(item));
    }
}
