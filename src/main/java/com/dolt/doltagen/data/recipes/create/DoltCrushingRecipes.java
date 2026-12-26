package com.dolt.doltagen.data.recipes.create;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.CopperUtil;
import com.dolt.doltagen.utils.RegUtil;
import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.CrushingRecipeGen;
import com.simibubi.create.content.kinetics.crusher.CrushingRecipe;
import com.teamabnormals.caverns_and_chasms.core.registry.CCBlocks;
import com.teamabnormals.caverns_and_chasms.core.registry.CCItems;
import galena.oreganized.glance.index.GlanceBlocks;
import galena.oreganized.plumbum.index.PlumbumBlocks;
import galena.oreganized.plumbum.index.PlumbumItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;

import static com.simibubi.create.content.processing.recipe.StandardProcessingRecipe.Builder;

@SuppressWarnings("unused")
public class DoltCrushingRecipes extends CrushingRecipeGen {
    public DoltCrushingRecipes(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID);
    }

    private static final float hf = 0.5f;
    private static final float qrt = 0.25f;
    private static final float ct = 0.1f;
    private static final float ni = 0.05f;

    GeneratedRecipe

    SCULK = sculkCrush(Items.SCULK, 0.33f, 1),
    SCULK_CATALYST = sculkCrush(Items.SCULK_CATALYST, 0.33f, 2),
    SCULK_SENSOR = sculkCrush(Items.SCULK_SENSOR, 0.33f, 2),
    SCULK_SHRIEKER = sculkCrush(Items.SCULK_SHRIEKER, 0.33f, 2),
    // start stones
            GRANITE = stoneCrush(Items.GRANITE, b -> b
                .output(qrt, Items.RED_SAND)
                .output(qrt, CCItems.COPPER_NUGGET.get())),
            SHALE = stoneCrush(Consts.SHALE, b -> b
                    .output(qrt, Consts.SLATE_DYE.item())
                    .output(ct, CCItems.SILVER_NUGGET)),
            CASSITERITE = stoneCrush(CCBlocks.CASSITERITE, b -> b
                    .output(ni, CCItems.TIN_NUGGET.get())
                    .output(ct, Items.GRANITE)),
            CYLINDRITE = stoneCrush(CCBlocks.CYLINDRITE, b -> b
                    .output(ni, CCItems.TIN_NUGGET.get())
                    .output(ct, Items.DEEPSLATE)),
            SUGILITE = stoneCrush(CCBlocks.SUGILITE, b -> b
                    .output(ct, CCItems.SPINEL.get())
                    .output(ct, Items.QUARTZ)),
            GLANCE = stoneCrush(GlanceBlocks.GLANCE.get(), b -> b
                    .output(ni, PlumbumItems.LEAD_NUGGET.get())
                    .output(ct, Items.COBBLESTONE)),
            RADROCK = stoneCrush(ACBlockRegistry.RADROCK.get(), b -> b
                    .output(0.02f, ACItemRegistry.URANIUM_SHARD.get())
                    .output(0.1f, Items.TUFF)),
            GALENA = stoneCrush(ACBlockRegistry.GALENA.get(), b -> b
                    .output(ni, Items.IRON_NUGGET)
                    .output(ct, Items.TUFF)),
            ABYSSMARINE = stoneCrush(ACBlockRegistry.ABYSSMARINE.get(), b -> b
                    .output(qrt, ACBlockRegistry.MUCK.get())
                    .output(ni, Items.PRISMARINE_SHARD)
                    .output(0.02f, ACItemRegistry.SEA_GLASS_SHARDS.get())),
            GUANOSTONE = stoneCrush(ACBlockRegistry.GUANOSTONE.get(), b -> b
                    .output(0.02f, Items.DIRT)
                    .output(ni, Items.BONE_MEAL)),
            DOLERITE = stoneCrush(Consts.DOLERITE, b -> b
                    .output(ct, Items.IRON_NUGGET)
                    .output(ct, PlumbumItems.LEAD_NUGGET.get())),
            MAGMA = stoneCrush(Items.MAGMA_BLOCK, b -> b
                    .output(ni, Items.MAGMA_CREAM)
                    .output(0.02f, Items.NETHERRACK)),
            ARIDROCK = stoneCrush(Consts.ARIDROCK, b -> b
                    .output(ni, Items.COBBLESTONE)
                    .output(ni, Items.SAND)),
            DUSKROCK = stoneCrush(Consts.DUSKROCK, b -> b
                    .output(ct, Items.CLAY_BALL)
                    .output(ct, Consts.ARIDROCK.item())),
            DARKSLATE = stoneCrush(Consts.DARKSLATE, b -> b
                    .output(ni, Items.DEEPSLATE)
                    .output(ni, Items.COAL)),
            GRIMSTONE = stoneCrush(Consts.GRIMESTONE, b -> b
                    .output(ni, Items.COBBLESTONE)
                    .output(ni, Items.BONE_MEAL)
                    .output(0.025f, Consts.GLOW_GRIME.item())),
    // misc
    COTTON = doltagen(Consts.COTTON_FLOWER.item(), b -> b
            .output(Items.STRING)
            .output(qrt, Items.STRING, 2)
            .output(qrt, Consts.COTTON_SEEDS.item())),
    FOSSIL_FUEL = doltagen(Consts.FOSSIL_FUEL, b -> b
            .output(Items.BLACK_DYE)
            .output(ct, Items.GRAY_DYE)),
    WARPED_WART = doltagen("warped_wart_get", Items.WARPED_WART_BLOCK, b -> b
            .output(ct, Consts.WARPED_WART.item())),

    // ore stuff
            IRON_ORE = oreCrush(Items.IRON_ORE, Items.RAW_IRON, Items.STONE, 1),
            DEEPSLATE_IRON_ORE = oreCrush(Items.DEEPSLATE_IRON_ORE, Items.RAW_IRON, Items.DEEPSLATE, 1),
            COPPER_ORE = copperCrush(Items.COPPER_ORE, Items.STONE, 0.25f),
            DEEPSLATE_COPPER_ORE = copperCrush(Items.DEEPSLATE_COPPER_ORE, Items.DEEPSLATE, 0.5f),
            GOLD_ORE = oreCrush(Items.GOLD_ORE, Items.RAW_GOLD, Items.STONE, 1),
            DEEPSLATE_GOLD_ORE = oreCrush(Items.DEEPSLATE_GOLD_ORE, Items.RAW_GOLD, Items.DEEPSLATE, 1),

            SILVER_ORE = oreCrush(CCBlocks.SILVER_ORE, CCItems.RAW_SILVER, Items.STONE, 1),
            DEEPSLATE_SILVER_ORE = oreCrush(CCBlocks.DEEPSLATE_SILVER_ORE, CCItems.RAW_SILVER, Items.DEEPSLATE, 1),
            TIN_ORE = oreCrush(CCBlocks.TIN_ORE, CCItems.RAW_TIN, Items.STONE, 1),
            CASSITERITE_TIN_ORE = oreCrush(CCBlocks.CASSITERITE_TIN_ORE, CCItems.RAW_TIN, CCBlocks.CASSITERITE, 1),
            CYLINDRITE_TIN_ORE = oreCrush(CCBlocks.CYLINDRITE_TIN_ORE, CCItems.RAW_TIN, CCBlocks.CYLINDRITE, 1),
            DEEPSLATE_TIN_ORE = oreCrush(CCBlocks.DEEPSLATE_TIN_ORE, CCItems.RAW_TIN, Items.DEEPSLATE, 1),

            ZINC_ORE = oreCrush(AllBlocks.ZINC_ORE, AllItems.RAW_ZINC, Items.STONE, 3),
            DEEPSLATE_ZINC_ORE = oreCrush(AllBlocks.DEEPSLATE_ZINC_ORE, AllItems.RAW_ZINC, Items.DEEPSLATE, 3),
            LEAD_ORE = oreCrush(PlumbumBlocks.LEAD_ORE, PlumbumItems.RAW_LEAD, Items.STONE, 3),
            DEEPSLATE_LEAD_ORE = oreCrush(PlumbumBlocks.DEEPSLATE_LEAD_ORE, PlumbumItems.RAW_LEAD, Items.DEEPSLATE, 3),
    // dye stuff
    ORANGE = doltagen("orange_to_dye_crush", Consts.ORANGE, b -> b
            .output(Items.ORANGE_DYE)),
    BLOOD_ORANGE = doltagen("blood_orange_to_dye_crush", Consts.BLOOD_ORANGE, b -> b
            .output(Consts.MAROON_DYE.item()));

    {
        CopperUtil.copperRecipe("copper_horse_armor", Items.COPPER_INGOT, CCItems.COPPER_HORSE_ARMOR.asItem(), (name, ing, horseArmor) -> {
            crushHorseArmor(name, horseArmor, ing);
        });
        crushHorseArmor("silver_horse_armor", CCItems.SILVER_HORSE_ARMOR, CCItems.SILVER_INGOT);
        crushHorseArmor("iron_horse_armor", Items.IRON_HORSE_ARMOR, Items.IRON_INGOT);
        crushHorseArmor("gold_horse_armor", Items.GOLDEN_HORSE_ARMOR, Items.GOLD_INGOT);
    }

    private GeneratedRecipe doltagen(String name, ItemLike item, UnaryOperator<Builder<CrushingRecipe>> trans) {
        return create(Doltagen.rl(name), b -> trans.apply(b).require(item).duration(100));
    } private GeneratedRecipe doltagen(String name, Consts.ModResource item, UnaryOperator<Builder<CrushingRecipe>> trans) {return create(Doltagen.rl(name), b -> trans.apply(b).require(item.item()).duration(100));}

    private GeneratedRecipe doltagen(ItemLike item, UnaryOperator<Builder<CrushingRecipe>> trans) {
        ResourceLocation name = Doltagen.rl(RegUtil.itemId(item.asItem()).getPath()).withSuffix("_crush_cool");
        return create(name, b -> b
                .require(item)
                .duration(100));
    } private GeneratedRecipe doltagen(Consts.ModResource item, UnaryOperator<Builder<CrushingRecipe>> trans) {return doltagen(item.item(), trans);}



    private void crushHorseArmor(String name, ItemLike armor, ItemLike material) {
        doltagen(name, armor, b -> b
                .duration(200)
                .output(material, 2)
                .output(hf, material, 2)
                .output(hf, Items.LEATHER, 2)
                .output(qrt, Items.STRING, 2));
    }

    private GeneratedRecipe sculkCrush(Item item, float chance, int count) {
        ResourceLocation name = Doltagen.rl(RegUtil.itemId(item).getPath()).withSuffix("_crush_sculk");
        return create(name, b -> b.require(item).duration(100)
                .output(chance, AllItems.EXP_NUGGET, count));
    }

    private GeneratedRecipe oreCrush(ItemLike ore, ItemLike raw, ItemLike baseBlock, int oreCount) {
        String name = RegUtil.itemId(ore.asItem()).withPrefix( "crush_ore/").getPath();
        return doltagen(name, ore, b -> b
                .output(raw, oreCount)
                .output(qrt, raw, (oreCount + 1) / 2)
                .output(hf, baseBlock)
                .output(0.75f, AllItems.EXP_NUGGET));
    }

    private GeneratedRecipe copperCrush(ItemLike ore, ItemLike baseBlock, float turqChance) {
        String name = RegUtil.itemId(ore.asItem()).withPrefix( "crush_ore/").getPath();
        return doltagen(name, ore, b -> b
                .output(Items.RAW_COPPER, 3)
                .output(qrt, Items.RAW_COPPER, 2)
                .output(hf, baseBlock)
                .output(turqChance, CCItems.TURQUOISE.get())
                .output(0.75f, AllItems.EXP_NUGGET));
    }

    private GeneratedRecipe stoneCrush(ItemLike item, UnaryOperator<Builder<CrushingRecipe>> transform) {
        ResourceLocation name = Doltagen.rl(RegUtil.itemId(item.asItem()).getPath()).withSuffix( "_crush_stone");
        return create(name, b -> transform.apply(b).require(item).duration(200));
    } private GeneratedRecipe stoneCrush(Consts.ModResource item, UnaryOperator<Builder<CrushingRecipe>> transform) { return stoneCrush(item.item(), transform);}
}
