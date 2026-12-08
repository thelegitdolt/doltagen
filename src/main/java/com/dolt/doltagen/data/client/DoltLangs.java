package com.dolt.doltagen.data.client;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.data.DoltAdvancements;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltLangs extends LanguageProvider {
    public DoltLangs(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), Doltagen.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        advancement(DoltAdvancements.KILL_SEAHORSE_JOCKEY, "Water Horse Adventure", "Slay an elusive Seahorse Jockey");
    }

    private void advancement(DoltAdvancements.AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(Doltagen.MOD_ID, key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.desc".formatted(Doltagen.MOD_ID, key.category(), key.name()), desc);
    }
}
