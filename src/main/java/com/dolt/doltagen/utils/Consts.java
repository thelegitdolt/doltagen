package com.dolt.doltagen.utils;

import com.dolt.doltagen.data.DummyItemsRegistry;
import com.dolt.doltagen.data.remolders.DoltRemolders;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

public class Consts {
    public static final ModId AD = new ModId("abnormals_delight");
    public static final ModId ARCHITECTS_PALETTE = new ModId("architects_palette");
    public static final ModId AUTUMNITY = new ModId("autumnity");
    public static final ModId ATMOSPHERIC = new ModId("atmospheric");
    public static final ModId BnC = new ModId("brewinandchewin");
    public static final ModId CAVERNS_AND_CHASMS = new ModId("caverns_and_chasms");
    public static final ModId CREATE = new ModId("create");
    public static final ModId DARKERDEPTHS = new ModId("darkerdepths");
    public static final ModId DOLTASTIC_ENCHANTMENTS = new ModId("doltastic_enchantments");
    public static final ModId DUNGEONSDELIGHT = new ModId("dungeonsdelight");
    public static final ModId DYE_DEPOT = new ModId("dye_depot");
    public static final ModId ENVIRONMENTAL = new ModId("environmental");
    public static final ModId ETCETERA = new ModId("etcetera");
    public static final ModId EVERYCOMP = new ModId("everycomp");
    public static final ModId FD = new ModId("farmersdelight");
    public static final ModId IE = new ModId("immersiveenchanting");
    public static final ModId MINECRAFT = new ModId("minecraft");
    public static final ModId MYNETHERSDELIGHT = new ModId("mynethersdelight");
    public static final ModId NML = new ModId("nomansland");
    public static final ModId JNE = new ModId("netherexp");
    public static final ModId OREGANIZED = new ModId("oreganized");
    public static final ModId QUARK = new ModId("quark");
    public static final ModId SPAWN = new ModId("spawn");
    public static final ModId SPECIES = new ModId("species");
    public static final ModId SUBTERROUS = new ModId("subterrous");
    public static final ModId SUPPLEMENTARIES = new ModId("supplementaries");
    public static final ModId WINDSWEPT = new ModId("windswept");

    public static final ModResource ALGAL_BLEND = ARCHITECTS_PALETTE.registrableItem("algal_blend");
    public static final ModResource ENTRAILS = ARCHITECTS_PALETTE.registrableItem("entrails");

    public static final ModResource VENISON = ENVIRONMENTAL.resource("venison");
    public static final ModResource DUCK = ENVIRONMENTAL.resource("duck");
    public static final ModResource TURKEY = AUTUMNITY.resource("turkey");
    public static final ModResource SAUSAGE = MYNETHERSDELIGHT.registrableItem("hoglin_sausage");
    public static final ModResource SNIFFER_SHANK = DUNGEONSDELIGHT.resource("sniffer_shank");
    public static final ModResource CHERRIES = ENVIRONMENTAL.registrableItem("cherries");

    public static final ModResource COTTON_SEEDS = ETCETERA.registrableItem("cotton_seeds");

    public static final ModResource COTTON_FLOWER = ETCETERA.registrableItem("cotton_flower");

    public static final ModResource BERRY_JAM = BnC.resource("sweet_berry_jam");
    public static final ModResource APPLE_JAM = BnC.resource("apple_jelly");

    public static final ModResource FAIRY_DUST = DOLTASTIC_ENCHANTMENTS.registrableItem("fairy_dust");
    public static final ModResource ANCIENT_BOOK = IE.registrableItem("ancient_book");

    public static final ModResource SEAHORSE_BUCKET = SPAWN.registrableItem("seahorse_bucket");
    public static final ModResource SEAHORSE = SPAWN.registrableEntity("seahorse");
    public static final ModResource WARPED_WART = JNE.registrableItem("warped_wart");
    public static final ModResource FOSSIL_FUEL = JNE.registrableItem("fossil_fuel");
    public static final ModResource STRIDITE = JNE.registrableItem("stridite");
    public static final ModResource NETHERITE_PLATING = JNE.registrableItem("netherite_plating");
    public static final ModResource NECROMIUM_PLATING = JNE.registrableItem("necromium_plating");

    public static final ModResource YUCCA_GATEAU = ATMOSPHERIC.registrableItem("yucca_gateau");
    public static final ModResource ORANGE = ATMOSPHERIC.registrableItem("orange");
    public static final ModResource BLOOD_ORANGE = ATMOSPHERIC.registrableItem("blood_orange");
    public static final ModResource DOLERITE = ATMOSPHERIC.registrableItem("dolerite");
    public static final ModResource CARMINE_HUSK = ATMOSPHERIC.registrableItem("carmine_husk");

    public static final ModResource SLABFISH = ENVIRONMENTAL.registrableEntity("slabfish");
    public static final ModResource MUSIC_DISC_SLABRAVE = ENVIRONMENTAL.registrableItem("music_disc_slabrave");

    public static final ModResource CHILLED = WINDSWEPT.resource("chilled");

    public static final ModResource SHALE = WINDSWEPT.registrableItem("shale");
    public static final ModResource STRIPPED_PINE_LOG = WINDSWEPT.registrableItem("stripped_pine_log");
    public static final ModResource STRIPPED_PINE_WOOD = WINDSWEPT.registrableItem("stripped_pine_wood");

