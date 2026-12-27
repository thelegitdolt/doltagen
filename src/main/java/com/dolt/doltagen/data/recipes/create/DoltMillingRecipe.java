package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.data.tag.DoltTags;
import com.dolt.doltagen.utils.Consts;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@SuppressWarnings("unused")
public class DoltMillingRecipe extends MillingRecipeGen {
    public DoltMillingRecipe(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    GeneratedRecipe
            HEAVY_BONE = create(ACItemRegistry.HEAVY_BONE::get, b -> b.duration(150)
                    .output(Items.BONE_MEAL, 5)
                    .output(.50f, Items.WHITE_DYE, 1)
                    .output(.25f, Items.BONE_MEAL, 2)),
            CARMINE = create(Consts.CARMINE_HUSK::item, b -> b.duration(100)
                    .output(Items.RED_DYE, 1)
                    .output(.25f, Consts.CORAL_DYE.item(), 1)
                    .output(.25f, Items.BONE_MEAL, 1)),
            SAUSAGE = create(Doltagen.rl("sausage"), b -> b.duration(150)
                    .require(Ingredient.of(DoltTags.Items.WHOLE_MEATS))
                    .output(Consts.SAUSAGE::item, 2)
                    .output(0.5f, Consts.SAUSAGE::item, 1)
                    .output(0.25f, Items.BONE_MEAL, 1)),
            SAUSAGE_EVIL = create(Doltagen.rl("sausage_evil"), b -> b.duration(150)
                    .require(Consts.ENTRAILS.item())
                    .output(Consts.SAUSAGE::item, 1)
                    .output(0.5f, Consts.SAUSAGE::item, 1));
}
