package com.dolt.doltagen.advancements;

import com.dolt.doltagen.core.registry.DoltCriteriaTriggers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.BlockPredicate;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;

import java.util.Optional;

public class BreakBlockTrigger extends SimpleCriterionTrigger<BreakBlockTrigger.TriggerInstance> {
    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, BlockPos pos) {
        this.trigger(player, trigger -> {
            boolean hasCorrectTools = player.hasCorrectToolForDrops(player.level().getBlockState(pos), player.level(), pos);
            boolean playerMatch = trigger.player.map(pred -> pred.matches(EntityPredicate.createContext(player, player))).orElse(true);
            boolean blockMatch = trigger.blockPredicate.map(pred -> pred.matches((ServerLevel) player.level(), pos)).orElse(true);
            return playerMatch && blockMatch && hasCorrectTools;
        });
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<BlockPredicate> blockPredicate) implements SimpleInstance {
        public static final Codec<BreakBlockTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((inst) -> inst.group(
                    EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
                    BlockPredicate.CODEC.optionalFieldOf("block").forGetter(TriggerInstance::blockPredicate)
                ).apply(inst, BreakBlockTrigger.TriggerInstance::new));

        public static Criterion<BreakBlockTrigger.TriggerInstance> breakBlock(Block... block) {
            return DoltCriteriaTriggers.BREAK_BLOCK.get().createCriterion(new TriggerInstance(Optional.empty(), Optional.of(BlockPredicate.Builder.block().of(block).build())));
        }
    }
}
