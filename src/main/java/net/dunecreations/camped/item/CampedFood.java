package net.dunecreations.camped.item;

import net.dunecreations.camped.Camped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFood {
    public static final DeferredRegister.Items EDIBLE = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> MARSHMALLOW = EDIBLE.register("marshmallow",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MARSHMALLOW_ON_A_TWIG = EDIBLE.register("marshmallow_on_a_twig",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        EDIBLE.register(eventBus);
    }
}
