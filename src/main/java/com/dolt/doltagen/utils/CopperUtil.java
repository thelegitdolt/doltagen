package com.dolt.doltagen.utils;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.apache.commons.lang3.function.TriConsumer;

import java.util.List;
import java.util.function.Function;

public class CopperUtil {
    public static final String[] OXIDATIONS = new String[]{"", "waxed_", "weathered_", "waxed_weathered_", "exposed_", "waxed_exposed_", "oxidized_", "waxed_oxidized_"};

    public static void copperRecipe(String names, Item copper1, Item copper2, TriConsumer<String, Item, Item> recipe) {
        var func1 = oxidationFunc(copper1);
        var func2 = oxidationFunc(copper2);
        for (String ox : OXIDATIONS) {
            recipe.accept(ox + names, func1.apply(ox), func2.apply(ox));
        }
    }

    public static void copperRecipe(String names, Item copper1, Item copper2, Item copper3, QuadConsumer<String, Item, Item, Item> recipe) {
        var func1 = oxidationFunc(copper1);
        var func2 = oxidationFunc(copper2);
        var func3 = oxidationFunc(copper3);
        for (String ox : OXIDATIONS) {
            recipe.accept(names.formatted(ox), func1.apply(ox), func2.apply(ox), func3.apply(ox));
        }
    }

    public static void copperRecipe(String names, Item copper1, Item copper2, Item copper3, Item copper4, QuinConsumer<String, Item, Item, Item, Item> recipe) {
        var func1 = oxidationFunc(copper1);
        var func2 = oxidationFunc(copper2);
        var func3 = oxidationFunc(copper3);
        var func4 = oxidationFunc(copper4);
        for (String ox : OXIDATIONS) {
            recipe.accept(names.formatted(ox), func1.apply(ox), func2.apply(ox), func3.apply(ox), func4.apply(ox));
        }
    }

    public static Function<String, Item> oxidationFunc(Item item) {
        ResourceLocation location = RegUtil.itemId(item);
        boolean special = List.of(Items.LIGHTNING_ROD, Items.COPPER_INGOT).contains(item);

        String newNameSpace = special ? Consts.CAVERNS_AND_CHASMS.id() : location.getNamespace();
        return str -> str.isEmpty() ? item : RegUtil.itemFailHard(ResourceLocation.fromNamespaceAndPath(newNameSpace, str + location.getPath()));
    }

    @FunctionalInterface
    public interface QuadConsumer<A, B, C, D> {
        void accept(A a, B b, C c, D D);
    }

    @FunctionalInterface
    public interface QuinConsumer<A, B, C, D, E> {
        void accept(A a, B b, C c, D d, E e);
    }
}
