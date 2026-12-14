package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.Zip;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.kinetics.mixer.MixingRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.argentum.index.ArgentumItems;
import galena.oreganized.electrum.index.ElectrumItems;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.UnaryOperator;

import static net.minecraft.world.item.crafting.Ingredient.of;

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

    // hi
    {
        alloy("netherite_ingot", Items.NETHERITE_INGOT, Zip.of(Items.NETHERITE_SCRAP, 4, Items.GOLD_INGOT, 4), true);
        alloy("necromium_ingot", CCItems.NECROMIUM_INGOT, Zip.of(Items.NETHERITE_SCRAP, 4, CCItems.SILVER_INGOT.asItem(), 4), true);
        alloy("electrum_ingot", ElectrumItems.ELECTRUM_INGOT, Zip.of(Items.GOLD_INGOT, 5, ArgentumItems.SILVER_INGOT.asItem(), 4), true);

        HeatedRecipe("red_neodymium", ACItemRegistry.SCARLET_NEODYMIUM_INGOT.get(),
                Zip.of(Items.IRON_INGOT, 4, ACItemRegistry.RAW_SCARLET_NEODYMIUM.get(), 3));
        HeatedRecipe("blue_neodymium", ACItemRegistry.AZURE_NEODYMIUM_INGOT.get(),
                Zip.of(Items.IRON_INGOT, 4, ACItemRegistry.RAW_AZURE_NEODYMIUM.get(), 3));
        this.heatedRecipe("forsake_bronze", Consts.FORSAKEN_BRONZE_INGOT.item(),
                Zip.of(of(Consts.FORSAKEN_BRONZE_SCRAP.item()), 4, of(Tags.Items.INGOTS_COPPER), 3));
        heatedRecipeWithCount("polymer_plate", ACItemRegistry.POLYMER_PLATE.get(), 4,
                Zip.of(of(Items.IRON_INGOT), 1, of(ACItemRegistry.TOXIC_PASTE.get()), 1, of(ACItemRegistry.SULFUR_DUST.get()), 1));
    }


    private GeneratedRecipe doltagen(String name, ItemLike item, UnaryOperator<StandardProcessingRecipe.Builder<MixingRecipe>> trans) {
        return create(Doltagen.rl("mixing/" + name), b -> trans.apply(b.output(item)));
    }

    private void HeatedRecipe(String name, ItemLike item, Zip<Item, Integer> ingredients) {
        doltagen(name, b -> {
            ingredients.forEach((ing, count) -> {
                for (int i = 0; i < count; i++) b.require(ing);
            });
            return b.output(item).requiresHeat(HeatCondition.HEATED);
        });
    }



    private void heatedRecipeWithCount(String name, ItemLike item, int count, Zip<Ingredient, Integer> ingredients) {
        doltagen(name, b -> {
            ingredients.forEach((ing, reqCount) -> {
                for (int i = 0; i < reqCount; i++) b.require(ing);
            });
            return b.output(item, count).requiresHeat(HeatCondition.HEATED);
        });
    }


    private void heatedRecipe(String name, ItemLike item, Zip<Ingredient, Integer> ingredients) {
        doltagen(name, b -> {
            ingredients.forEach((ing, count) -> {
                for (int i = 0; i < count; i++) b.require(ing);
            });
            return b.output(item).requiresHeat(HeatCondition.HEATED);
        });
    }

    private void alloy(String name, ItemLike item, Zip<Item, Integer> ingredients, boolean lava) {
        doltagen(name + "_heated", b -> {
            ingredients.forEach((ing, count) -> {
                for (int i = 0; i < count; i++) b.require(ing);
            });
            if (lava) b.require(FluidTags.LAVA, 1000);
            return b.output(item).requiresHeat(HeatCondition.HEATED);
        });
        doltagen(name + "_superheated", b -> {
            ingredients.forEach((ing, count) -> {
                for (int i = 0; i < count - 1; i++) b.require(ing);
            });
            if (lava) b.require(FluidTags.LAVA, 1000);
            return b.output(item).requiresHeat(HeatCondition.SUPERHEATED);
        });
    }

    private GeneratedRecipe doltagen(String name, UnaryOperator<StandardProcessingRecipe.Builder<MixingRecipe>> trans) {
        return create(Doltagen.rl("mixing/" + name), trans);
    }
}
