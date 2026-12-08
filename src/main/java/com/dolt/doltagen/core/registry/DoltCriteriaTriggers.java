package com.dolt.doltagen.core.registry;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.advancements.BreakBlockTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DoltCriteriaTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister.create(Registries.TRIGGER_TYPE, Doltagen.MOD_ID);

    public static final DeferredHolder<CriterionTrigger<?>, BreakBlockTrigger> BREAK_BLOCK = TRIGGERS.register("player_break_block", BreakBlockTrigger::new);
}
