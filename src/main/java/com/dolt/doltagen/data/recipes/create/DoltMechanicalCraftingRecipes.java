package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MechanicalCraftingRecipeGen;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltMechanicalCraftingRecipes extends MechanicalCraftingRecipeGen {
    public DoltMechanicalCraftingRecipes(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    GeneratedRecipe
            NUCLEAR_FURNACE_COOL = create(Consts.NUCLEAR_FURNACE_COMPONENT::item).returns(2)
                .recipe(b -> b.key('Z', AllItems.ZINC_INGOT)
                    .key('U', Consts.URANIUM_ROD.item())
                    .key('B', Items.BLAST_FURNACE)
                    .key('R', Consts.CHARRED_REMNANT.item())
                    .patternLine("ZZZZZ")
                    .patternLine("RUBUR")
                    .patternLine("RRRRR")),
            NUKE = create(Consts.NUCLEAR_BOMB::item)
                    .recipe(b -> b.key('n', Items.NETHER_STAR)
                            .key('f', Consts.FISSILE_CORE.item())
                            .key('m', Consts.SCRAP_METAL.item())
                            .key('p', AllItems.PRECISION_MECHANISM)
                            .key('u', Consts.BLOCK_OF_URANIUM.item())
                            .patternLine(" mmm ")
                            .patternLine("mfufm")
                            .patternLine("mpnpm")
                            .patternLine("mfufm")
                            .patternLine(" mmm ")
                    ),

            YUCCA_GATEAU = create(Consts.YUCCA_GATEAU::item)
                    .recipe(b -> b.key('y', Consts.YUCCA_GATEAU.item())
                            .patternLine("yyyyy").patternLine("yyyyy"));




}
