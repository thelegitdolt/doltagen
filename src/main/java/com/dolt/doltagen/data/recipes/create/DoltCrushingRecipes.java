package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.RegUtil;
import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.CrushingRecipeGen;
import com.simibubi.create.content.kinetics.crusher.CrushingRecipe;
import com.simibubi.create.content.processing.recipe.StandardProcessingRecipe;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.plumbum.index.PlumbumItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;

@SuppressWarnings("unused")
public class DoltCrushingRecipes extends CrushingRecipeGen {
    public DoltCrushingRecipes(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    GeneratedRecipe
            SCULK = sculkCrush(Items.SCULK, 0.33f, 1),
            SCULK_CATALYST = sculkCrush(Items.SCULK_CATALYST, 0.33f, 2),
            SCULK_SENSOR = sculkCrush(Items.SCULK_SENSOR, 0.33f, 2),
            SCULK_SHRIEKER = sculkCrush(Items.SCULK_SHRIEKER, 0.33f, 2),
    // start stones
            GRANITE = stoneCrush(Items.GRANITE, b -> b
                .output(0.25f, Items.RED_SAND)
                .output(0.25f, CCItems.COPPER_NUGGET.get())),
            SHALE = stoneCrush(Consts.SHALE, b -> b
                    .output(0.25f, Consts.SLATE_DYE.item())
                    .output(0.10f, CCItems.SILVER_NUGGET)),
            CASSITERITE = stoneCrush(CCBlocks.CASSITERITE, b -> b
                    .output(0.05f, CCItems.TIN_NUGGET.get())
                    .output(0.10f, Items.GRANITE)),
            CYLINDRITE = stoneCrush(CCBlocks.CYLINDRITE, b -> b
                    .output(0.05f, CCItems.TIN_NUGGET.get())
                    .output(0.10f, Items.DEEPSLATE)),
            SUGILITE = stoneCrush(CCBlocks.SUGILITE, b -> b
                    .output(0.10f, CCItems.SPINEL.get())
                    .output(0.10f, Items.QUARTZ)),
            RADROCK = stoneCrush(ACBlockRegistry.RADROCK.get(), b -> b
                    .output(0.02f, ACItemRegistry.URANIUM_SHARD.get())
                    .output(0.1f, Items.TUFF)),
            GALENA = stoneCrush(ACBlockRegistry.GALENA.get(), b -> b
                    .output(0.05f, Items.IRON_NUGGET)
                    .output(0.10f, Items.TUFF)),
            ABYSSMARINE = stoneCrush(ACBlockRegistry.ABYSSMARINE.get(), b -> b
                    .output(0.25f, ACBlockRegistry.MUCK.get())
                    .output(0.05f, Items.PRISMARINE_SHARD)
                    .output(0.02f, ACItemRegistry.SEA_GLASS_SHARDS.get())),
            GUANOSTONE = stoneCrush(ACBlockRegistry.GUANOSTONE.get(), b -> b
                    .output(0.02f, Items.DIRT)
                    .output(0.05f, Items.BONE_MEAL)),
            DOLERITE = stoneCrush(Consts.DOLERITE, b -> b
                    .output(0.1f, Items.IRON_NUGGET)
                    .output(0.1f, PlumbumItems.LEAD_NUGGET.get())),
            MAGMA = stoneCrush(Items.MAGMA_BLOCK, b -> b
                    .output(0.05f, Items.MAGMA_CREAM)
                    .output(0.02f, Items.NETHERRACK)),
            ARIDROCK = stoneCrush(Consts.ARIDROCK, b -> b
                    .output(0.05f, Items.COBBLESTONE)
                    .output(0.05f, Items.SAND)),
            DUSKROCK = stoneCrush(Consts.DUSKROCK, b -> b
                    .output(0.1f, Items.CLAY_BALL)
                    .output(0.1f, Consts.ARIDROCK.item())),
            DARKSLATE = stoneCrush(Consts.DARKSLATE, b -> b
                    .output(0.05f, Items.DEEPSLATE)
                    .output(0.05f, Items.COAL)),
            GRIMSTONE = stoneCrush(Consts.GRIMESTONE, b -> b
                    .output(0.05f, Items.COBBLESTONE)
                    .output(0.05f, Items.BONE_MEAL)
                    .output(0.025f, Consts.GLOW_GRIME.item()));


    private GeneratedRecipe sculkCrush(Item item, float chance, int count) {
        ResourceLocation name = Doltagen.rl(RegUtil.itemId(item).getPath()).withSuffix("_crush_cool");
        return create(name, b -> b
                .require(item)
                .duration(100)
                .output(chance, AllItems.EXP_NUGGET, count));
    }

    private GeneratedRecipe stoneCrush(Consts.ModResource item, UnaryOperator<StandardProcessingRecipe.Builder<CrushingRecipe>> transform) {
        return stoneCrush(item.item(), transform);
    }

    private GeneratedRecipe stoneCrush(ItemLike item, UnaryOperator<StandardProcessingRecipe.Builder<CrushingRecipe>> transform) {
        ResourceLocation name = Doltagen.rl(RegUtil.itemId(item.asItem()).getPath()).withSuffix( "_crush_good");
        return create(name, b -> transform.apply(b).require(item).duration(200));
    }
}
