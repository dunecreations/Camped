package net.boundeddev.camped;

import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.plant.CampedPlantBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Camped.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Camped.MOD_ID, value = Dist.CLIENT)
public class CampedClient {
    public CampedClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        Camped.LOGGER.info("HELLO FROM CLIENT SETUP");
        Camped.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());

        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(CampedBlocks.ASPEN_DOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(CampedBlocks.ASPEN_TRAPDOOR.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(CampedNaturalBlocks.ASPEN_LEAVES.get(), RenderType.cutout());

            ItemBlockRenderTypes.setRenderLayer(CampedPlantBlocks.SPRING_ONIONS.get(), RenderType.cutout());
        });
    }
}
