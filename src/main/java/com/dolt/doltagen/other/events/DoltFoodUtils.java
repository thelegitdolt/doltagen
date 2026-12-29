package com.dolt.doltagen.other.events;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

import java.util.function.UnaryOperator;

public class DoltFoodUtils {
    public static void changeFood(ModifyDefaultComponentsEvent event, Item item, UnaryOperator<FoodProperties.Builder> builder) {
        event.modify(item, b -> b.set(DataComponents.FOOD, copyWith(item, builder)));
    }

    public static FoodProperties copyWith(Item item, UnaryOperator<FoodProperties.Builder> builder) {
        var build = new FoodProperties.Builder();
        FoodProperties properties = item.getDefaultInstance().get(DataComponents.FOOD);
        assert properties != null;

        if (properties.usingConvertsTo().isPresent()) build = build.usingConvertsTo(properties.usingConvertsTo().orElseThrow().getItem());
        if (properties.canAlwaysEat()) build = build.alwaysEdible();
        if (properties.eatDurationTicks() == 0.8f) build = build.fast();
        for (FoodProperties.PossibleEffect effects : properties.effects()) {
            build = build.effect(effects::effect, effects.probability());
        }
        return builder.apply(build.nutrition(properties.nutrition()).saturationModifier(properties.saturation())).build();
    }

    public static void changeNutrition(ModifyDefaultComponentsEvent event, Item item, int newNut) {
        FoodProperties properties = item.getDefaultInstance().get(DataComponents.FOOD);
        assert properties != null;
        event.modify(item, b -> b.set(DataComponents.FOOD, copyWithNutrition(properties, newNut)));
    }


    public static FoodProperties copyWithNutrition(FoodProperties properties, int newNut) {
        return new FoodProperties(newNut, properties.saturation(), properties.canAlwaysEat(), properties.eatSeconds(), properties.usingConvertsTo(), properties.effects());
    }
}
