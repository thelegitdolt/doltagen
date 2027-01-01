package com.dolt.doltagen.utils;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public class RegUtil {
    public static Item item(ResourceLocation location) {
        if (BuiltInRegistries.ITEM.keySet().contains(location)) {
            return BuiltInRegistries.ITEM.get(location);
        } else return null;
    }

    public static Item itemFailHard(ResourceLocation location) {
        if (BuiltInRegistries.ITEM.keySet().contains(location)) {
            return BuiltInRegistries.ITEM.get(location);
        } else throw new IllegalArgumentException("%s not found".formatted(location));
    }


    public static Item item(String namespace, String path) {
        return item(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static Holder<Item> itemHolder(ResourceLocation location) {
        return BuiltInRegistries.ITEM.getHolder(location).orElse(null);
    }

    public static Holder<Item> itemHolderOr(ResourceLocation location, Item item) {
        return BuiltInRegistries.ITEM.getHolder(location).orElse(item.builtInRegistryHolder());
    }


    public static Holder<Item> itemHolder(String namespace, String path) {
        return itemHolder(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static Block block(ResourceLocation location) {
        if (BuiltInRegistries.BLOCK.keySet().contains(location)) {
            return BuiltInRegistries.BLOCK.get(location);
        } else return null;
    }

    public static Holder<Block> blockHolder(ResourceLocation location) {
        return BuiltInRegistries.BLOCK.getHolder(location).orElse(null);
    }

    public static Block blockOrSlop(ResourceLocation location) {
        if (BuiltInRegistries.BLOCK.keySet().contains(location)) {
            return BuiltInRegistries.BLOCK.get(location);
        } else return Blocks.ACACIA_BUTTON;
    }

    public static Block block(String namespace, String path) {
        return block(ResourceLocation.fromNamespaceAndPath(namespace, path));
    }

    public static SoundEvent sound(ResourceLocation location) {
        return BuiltInRegistries.SOUND_EVENT.get(location);
    }

    public static ResourceLocation entityId(EntityType<?> entityType) {
        return BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
    }

    public static EntityType<?> entity(ResourceLocation location) {
        return BuiltInRegistries.ENTITY_TYPE.get(location);
    }

    public static ResourceLocation itemId(ItemLike item) {
        return BuiltInRegistries.ITEM.getKey(item.asItem());
    }

    public static ResourceLocation blockId(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    public static Optional<Block> block$(ResourceLocation loc) {
        return Optional.ofNullable(block(loc));
    }
}
