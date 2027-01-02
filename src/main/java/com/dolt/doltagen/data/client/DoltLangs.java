package com.dolt.doltagen.data.client;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.data.DoltAdvancements;
import com.dolt.doltagen.data.remolders.DoltRemolders;
import com.dolt.doltagen.utils.AdvancementKey;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DoltLangs extends LanguageProvider {
    public DoltLangs(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), Doltagen.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        advancement(DoltAdvancements.KILL_SEAHORSE_JOCKEY, "Water Horse Adventure", "Slay an elusive Seahorse Jockey");
        advancement(DoltAdvancements.SLABRAVE, "Slabrave", "Feed a music disc to a Slabfish to start a Slabrave");

        advancement(DoltAdvancements.FIND_IRONLIKE_TOOL, "The ??? Age", "It seems that copper is also sturdy enough to mine diamond ores if you treat it well enough.");
        advancement(DoltAdvancements.FIND_MECH_PRESS, "Freedom of the Press", "Jumpstart the Industrial Revolution by crafting a Mechanical Press");
        advancement(DoltAdvancements.FIND_WHEAT_SEED, "Seeds of Progress", "Break fibers with a hoe to obtain wheat seeds. Now that you've discovered agriculture, there's no turning back... the age of man has begun.");

        advancement(DoltAdvancements.MINING_ROOT, "Mining", "Beneath there are caverns... and chasms");
        advancement(DoltAdvancements.MINE_TIN, "Fascinating Natural Phenomena", "Excavate an oddly shaped vein of tin ore. Could it be pointing to something...?");
        advancement(DoltAdvancements.OBTAIN_ELECTRUM, "Electrumdynamix", "Infuse molten metal with the power of speed to create an electrum ingot");

        remoldedAdvDesc(DoltRemolders.UPGRADE_TOOLS, "Construct your first ever pickaxe with no other pickaxes to make beforehand! Press L for more revelations");
        remoldedAdv(DoltRemolders.MINE_STONE, "Rock & Stone", "Mine a stone block with your bare hands");
        remoldedAdv(DoltRemolders.STORY_ROOT, "Dolt Modpack How", "A world of pain and suffering awaits!");
        remoldedAdvTitle(DoltRemolders.ELECTRUM_GEAR, "Electrumman Adventures");
        remoldedAdvTitle(DoltRemolders.SMELT_COPPER, "Cop a Feel");
    }

    private void remoldedAdv(AdvancementKey key, String title, String desc) {
        this.add("advancements.doltagen.remolded.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name()), title);
        this.add("advancements.doltagen.remolded.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name()), desc);
    }

    private void remoldedAdvDesc(AdvancementKey key, String desc) {
        this.add("advancements.doltagen.remolded.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name()), desc);
    }

    private void remoldedAdvTitle(AdvancementKey key, String title) {
        this.add("advancements.doltagen.remolded.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name()), title);
    }

    private void advancement(AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name()), desc);
    }
}
