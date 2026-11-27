package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedItems {
    public static final DeferredRegister.Items CAMPITEMS = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> FISHING_NET = CAMPITEMS.register(
            "fishing_net",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TWIG = CAMPITEMS.register(
            "twig",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ROPE = CAMPITEMS.register(
            "rope",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WOODEN_BEER_MUG = CAMPITEMS.register(
            "wooden_beer_mug",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        CAMPITEMS.register(eventBus);
    }
}
