package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MechanicalCraftingRecipeGen;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@SuppressWarnings("unused")
public class DoltMechanicalCraftingRecipes extends MechanicalCraftingRecipeGen {
    public DoltMechanicalCraftingRecipes(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    GeneratedRecipe
            NUCLEAR_FURNACE_COOL = create(ACBlockRegistry.NUCLEAR_FURNACE_COMPONENT::get).returns(2)
                .recipe(b -> b.key('Z', AllItems.ZINC_INGOT)
                    .key('U', ACBlockRegistry.URANIUM_ROD.get())
                    .key('B', Items.BLAST_FURNACE)
                    .key('R', ACItemRegistry.CHARRED_REMNANT.get())
                    .patternLine("ZZZZZ")
                    .patternLine("RUBUR")
                    .patternLine("RRRRR")),
            NUKE = create(ACBlockRegistry.NUCLEAR_BOMB::get)
                    .recipe(b -> b.key('n', Items.NETHER_STAR)
                            .key('f', ACItemRegistry.FISSILE_CORE.get())
                            .key('m', ACBlockRegistry.SCRAP_METAL.get())
                            .key('p', AllItems.PRECISION_MECHANISM)
                            .key('u', ACBlockRegistry.BLOCK_OF_URANIUM.get())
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
