package net.dunecreations.camped.item;

import net.dunecreations.camped.Camped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> LANTERN_OIL = ITEMS.register("lantern_oil",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FISHING_NET = ITEMS.register("fishing_net",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TWIG = ITEMS.register("twig",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
