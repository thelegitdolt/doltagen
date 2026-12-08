package com.dolt.doltagen.data.tag;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltEntityTags extends EntityTypeTagsProvider {
    public DoltEntityTags(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID, event.getExistingFileHelper());
    }

    protected void addTags(HolderLookup.Provider provider) {
    }
}
