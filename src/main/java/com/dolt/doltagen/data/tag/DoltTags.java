package com.dolt.doltagen.data.tag;

import com.dolt.doltagen.Doltagen;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;

public class DoltTags {
    public static class Items {
        public static final TagKey<Item> WHOLE_MEATS = cTag("foods/whole_meats");

        private static TagKey<Item> tag(String path) {
            return TagKey.create(Registries.ITEM, Doltagen.rl(path));
        }

        private static TagKey<Item> cTag(String path) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", path));
        }
    }

    public static class DamageTypes {
        public static final TagKey<DamageType> IS_CRUSH = tag("is_crush");

        private static TagKey<DamageType> externalDamageTypeTag(String modId, String path) {
            return TagUtil.damageTypeTag(modId, path);
        }

        private static TagKey<DamageType> tag(String path) {
            return TagUtil.damageTypeTag(Doltagen.MOD_ID, path);
        }
    }

    public static class Entity {
        private static TagKey<EntityType<?>> entityTag(String path) {
            return TagUtil.entityTypeTag(Doltagen.MOD_ID, path);
        }
    }


    public static class Blocks {
        private static TagKey<Block> blockTag(String path) {
            return externalBlockTag(Doltagen.MOD_ID, path);
        }

        private static TagKey<Block> externalBlockTag(String modId, String path) {
            return TagUtil.blockTag(modId, path);
        }

    }
}
