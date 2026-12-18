package com.dolt.doltagen.data.tag;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.other.DoltTrackedData;
import com.dolt.doltagen.utils.Consts;
import com.simibubi.create.AllDamageTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class DoltDamageTypeTags extends DamageTypeTagsProvider {
    public DoltDamageTypeTags(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), Doltagen.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(DoltTags.DamageTypes.IS_CRUSH).addOptional(Consts.CREATE.rl("crush"));
    }
}
