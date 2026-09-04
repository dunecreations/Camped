package net.dunecreations.camped.item;

import net.dunecreations.camped.Camped;
import net.dunecreations.camped.block.custom.CampedBaitCrate;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class CampedCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Camped.MOD_ID);

    public static final Supplier<CreativeModeTab> CAMPED = CREATIVE_MODE_TABS.register("camped",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.camped.camped"))
                    .icon(() -> new ItemStack(CampedBurnableItem.LANTERN_OIL.get()))
                    .displayItems(((parameters, output) -> {
                        //ITEMS
                        output.accept(CampedBurnableItem.LANTERN_OIL);
                        output.accept(CampedBurnableItem.SUNFLOWER_OIL);
                        output.accept(CampedItems.FISHING_NET);
                        output.accept(CampedItems.TWIG);
                        output.accept(CampedItems.ROPE);
                        output.accept(CampedItems.WOODEN_BEER_MUG);
                    })).build());

    public static final Supplier<CreativeModeTab> CAMPED_BAIT = CREATIVE_MODE_TABS.register("camped_bait",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.camped.camped_crates"))
                    .icon(() -> new ItemStack(CampedFishingBait.WORM.get()))
                    .displayItems(((parameters, output) -> {
                        // BLOCKS
                        output.accept(CampedBaitCrate.COMMON_BAIT_CRATE);
                        output.accept(CampedBaitCrate.RARE_BAIT_CRATE);

                        // ITEMS
                        output.accept(CampedFishingBait.WORM);
                    })).build());

    public static final Supplier<CreativeModeTab> CAMPED_EDIBLES = CREATIVE_MODE_TABS.register("camped_edibles",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.camped.camped_edibles"))
                    .icon(() -> new ItemStack(CampedFood.MARSHMALLOW_ON_A_TWIG.get()))
                    .displayItems(((parameters, output) -> {
                        // FOOD
                        output.accept(CampedFood.MARSHMALLOW);
                        output.accept(CampedFood.MARSHMALLOW_ON_A_TWIG);

                        // DRINK
                        output.accept(CampedFood.WOODEN_MUG_OF_BEER);
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
