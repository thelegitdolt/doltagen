package com.dolt.doltagen.data.remolders;

import com.dolt.doltagen.Doltagen;
import com.dolt.doltagen.data.DoltAdvancements;
import com.dolt.doltagen.utils.AdvancementKey;
import com.dolt.doltagen.utils.Consts;
import com.dolt.doltagen.utils.DoltStringUtil;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import com.teamabnormals.blueprint.common.remolder.util.AdvancementRemolders;
import com.teamabnormals.blueprint.core.util.modification.selection.selectors.NamesResourceSelector;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Arrays;

public class DoltRemolders extends RemolderProvider {
    public DoltRemolders(GatherDataEvent event) {
        super(Doltagen.MOD_ID, PackOutput.Target.DATA_PACK, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        registerAdvancementRemolders(provider);
    }

    public static final AdvancementKey MINE_DIAMOND = Consts.MINECRAFT.advancement("story", "mine_diamond");
    public static final AdvancementKey SMELT_IRON = Consts.MINECRAFT.advancement("story", "smelt_iron");
    public static final AdvancementKey FORM_OBSIDIAN = Consts.MINECRAFT.advancement("story", "form_obsidian");
    public static final AdvancementKey FOLLOW_ENDER_EYE = Consts.MINECRAFT.advancement("story", "follow_ender_eye");

    public static final AdvancementKey APPLY_COLOR_RUNE = Consts.QUARK.advancement("content", "apply_color_rune");

    public static final AdvancementKey QUARTZ_LIKES = Consts.SUBTERROUS.advancement("obtain_geode_crystals");
    public static final AdvancementKey ENTER_ROOTWOOD_THICKET = Consts.SUBTERROUS.advancement("enter_rootwood_thicket");
    public static final AdvancementKey ENTER_REDSTONE_CAVES = Consts.SUBTERROUS.advancement("enter_redstone_caves");
    public static final AdvancementKey ENTER_DWELLING = Consts.SUBTERROUS.advancement("enter_dwelling");
    public static final AdvancementKey CLAD_TOOL = Consts.SUBTERROUS.advancement("clad_tool");
    public static final AdvancementKey OBTAIN_RAW_WOLFRAM = Consts.SUBTERROUS.advancement("obtain_raw_wolfram");
    public static final AdvancementKey THROWING_PICK = Consts.SUBTERROUS.advancement("throw_throwing_pick_above");

    public static final AdvancementKey SMELT_COPPER = Consts.CAVERNS_AND_CHASMS.advancement("adventure", "smelt_copper");
    public static final AdvancementKey STORY_ROOT = Consts.MINECRAFT.advancement("story", "root");

    public static final AdvancementKey UNENCHANTER = Consts.SUPPLEMENTARIES.advancement("story", "unenchanter");

    public static final AdvancementKey LEAD_TO_DUST = Consts.OREGANIZED.advancement("story", "lead_to_dust");
    public static final AdvancementKey ELECTRUM_GEAR = Consts.OREGANIZED.advancement("story", "electrum_gear");
    public static final AdvancementKey TERMINAL_VELOCITY = Consts.OREGANIZED.advancement("adventure", "terminal_velocity");

    public static final AdvancementKey UPGRADE_TOOLS = Consts.MINECRAFT.advancement("story", "upgrade_tools");
    public static final AdvancementKey ADVENTURE_ROOT = Consts.MINECRAFT.advancement("adventure", "root");
    public static final AdvancementKey MINE_STONE = Consts.MINECRAFT.advancement("story", "mine_stone");
    public static final AdvancementKey KILL_MOB_NEAR_SCULK_CATALYST = Consts.MINECRAFT.advancement("adventure", "kill_mob_near_sculk_catalyst");

    public static final AdvancementKey BACKPACK_SLABFISH = Consts.ENVIRONMENTAL.advancement("husbandry", "backpack_slabfish");
    public static final AdvancementKey TAME_ALL_SLABFISH = Consts.ENVIRONMENTAL.advancement("husbandry", "tame_all_slabfish");


    public void registerAdvancementRemolders(HolderLookup.Provider provider) {
        var mining = AdvancementRemolders.replaceParent(DoltAdvancements.MINING_ROOT.loc());
        var tin = AdvancementRemolders.replaceParent(DoltAdvancements.MINE_TIN.loc());
        var lead = AdvancementRemolders.replaceParent(LEAD_TO_DUST.loc());
        var diamond = AdvancementRemolders.replaceParent(MINE_DIAMOND.loc());
        var electrum = AdvancementRemolders.replaceParent(DoltAdvancements.OBTAIN_ELECTRUM.loc());
        var backpackSlabfish = AdvancementRemolders.replaceParent(BACKPACK_SLABFISH.loc());
        var iron = AdvancementRemolders.replaceParent(SMELT_IRON.loc());

        var adventure = AdvancementRemolders.replaceParent(ADVENTURE_ROOT.loc());


        this.advancement("new_mining_tab",
                QUARTZ_LIKES.loc(), ENTER_DWELLING.loc(), ENTER_ROOTWOOD_THICKET.loc(), ENTER_REDSTONE_CAVES.loc(), CLAD_TOOL.loc(), THROWING_PICK.loc(), OBTAIN_RAW_WOLFRAM.loc(),
                Consts.CAVERNS_AND_CHASMS.rl("adventure/smelt_copper"),
                LEAD_TO_DUST.loc(),
                SMELT_IRON.loc(),
                Consts.CAVERNS_AND_CHASMS.rl("adventure/copy_music_disc"),
                Consts.speciesAdv(1, "break_limpet"),
                Consts.MINECRAFT.rl("nether/obtain_ancient_debris")
        ).remolder(mining);

        this.advancement("supp/unenchanter", UNENCHANTER.loc()).remolder(adventure);

        this.advancement("do_iron",
                APPLY_COLOR_RUNE.loc()
        ).remolder(iron);

        this.advancement("diamond_progression",
                FORM_OBSIDIAN.loc(), FOLLOW_ENDER_EYE.loc()
        ).remolder(diamond);
        this.advancement("diamonds_new",
                MINE_DIAMOND.loc()
        ).remolder(AdvancementRemolders.replaceParent(DoltAdvancements.FIND_IRONLIKE_TOOL.loc()));

        this.advancement("tin_stuff", Consts.CAVERNS_AND_CHASMS.rl("adventure/find_monolith")).remolder(tin);
        this.advancement("lead_stuff", DoltStringUtil.strings(str -> Consts.OREGANIZED.rl("story/" + str),"like_the_romans", "melting_point")).remolder(lead);

        this.advancement("electrum_stuff", TERMINAL_VELOCITY.loc(), ELECTRUM_GEAR.loc()).remolder(electrum);
        this.advancement("electrum_stuff", TERMINAL_VELOCITY.loc(), ELECTRUM_GEAR.loc()).remolder(electrum);
        this.advancement("tame_all_slabfish", TAME_ALL_SLABFISH.loc()).remolder(backpackSlabfish);

        this.changeDesc(UPGRADE_TOOLS);
        this.changeTitleDesc(STORY_ROOT);
        this.changeTitleDescFrame(MINE_STONE, Items.STONE);
        this.changeTitle(ELECTRUM_GEAR);
        this.changeTitle(SMELT_COPPER);
        this.changeFrame(KILL_MOB_NEAR_SCULK_CATALYST, AdvancementType.GOAL);
    }



    public RemolderProvider.Entry advancement(String name, ResourceLocation... location) {
        String nm = "advancement/" + name;
        if (location.length == 0) {
            return this.entry(nm).path(nm);
        }

        return this.entry(nm).path(new NamesResourceSelector(Arrays.stream(location).map(rl->rl.withPrefix("advancement/")).toArray(ResourceLocation[]::new)));
    }

    private void changeTitleDesc(AdvancementKey key) {
        var changer = AdvancementRemolders.remoldDisplayInfo()
                .description(Component.translatable("advancements.doltagen.remolded.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name())))
                .title(Component.translatable("advancements.doltagen.remolded.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name()))).build();
        this.advancement(key.loc().getPath()).path(new NamesResourceSelector(key.realPath())).remolder(changer);
    }

    private void changeTitleDescFrame(AdvancementKey key, ItemLike itemLike) {
        var changer = AdvancementRemolders.remoldDisplayInfo()
                .description(Component.translatable("advancements.doltagen.remolded.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name())))
                .title(Component.translatable("advancements.doltagen.remolded.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name())))
                .icon(itemLike.asItem().getDefaultInstance()).build();
        this.advancement(key.loc().getPath()).path(new NamesResourceSelector(key.realPath())).remolder(changer);
    }

    private void changeDesc(AdvancementKey key) {
        var descChanger = AdvancementRemolders.remoldDisplayInfo().description(Component
                .translatable("advancements.doltagen.remolded.%s.%s.%s.description".formatted(key.modid().id(), key.category(), key.name()))).build();
        this.advancement(key.loc().getPath()).path(new NamesResourceSelector(key.realPath())).remolder(descChanger);
    }

    private void changeFrame(AdvancementKey key, AdvancementType newType) {
        var typeChanger = AdvancementRemolders.remoldDisplayInfo().type(newType).build();
        this.advancement(key.loc().getPath()).path(new NamesResourceSelector(key.realPath())).remolder(typeChanger);
    }

    private void changeTitle(AdvancementKey key) {
        var nameChanger = AdvancementRemolders.remoldDisplayInfo().title(Component
                .translatable("advancements.doltagen.remolded.%s.%s.%s.title".formatted(key.modid().id(), key.category(), key.name()))).build();
        this.advancement(key.loc().getPath()).path(new NamesResourceSelector(key.realPath())).remolder(nameChanger);
    }
}
