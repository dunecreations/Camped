package net.boundeddev.recamped;

import net.boundeddev.recamped.common.ReCampedCreativeModeTabs;
import net.boundeddev.recamped.common.block.*;
import net.boundeddev.recamped.common.block.plant.ReCampedPlantBlocks;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.boundeddev.recamped.common.init.ReCampedFeatures;
import net.boundeddev.recamped.common.item.*;
import net.boundeddev.recamped.common.worldgen.RCPOverworldRegion;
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

@Mod(ReCamped.MOD_ID)
public class ReCamped {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "recamped";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ReCamped(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ReCampedItems.register(modEventBus);
        ReCampedCreativeModeTabs.register(modEventBus);
        ReCampedFishingBait.register(modEventBus);
        ReCampedBaitCrate.register(modEventBus);
        ReCampedFood.register(modEventBus);
        ReCampedFoodLike.register(modEventBus);
        ReCampedDrinks.register(modEventBus);
        ReCampedBurnableItem.register(modEventBus);
        ReCampedNaturalBlocks.regsiter(modEventBus);
        ReCampedBlocks.register(modEventBus);
        ReCampedSaplingBlocks.register(modEventBus);
        ReCampedFeatures.register(modEventBus);
        ReCampedPlantBlocks.register(modEventBus);
        ReCampedSeedItems.register(modEventBus);
        ReCampedFruits.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Regions.register(new RCPOverworldRegion(ResourceLocation.fromNamespaceAndPath(MOD_ID, "aspen_forest_region"), 5));
        });
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ReCampedBurnableItem.LANTERN_OIL);
            event.accept(ReCampedBurnableItem.SUNFLOWER_OIL);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
