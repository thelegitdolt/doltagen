package com.dolt.doltagen.data;

import com.dolt.doltagen.Doltagen;
import com.simibubi.create.api.data.recipe.ProcessingRecipeGen;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.recipes.RecipeOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class DoltRecipes extends BlueprintRecipeProvider {
    static final List<ProcessingRecipeGen<?, ?, ?>> GENERATORS = new ArrayList<>();

    public DoltRecipes(GatherDataEvent event) {
        super(Doltagen.MOD_ID, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void buildRecipes(RecipeOutput output, HolderLookup.Provider holderLookup) {
    }

    public static void generateCreateRecipes(GatherDataEvent event) {

        event.getGenerator().addProvider(true, new DataProvider() {
            @Override
            public String getName() {
                return "Dolt Guy mack's doltagen also i copied this from create thanks jhn create";
            }

            @Override
            public CompletableFuture<?> run(CachedOutput dc) {
                return CompletableFuture.allOf(GENERATORS.stream()
                        .map(gen -> gen.run(dc))
                        .toArray(CompletableFuture[]::new));
            }
        });
    }
}
