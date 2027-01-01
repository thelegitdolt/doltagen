package com.dolt.doltagen;

import com.dolt.doltagen.core.data.DoltLootModifiersGen;
import com.dolt.doltagen.core.other.DoltDataUtils;
import com.dolt.doltagen.core.registry.DoltCriteriaTriggers;
import com.dolt.doltagen.core.registry.DoltLootConditions;
import com.dolt.doltagen.core.registry.DoltLootModifiers;
import com.dolt.doltagen.data.DoltAdvancements;
import com.dolt.doltagen.data.DoltRecipes;
import com.dolt.doltagen.data.client.DoltLangs;
import com.dolt.doltagen.data.client.DoltResourceRemolder;
import com.dolt.doltagen.data.recipes.create.*;
import com.dolt.doltagen.data.remolders.DoltLootDoer;
import com.dolt.doltagen.data.remolders.DoltRemolders;
import com.dolt.doltagen.data.tag.*;
import com.dolt.doltagen.other.DoltTrackedData;
import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Doltagen.MOD_ID)
public class Doltagen {
    public static final String MOD_ID = "doltagen";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Doltagen(IEventBus bus, ModContainer modContainer) {
        bus.addListener(this::commonSetup);
        bus.addListener(this::dataSetup);

        DoltCriteriaTriggers.TRIGGERS.register(bus);
        DoltLootConditions.LOOT_CONDITIONS.register(bus);
        DoltLootModifiers.LOOT_MODIFIERS.register(bus);
        DoltTrackedData.registerTrackedData();
    }

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static Component translatable(String s) {
        return Component.translatable(s.formatted(MOD_ID));
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DoltDataUtils.registerData();
        });
    }

    private void dataSetup(GatherDataEvent event) {
        var dataGen = event.getGenerator();

        RegistrySetBuilder registrySetBuilder = new RegistrySetBuilder();
        DatapackBuiltinEntriesProvider datapackProvider = new DatapackBuiltinEntriesProvider(event.getGenerator().getPackOutput(), event.getLookupProvider(), registrySetBuilder, Set.of(MOD_ID));
        CompletableFuture<HolderLookup.Provider> newProvider = datapackProvider.getRegistryProvider();

        boolean includeServer = event.includeServer();

        dataGen.addProvider(includeServer, datapackProvider);
        DoltBlockTags taggies = new DoltBlockTags(event);
        dataGen.addProvider(includeServer, taggies);
        dataGen.addProvider(includeServer, new DoltItemTags(event, taggies));
        dataGen.addProvider(includeServer, new DoltDamageTypeTags(event));
        dataGen.addProvider(includeServer, new DoltEntityTags(event));
        dataGen.addProvider(includeServer, new DoltLootModifiersGen(event));
        dataGen.addProvider(includeServer, new DoltDataMapsProvider(event));
        dataGen.addProvider(includeServer, new DoltRemolders(event));

        dataGen.addProvider(includeServer, new DoltLootDoer(event));
        //        dataGen.addProvider(includeServer, new DoltLootTables(event));
        dataGen.addProvider(includeServer, new DoltRecipes(event));

        dataGen.addProvider(includeServer, new DoltMechanicalCraftingRecipes(event));
        dataGen.addProvider(includeServer, new DoltItemInteractionRecipe(event));
        dataGen.addProvider(includeServer, new DoltCrushingRecipes(event));
        dataGen.addProvider(includeServer, new DoltMixingRecipes(event));
        dataGen.addProvider(includeServer, new DoltMillingRecipe(event));
        dataGen.addProvider(includeServer, DoltAdvancements.create(event, newProvider));

        boolean includeClient = event.includeClient();
        dataGen.addProvider(includeClient, new DoltResourceRemolder(event));
        dataGen.addProvider(includeClient, new DoltLangs(event));
    }
}
