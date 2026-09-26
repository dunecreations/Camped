package net.bounded.camped.common.item;

import net.bounded.camped.Camped;
import net.bounded.camped.common.block.CampedBlocks;
import net.bounded.camped.common.block.CampedNaturalBlocks;
import net.bounded.camped.common.block.CampedBaitCrate;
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
                        //BLOCKS
                        output.accept(CampedNaturalBlocks.ASPEN_LOG.get());
                        output.accept(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get());
                        output.accept(CampedBlocks.ASPEN_PLANKS.get());
                        output.accept(CampedBlocks.ASPEN_SLAB.get());
                        output.accept(CampedBlocks.ASPEN_STAIRS.get());
                        output.accept(CampedBlocks.ASPEN_FENCE.get());
                        output.accept(CampedBlocks.ASPEN_DOOR.get());
                        output.accept(CampedBlocks.ASPEN_TRAPDOOR.get());

                        //ITEMS
                        output.accept(CampedBurnableItem.LANTERN_OIL.get());
                        output.accept(CampedBurnableItem.SUNFLOWER_OIL.get());
                        output.accept(CampedBurnableItem.OLIVE_OIL.get());
                        output.accept(CampedItems.FISHING_NET.get());
                        output.accept(CampedItems.TWIG.get());
                        output.accept(CampedItems.ROPE.get());
                        output.accept(CampedItems.WOODEN_BEER_MUG.get());
                    })).build());

    public static final Supplier<CreativeModeTab> CAMPED_BAIT = CREATIVE_MODE_TABS.register("camped_bait",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.camped.camped_crates"))
                    .icon(() -> new ItemStack(CampedFishingBait.WORM.get()))
                    .displayItems(((parameters, output) -> {
                        // BLOCKS
                        output.accept(CampedBaitCrate.WOODEN_BAIT_CRATE.get());
                        output.accept(CampedBaitCrate.STONE_BAIT_CRATE.get());

                        // ITEMS
                        output.accept(CampedFishingBait.WORM.get());
                    })).build());

    public static final Supplier<CreativeModeTab> CAMPED_EDIBLES = CREATIVE_MODE_TABS.register("camped_edibles",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.camped.camped_edibles"))
                    .icon(() -> new ItemStack(CampedFood.MARSHMALLOW_ON_A_TWIG.get()))
                    .displayItems(((parameters, output) -> {
                        // FOOD
                        output.accept(CampedFood.MARSHMALLOW.get());
                        output.accept(CampedFood.MARSHMALLOW_ON_A_TWIG.get());

                        // DRINK
                        output.accept(CampedFood.WOODEN_MUG_OF_BEER.get());
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
