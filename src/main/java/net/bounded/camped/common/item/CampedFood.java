package net.bounded.camped.common.item;

import net.bounded.camped.Camped;
import net.bounded.camped.common.item.special.CampedFoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFood {
    public static final DeferredRegister.Items EDIBLE = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> MARSHMALLOW = EDIBLE.register("marshmallow",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.SWEET)));
    public static final DeferredItem<Item> MARSHMALLOW_ON_A_TWIG = EDIBLE.register("marshmallow_on_a_twig",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.SWEET_TWO)));

    public static final DeferredItem<Item> WOODEN_MUG_OF_BEER = EDIBLE.register("wooden_mug_of_beer",
            () -> new WoodenMugOfBeerItem(new Item.Properties()
                    .food(CampedFoodProperties.ALCHOHOL)
                    .stacksTo(1)));


    public static void register(IEventBus eventBus) {
        EDIBLE.register(eventBus);
    }
}
