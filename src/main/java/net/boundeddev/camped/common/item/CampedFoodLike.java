package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFoodLike {
    public static final DeferredRegister.Items FOODLIKE = DeferredRegister.createItems(Camped.MOD_ID);

    /* JAM */
    public static final DeferredItem<Item> EMPTY_JAM_JAR = FOODLIKE.register(
            "empty_jam_jar",
            () -> new Item(new Item.Properties())
    );
    public static final DeferredItem<Item> JAR_OF_APPLE_JAM = FOODLIKE.register(
            "apple_jam",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        FOODLIKE.register(eventBus);
    }
}
