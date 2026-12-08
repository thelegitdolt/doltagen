package com.dolt.doltagen.data;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.loading.DatagenModLoader;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = Doltagen.MOD_ID)
public class DummyItemsRegistry {
    public static final List<Consts.ModResource> DUMMY_ITEMS = new ArrayList<>();
    public static final List<Consts.ModResource> DUMMY_BLOCKS = new ArrayList<>();
    public static final List<Consts.ModResource> DUMMY_ENTITIES = new ArrayList<>();

    @SubscribeEvent
    public static void registerDummies(RegisterEvent event) {
        Consts.SEAHORSE.block();
        if (DatagenModLoader.isRunningDataGen()) {
            DUMMY_ITEMS.forEach(resource -> {
                event.register(Registries.ITEM, reg -> reg.register(resource.loc(), new Item(new Item.Properties())));
            });
            DUMMY_BLOCKS.forEach(resource -> {
                event.register(Registries.BLOCK, reg -> reg.register(resource.loc(), new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE))));
            });
            DUMMY_ENTITIES.forEach(resource -> {
                event.register(Registries.ENTITY_TYPE, reg -> reg.register(resource.loc(),
                        EntityType.Builder.<Zombie>of(Zombie::new, MobCategory.MONSTER)
                                .sized(0.6F, 1.95F)
                                .eyeHeight(1.74F)
                                .passengerAttachments(2.0125F)
                                .ridingOffset(-0.7F)
                                .clientTrackingRange(8).build(resource.loc().getPath())
                ));
            });
        }
    }
}
