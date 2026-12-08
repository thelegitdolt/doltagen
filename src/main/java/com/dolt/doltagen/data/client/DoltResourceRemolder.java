package com.dolt.doltagen.data.client;

import com.dolt.doltagen.Doltagen;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltResourceRemolder extends RemolderProvider {
    public DoltResourceRemolder(GatherDataEvent event) {
        super(Doltagen.MOD_ID, PackOutput.Target.RESOURCE_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
    }
}