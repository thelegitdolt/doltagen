package com.dolt.doltagen.other.events;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.core.registry.DoltCriteriaTriggers;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.RegUtil;
import com.dolt.doltagen.utils.Zip;
import com.farcr.nomansland.common.registry.blocks.NMLBlocks;
import com.github.alexmodguy.alexscaves.server.item.GingerbreadArmorItem;
import com.teamabnormals.caverns_and_chasms.core.other.CCTiers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

import static com.simibubi.create.AllBlocks.NETHERITE_BACKTANK;
import static com.simibubi.create.AllItems.NETHERITE_DIVING_BOOTS;
import static com.simibubi.create.AllItems.NETHERITE_DIVING_HELMET;

@EventBusSubscriber(modid = Doltagen.MOD_ID)
public class DoltEvents {
    public static final List<String> EQUIPMENT_TYPES = List.of("chestplate",
            "helmet",
            "boots",
            "leggings",
            "sword", "shovel", "pickaxe", "knife", "hoe", "axe");
    public static final List<String> ARMOR_TYPES = List.of("helmet", "chestplate", "leggings", "boots");

    @SubscribeEvent
    public static void sex(BlockEvent.BreakEvent event) {
        if (event.getPlayer() instanceof ServerPlayer player) {
            BlockPos pos = event.getPos();
            DoltCriteriaTriggers.BREAK_BLOCK.get().trigger(player, pos);
        }
    }

    @SubscribeEvent
    public static void changeNMLPineState(BlockEvent.BlockToolModificationEvent event) {
        BlockState state = event.getState();
        if (event.getItemAbility() == ItemAbilities.AXE_STRIP) {
            if (state.is(NMLBlocks.PINE.log())) {
                event.setFinalState(copyStates(Consts.STRIPPED_PINE_LOG.block(), state));
            } else if (state.is(NMLBlocks.PINE.wood())) {
                event.setFinalState(copyStates(Consts.STRIPPED_PINE_WOOD.block(), state));
            } else if (RegUtil.blockId(state.getBlock()).equals(Consts.NML.everycomp("q", "pine_post").loc())) {
                event.setFinalState(copyStates(Consts.WINDSWEPT.everycomp("q", "stripped_pine_post").block(), state));
            }
        }
    }

    public static BlockState copyStates(Block block, BlockState toCopy) {
        BlockState newState = block.defaultBlockState();
        for(Property prop : newState.getProperties()) {
            newState = toCopy.hasProperty(prop) ? newState.setValue(prop, toCopy.getValue(prop)) : newState;
        }
        return newState;
    }

    @SubscribeEvent
    private static void changeDefaultItemProperties(ModifyDefaultComponentsEvent event) {
        int[] numbers = {1, 1, 1, 1, 2, 3, 3, 4, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11};

        for (Item item : BuiltInRegistries.ITEM.stream().toList()) {
            FoodProperties food = item.getDefaultInstance().get(DataComponents.FOOD);
            if (food != null) {
                int nut = food.nutrition();
                if (nut > 0 && nut <= 21) {
                    event.modify(item, builder -> {
                        builder.set(DataComponents.FOOD, copyWithNutrition(food, numbers[nut - 1]));
                    });
                }
            }
        }
    }

    private static FoodProperties copyWithNutrition(FoodProperties properties, int newNut) {
        return new FoodProperties(newNut, properties.saturation(), properties.canAlwaysEat(), properties.eatSeconds(), properties.usingConvertsTo(), properties.effects());
    }

    @SubscribeEvent
    public static void changeModifyStuff(ItemAttributeModifierEvent event) {
        ItemStack stack = event.getItemStack();
        removeOneAttribute(event, item -> item instanceof GingerbreadArmorItem, Attributes.MOVEMENT_SPEED);
        List.of(NETHERITE_BACKTANK, NETHERITE_DIVING_HELMET, NETHERITE_DIVING_BOOTS)
                .forEach(b -> {
                    changeStats(event, b.asItem(), Attributes.ARMOR_TOUGHNESS, a -> a - 1);
                    changeStats(event, b.asItem(), Attributes.ARMOR, a -> Math.floor(a * 3 / 4));
                });
        copperCopyIron(event);
        Zip.zip(ARMOR_TYPES, 0.1d, 0.15d, 0.15d, 0.1d).forEach((str, d) -> {
            Item gold = Consts.MINECRAFT.item("golden_" + str);
            Item electrum = Consts.OREGANIZED.item("electrum_" + str);
            if (stack.is(gold)) {
                event.addModifier(Attributes.MOVEMENT_SPEED, new AttributeModifier(Doltagen.rl("gold_extra_speed"), d,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL), EquipmentSlotGroup.ARMOR);
            } changeStats(event, electrum, Attributes.MOVEMENT_SPEED, a -> d);
        });
    }

    private static void copperCopyIron(ItemAttributeModifierEvent event) {
        for (String type : EQUIPMENT_TYPES) {
            ResourceLocation copper = Consts.CAVERNS_AND_CHASMS.rl("copper_" + type);
            ResourceLocation itemPath = RegUtil.itemId(event.getItemStack().getItem());
            ItemStack iron = (type.equals("knife") ? Consts.FD : Consts.MINECRAFT).item("iron_" + type).getDefaultInstance();
            if (itemPath.getPath().contains(copper.getPath()) && itemPath.getNamespace().equals(copper.getNamespace())) {
                event.clearModifiers();
                iron.getAttributeModifiers().modifiers().forEach(entry ->
                        event.addModifier(entry.attribute(), entry.modifier(), entry.slot()));
            }
        }
    }

    private static void changeStats(ItemAttributeModifierEvent event, ItemLike item, Holder<Attribute> attribute, Function<Double, Double> newConst) {
        if (event.getItemStack().is(item.asItem())) {
            ItemAttributeModifiers.Entry att = getEntryFrom(event, attribute);
            AttributeModifier attMod = att.modifier();
            event.replaceModifier(attribute, new AttributeModifier(attMod.id(), newConst.apply(attMod.amount()),  attMod.operation()), att.slot());
        }
    }

    private static void removeOneAttribute(ItemAttributeModifierEvent event, Predicate<Item> item, Holder<Attribute> toRemove) {
        if (item.test(event.getItemStack().getItem())) {
            event.removeAllModifiersFor(toRemove);
        }
    }

    private static ItemAttributeModifiers.Entry getEntryFrom(ItemAttributeModifierEvent event, Holder<Attribute> attribute) {
        return event.getDefaultModifiers().modifiers().stream().filter(entry -> entry.attribute() == attribute)
                .findFirst().orElseThrow();
    }
}
