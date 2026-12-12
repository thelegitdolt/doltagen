package com.dolt.doltagen.data.tag;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.utils.Consts;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltItemTags extends ItemTagsProvider {
    public DoltItemTags(GatherDataEvent event, BlockTagsProvider provider) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), provider.contentsGetter(), Doltagen.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(DoltTags.Items.WHOLE_MEATS)
                .add(Items.BEEF, Items.RABBIT, Items.PORKCHOP, Items.CHICKEN, Items.MUTTON)
                .addOptional(Consts.SNIFFER_SHANK.loc())
                .addOptional(Consts.DUCK.loc())
                .addOptional(Consts.VENISON.loc())
                .addOptional(Consts.TURKEY.loc());
    }
}
