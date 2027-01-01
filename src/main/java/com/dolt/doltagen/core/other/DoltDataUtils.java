package com.dolt.doltagen.core.other;

import com.dolt.doltagen.utils.RegUtil;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class DoltDataUtils {
    public static void registerData() {
        changeBlockProperties();
    }

    private static final List<ResourceLocation> LOCATIONS = List.of(
            ResourceLocation.parse("minecraft:stone"),
            ResourceLocation.parse("nomansland:siltstone"),
            ResourceLocation.parse("minecraft:cobblestone"),
            ResourceLocation.parse("minecraft:stone_button"),
            ResourceLocation.parse("minecraft:mossy_cobblestone"),
            ResourceLocation.parse("minecraft:sandstone"),
            ResourceLocation.parse("minecraft:dripstone_block"),
            ResourceLocation.parse("minecraft:red_sandstone"),
            ResourceLocation.parse("blasted_barrens:ashen_sandstone"),
            ResourceLocation.parse("atmospheric:arid_sandstone"),
            ResourceLocation.parse("atmospheric:red_arid_sandstone"),
            ResourceLocation.parse("spawn:blasted_sandstone"),
            ResourceLocation.parse("spawn:reefstone"),
            ResourceLocation.parse("minecraft:blackstone"),
            ResourceLocation.parse("alexscaves:limestone"),
            ResourceLocation.parse("alexscaves:guanostone"),
            ResourceLocation.parse("caverns_and_chasms:fragile_stone"),
            ResourceLocation.parse("minecraft:diorite"),
            ResourceLocation.parse("minecraft:granite"),
            ResourceLocation.parse("minecraft:andesite"),
            ResourceLocation.parse("caverns_and_chasms:sugilite"),
            ResourceLocation.parse("caverns_and_chasms:rhyolite"),
            ResourceLocation.parse("caverns_and_chasms:rocky_dirt"),
            ResourceLocation.parse("atmospheric:dolerite"),
            ResourceLocation.parse("minecraft:netherrack"),
            ResourceLocation.parse("minecraft:crimson_nylium"),
            ResourceLocation.parse("minecraft:warped_nylium"),
            ResourceLocation.parse("windswept:shale"),
            ResourceLocation.parse("quark:jasper"),
            ResourceLocation.parse("minecraft:tuff"),
            ResourceLocation.parse("minecraft:calcite"),
            ResourceLocation.parse("caverns_and_chasms:cassiterite"),
            ResourceLocation.parse("darkerdepths:aridrock"),
            ResourceLocation.parse("darkerdepths:duskrock"),
            ResourceLocation.parse("darkerdepths:grimestone"),
            ResourceLocation.parse("galosphere:rose_pink_salt"),
            ResourceLocation.parse("galosphere:pink_salt"),
            ResourceLocation.parse("galosphere:pastel_pink_salt")
    );

    public static void changeBlockProperties() {
        LOCATIONS.forEach(block -> {
                RegUtil.block$(block).ifPresent(b -> b.defaultBlockState().requiresCorrectToolForDrops = false);
                ResourceLocation blockLoc = block.withPath(path -> {
                    if (path.endsWith("bricks")) return path.substring(0, path.length() - 2);
                    else return path;
                });
                RegUtil.block$(blockLoc.withSuffix("_slab")).ifPresent(bock -> {
                    bock.defaultBlockState().requiresCorrectToolForDrops = false;
                });
                RegUtil.block$(blockLoc.withSuffix("_stairs")).ifPresent(bock -> {
                    bock.defaultBlockState().requiresCorrectToolForDrops = false;
                });
            });
    }
}
