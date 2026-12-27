package com.dolt.doltagen.other;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.FluidEmiStack;

@EmiEntrypoint
public class DoltEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        registry.removeEmiStacks(stack -> stack instanceof FluidEmiStack);
    }
}
