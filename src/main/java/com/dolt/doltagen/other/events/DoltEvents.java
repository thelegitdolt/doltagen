package com.dolt.doltagen.other.events;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.core.registry.DoltCriteriaTriggers;
import com.dolt.doltagen.other.DoltTrackedData;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.RegUtil;
import com.dolt.doltagen.utils.Zip;
import com.github.alexmodguy.alexscaves.server.item.GingerbreadArmorItem;
import com.teamabnormals.blueprint.common.world.storage.tracking.IDataManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.*;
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
    public static void warningSign(PlayerEvent.PlayerLoggedInEvent event) {
        Predicate<Double> isInBound = dubs -> dubs < 3499 && dubs > 2999;
        boolean playerIsNice = isInBound.test(event.getEntity().getX()) && isInBound.test(event.getEntity().getZ());
        if (!playerIsNice) {

            MutableComponent warning = Component.literal("Hello! de Rham Cohomology SMP is restricted to the rectangle bounded by " +
                    "coordinates (3000, 3000), (3500, 3500), (3000, 3500), (3500, 3000). You will be randomly teleported there in %d seconds.".formatted(60));
            event.getEntity().sendSystemMessage(warning);
        }
    }

    @SubscribeEvent
    public static void whatTheFuck(PlayerTickEvent.Pre event) {
        Player player = event.getEntity();
        Predicate<Double> isInBound = dubs -> dubs < 3499 && dubs > 2999;
        boolean playerIsNice = isInBound.test(player.getX()) && isInBound.test(player.getZ());
        int kys = ((IDataManager) player).getValue(DoltTrackedData.BROKE_LAW_TIMES);
        if (playerIsNice) {
            DoltTrackedData.resetTick(player);
        } else {
            int tick = ((IDataManager) player).getValue(DoltTrackedData.TICKS_OUTSIDE_LAW);
            DoltTrackedData.incrementTick(player);
            if (kys != -1) {
                if (tick == 300 && event.getEntity().level().isClientSide) {
                    String warning = switch (kys) {
                        case 0, 1, 2 ->
                                "de Rham Cohomology SMP is currently bounded in the rectangle (3000, 3000), (3500, 3500), (3000, 3500), (3500, 3000)." +
                                        "You are outside this rectangle. Please return to it before you are teleported back inside.";
                        case 3 ->
                                "Thrice times I have warned you. Thrice you defy me. Return to the rectangle, you lost little lamb, if you value the world that which you reside.";
                        default -> "Ignorance is not a barrier to survival, but arrogance is.";
                    };
                    player.sendSystemMessage(Component.literal(warning));
                }
            }
            if (tick == 1200) {
                UniformInt generator = UniformInt.of(3200, 3300);
                player.teleportTo(generator.sample(player.getRandom()), 230, generator.sample(player.getRandom()));
                if (kys != 3) {
                    player.addEffect(new MobEffectInstance(kys < 3 ? MobEffects.SLOW_FALLING : MobEffects.BLINDNESS, 600));
                }
                DoltTrackedData.incrementBrokeLaw(player);
            }
        }
    }

    @SubscribeEvent
    public static void sex(BlockEvent.BreakEvent event) {
        if (event.getPlayer() instanceof ServerPlayer player) {
            BlockPos pos = event.getPos();
            DoltCriteriaTriggers.BREAK_BLOCK.get().trigger(player, pos);
        }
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
            Item iron = (type.equals("knife") ? Consts.FD : Consts.MINECRAFT).item("iron_" + type);
            if (itemPath.getPath().contains(copper.getPath()) && itemPath.getNamespace().equals(copper.getNamespace())) {
                event.clearModifiers();
                iron.getDefaultAttributeModifiers(iron.getDefaultInstance()).modifiers().forEach(entry ->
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
