package com.dolt.doltagen.core.mixin;

import com.farcr.nomansland.common.event.PathMakingEvents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PathMakingEvents.class)
public class PathMakingEventsMixin {
    @Inject(method = "onRightClickBlock", cancellable = true, at = @At("HEAD"))
    private static void sex(PlayerInteractEvent.RightClickBlock event, CallbackInfo ci) {
        Block block = event.getLevel().getBlockState(event.getPos()).getBlock();
        List<Block> umActuallyItsFine =
                List.of(Blocks.MYCELIUM, Blocks.PODZOL, Blocks.SAND, Blocks.RED_SAND, Blocks.DIRT,
                        Blocks.ROOTED_DIRT, Blocks.COARSE_DIRT);
        if (umActuallyItsFine.contains(block)) ci.cancel();
    }
}
