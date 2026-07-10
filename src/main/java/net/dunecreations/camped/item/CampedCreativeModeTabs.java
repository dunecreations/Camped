package net.dunecreations.camped.item;

import net.dunecreations.camped.Camped;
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
                    .icon(() -> new ItemStack(CampedItems.LANTERN_OIL.get()))
                    .displayItems(((parameters, output) -> {
                        //ITEMS
                        output.accept(CampedItems.LANTERN_OIL);
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
