package net.boundeddev.camped;

import net.boundeddev.camped.common.CampedCreativeModeTabs;
import net.boundeddev.camped.common.block.*;
import net.boundeddev.camped.common.block.plant.CampedPlantBlocks;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.boundeddev.camped.common.init.CampedFeatures;
import net.boundeddev.camped.common.item.*;
import net.boundeddev.camped.common.worldgen.CPOverworldRegion;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import terrablender.api.Regions;

@Mod(Camped.MOD_ID)
public class Camped {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "camped";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Camped(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        CampedItems.register(modEventBus);
        CampedCreativeModeTabs.register(modEventBus);
        CampedFishingBait.register(modEventBus);
        CampedBaitCrate.register(modEventBus);
        CampedFood.register(modEventBus);
        CampedFoodLike.register(modEventBus);
        CampedDrinks.register(modEventBus);
        CampedBurnableItem.register(modEventBus);
        CampedNaturalBlocks.regsiter(modEventBus);
        CampedBlocks.register(modEventBus);
        CampedSaplingBlocks.register(modEventBus);
        CampedFeatures.register(modEventBus);
        CampedPlantBlocks.register(modEventBus);
        CampedSeedItems.register(modEventBus);
        CampedFruits.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Regions.register(new CPOverworldRegion(ResourceLocation.fromNamespaceAndPath(MOD_ID, "aspen_forest_region"), 5));
        });
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(CampedBurnableItem.LANTERN_OIL);
            event.accept(CampedBurnableItem.SUNFLOWER_OIL);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