    public static final ModResource ROSE_DYE = DYE_DEPOT.registrableItem("rose_dye");
    public static final ModResource MAROON_DYE = DYE_DEPOT.registrableItem("maroon_dye");
    public static final ModResource GINGER_DYE = DYE_DEPOT.registrableItem("ginger_dye");
    public static final ModResource TAN_DYE = DYE_DEPOT.registrableItem("tan_dye");
    public static final ModResource BEIGE_DYE = DYE_DEPOT.registrableItem("beige_dye");
    public static final ModResource CORAL_DYE = DYE_DEPOT.registrableItem("coral_dye");
    public static final ModResource OLIVE_DYE = DYE_DEPOT.registrableItem("olive_dye");
    public static final ModResource FOREST_DYE = DYE_DEPOT.registrableItem("forest_dye");
    public static final ModResource VERDANT_DYE = DYE_DEPOT.registrableItem("verdant_dye");
    public static final ModResource AMBER_DYE = DYE_DEPOT.registrableItem("amber_dye");
    public static final ModResource TEAL_DYE = DYE_DEPOT.registrableItem("teal_dye");
    public static final ModResource MINT_DYE = DYE_DEPOT.registrableItem("mint_dye");
    public static final ModResource AQUA_DYE = DYE_DEPOT.registrableItem("aqua_dye");
    public static final ModResource SLATE_DYE = DYE_DEPOT.registrableItem("slate_dye");
    public static final ModResource NAVY_DYE = DYE_DEPOT.registrableItem("navy_dye");
    public static final ModResource INDIGO_DYE = DYE_DEPOT.registrableItem("indigo_dye");

    public static final ModResource ARIDROCK = DARKERDEPTHS.registrableItem("aridrock");
    public static final ModResource DUSKROCK = DARKERDEPTHS.registrableItem("duskrock");
    public static final ModResource DARKSLATE = DARKERDEPTHS.registrableItem("darkslate");
    public static final ModResource GRIMESTONE = DARKERDEPTHS.registrableItem("grimestone");
    public static final ModResource GLOW_GRIME = DARKERDEPTHS.registrableItem("glow_grime");
    public static final ModResource FORSAKEN_BRONZE_INGOT = DARKERDEPTHS.registrableItem("forsaken_bronze_ingot");
    public static final ModResource FORSAKEN_BRONZE_SCRAP = DARKERDEPTHS.registrableItem("forsaken_bronze_scrap");



    public static ResourceLocation speciesAdv(int v, String postfix) {
        return SPECIES.rl("species/v%d/%s".formatted(v, postfix));
    }

    public record ModId(String id) {
        public boolean loaded() {
            return ModList.get().isLoaded(id);
        }

        public ResourceLocation rl(String path) {
            return ResourceLocation.fromNamespaceAndPath(id, path);
        }

        public MutableComponent translatable(String path) {
            return Component.translatable(path.formatted(id));
        }

        public ModLoadedCondition requiresLoaded() {
            return new ModLoadedCondition(id);
        }

        public ModResource resource(String path) {
            return new ModResource(rl(path));
        }

        public ModResource everycomp(String pre, String path) {
            return Consts.EVERYCOMP.resource("%s/%s/%s".formatted(pre, id, path));
        }

        public Item item(String path) {
            return RegUtil.item(rl(path));
        }

        public Block block(String path) {
            return RegUtil.block(rl(path));
        }

        public AdvancementKey advancement(String name) {
            return new AdvancementKey(this, "", name);
        }

        public AdvancementKey advancement(String category, String name) {
            return new AdvancementKey(this, category, name);
        }

        public ModResource registrableBlock(String path) {
            ModResource resource = resource(path);
            DummyItemsRegistry.DUMMY_BLOCKS.add(resource);
            return resource;
        }

        public ModResource registrableItem(String path) {
            ModResource resource = resource(path);
            DummyItemsRegistry.DUMMY_ITEMS.add(resource);
            return resource;
        }

        public ModResource registrableEntity(String path) {
            ModResource resource = resource(path);
            DummyItemsRegistry.DUMMY_ENTITIES.add(resource);
            return resource;
        }
    }

    public record ModResource(ResourceLocation loc) {
        public boolean exists() {
            return ModList.get().isLoaded(loc.getNamespace());
        }

        public Item item() {
            return RegUtil.item(loc);
        }

        public Block block() {
            return RegUtil.block(loc);
        }

        public EntityType<?> entity() {
            return RegUtil.entity(loc);
        }

        public Holder<Item> itemHolder() {
            return RegUtil.itemHolder(loc);
        }

        public Holder<Block> blockHolder() {
            return RegUtil.blockHolder(loc);
        }

        public <V> V as(Registry<V> register) {
            return register.get(loc);
        }

        public boolean is(Entity entity) {
            if (!exists()) return false;
            return RegUtil.entityId(entity.getType()).equals(loc());
        }

        public boolean is(ItemStack stack) {
            if (!exists()) return false;
            Item item = item();
            if (item == null) return false;
            return stack.is(item);
        }

        public boolean is(BlockState state) {
            if (!exists()) return false;
            Block block = block();
            if (block == null) return false;
            return state.is(block());
        }
    }
}
