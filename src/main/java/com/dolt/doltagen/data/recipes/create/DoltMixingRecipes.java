package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.CopperUtil;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.kinetics.mixer.MixingRecipe;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.UnaryOperator;

public class DoltMixingRecipes extends MixingRecipeGen {
    public DoltMixingRecipes(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    GeneratedRecipe
        FLOUR = doltagen("dough_from_flour_good", ModItems.WHEAT_DOUGH.get(), b -> b
            .duration(200)
            .require(Tags.Fluids.WATER, 1000)
            .require(AllTags.AllItemTags.WHEAT_FLOURS.tag).require(AllTags.AllItemTags.WHEAT_FLOURS.tag)),
        ALGAL_BLEND = doltagen("algal_blend_good", b -> b
                .duration(200)
                .output(Consts.ALGAL_BLEND.item(), 4)
                .require(Items.CLAY_BALL)
                .require(Items.KELP)
                .require(Tags.Fluids.WATER, 250));

    private GeneratedRecipe doltagen(String name, ItemLike item, UnaryOperator<StandardProcessingRecipe.Builder<MixingRecipe>> trans) {
        return create(Doltagen.rl("mixing/" + name), b -> trans.apply(b.output(item)));
    }

    private GeneratedRecipe doltagen(String name, UnaryOperator<StandardProcessingRecipe.Builder<MixingRecipe>> trans) {
        return create(Doltagen.rl("mixing/" + name), trans);
    }
}
