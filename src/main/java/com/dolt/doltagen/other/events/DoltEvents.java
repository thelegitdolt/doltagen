package com.dolt.doltagen.other.events;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.core.registry.DoltCriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = Doltagen.MOD_ID)
public class DoltEvents {
    @SubscribeEvent
    public static void sex(BlockEvent.BreakEvent event) {
        if (event.getPlayer() instanceof ServerPlayer player) {
            BlockPos pos = event.getPos();
            DoltCriteriaTriggers.BREAK_BLOCK.get().trigger(player, pos);
        }
    }
}
