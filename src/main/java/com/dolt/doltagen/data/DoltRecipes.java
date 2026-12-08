package com.dolt.doltagen.data;

import com.dolt.doltagen.Doltagen;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltRecipes extends BlueprintRecipeProvider {

    public DoltRecipes(GatherDataEvent event) {
        super(Doltagen.MOD_ID, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void buildRecipes(RecipeOutput output, HolderLookup.Provider holderLookup) {
    }
}
