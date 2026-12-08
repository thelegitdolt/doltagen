package com.dolt.doltagen.data.tag;

import com.dolt.doltagen.Doltagen;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryFixedCodec;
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
    }

    public static class DamageTypes {
        private static TagKey<DamageType> externalDamageTypeTag(String modId, String path) {
            return TagUtil.damageTypeTag(modId, path);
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
