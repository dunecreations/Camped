package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedBurnableItem {
    public static final DeferredRegister.Items BURNABLEITEM = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> LANTERN_OIL = BURNABLEITEM.register(
            "lantern_oil",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SUNFLOWER_OIL = BURNABLEITEM.register(
            "sunflower_oil",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> OLIVE_OIL = BURNABLEITEM.register(
            "olive_oil",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        BURNABLEITEM.register(eventBus);
    }
}
