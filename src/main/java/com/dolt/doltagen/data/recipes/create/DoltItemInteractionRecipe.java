package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.Zipper;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.ItemApplicationRecipeGen;
import com.simibubi.create.content.kinetics.deployer.ItemApplicationRecipe;
import com.simibubi.create.content.kinetics.deployer.ManualApplicationRecipe;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.FalseCondition;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;


public class DoltItemInteractionRecipe extends ItemApplicationRecipeGen {
    public DoltItemInteractionRecipe(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    {
        Zipper.zip("andesite", AllItems.ANDESITE_ALLOY, "copper", Items.COPPER_INGOT, "brass", AllItems.BRASS_INGOT)
                .forEach((mat, item) -> {
                    removeRecipe(mat + "_casing_from_wood");
                    removeRecipe(mat + "_casing_from_log");
                    create(mat + "_casing_better", b -> b
                            .output(Consts.CREATE.item(mat + "_casing"))
                            .require(item)
                            .require(ItemTags.PLANKS));
                });
    }

    private void removeRecipe(String recipe) {
        create(Consts.CREATE.rl("item_applications/" + recipe), b -> b.withCondition(FalseCondition.INSTANCE));
    }

    private GeneratedRecipe override(String toOveride, ItemLike item, UnaryOperator<ItemApplicationRecipe.Builder<ManualApplicationRecipe>> trans) {
        return create(Consts.CREATE.rl("item_applications/" + toOveride), b -> trans.apply(b).output(item));
    }
}
