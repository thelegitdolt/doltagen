package com.dolt.doltagen.other.events;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.consts.AtmItems;
import com.dolt.doltagen.utils.Consts;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

import java.util.List;
import java.util.function.Consumer;

@EventBusSubscriber(modid = Doltagen.MOD_ID)
public class DoltFoodEvents {
    @SubscribeEvent
    private static void changeDefaultItemProperties(ModifyDefaultComponentsEvent event) {
        int[] numbers = {1, 1, 1, 1, 2, 3, 3, 4, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11};

        for (Item item : BuiltInRegistries.ITEM.stream().toList()) {
            FoodProperties food = item.getDefaultInstance().get(DataComponents.FOOD);
            if (food != null) {
                int nut = food.nutrition();
                if (nut > 0 && nut <= 21) {
                    DoltFoodUtils.changeNutrition(event, item, numbers[nut - 1]);
                }
            }
        }

        tagForEach(Tags.Items.FOODS_COOKED_MEAT, item -> DoltFoodUtils.changeNutrition(event, item, 3));
        tagForEach(Tags.Items.FOODS_COOKED_FISH, item -> DoltFoodUtils.changeNutrition(event, item, 2));

        ifExistChangeNut(event, Consts.BERRY_JAM, 2);

        List.of(AtmItems.ORANGE_SORBET, AtmItems.PASSION_FRUIT_SORBET).forEach(
                item -> ifExistChangeNut(event, item, 4));
        DoltFoodUtils.changeNutrition(event, Items.GOLDEN_CARROT, 4);
    }

    public static void ifExistChangeNut(ModifyDefaultComponentsEvent event, Consts.ModResource item, int newNut) {
        if (item.exists()) {
            DoltFoodUtils.changeNutrition(event, item.item(), newNut);
        }
    }

    public static void tagForEach(TagKey<Item> item, Consumer<Item> cons) {
        BuiltInRegistries.ITEM.getTag(item).orElseThrow().forEach(i -> cons.accept(i.value()));
    }
}
