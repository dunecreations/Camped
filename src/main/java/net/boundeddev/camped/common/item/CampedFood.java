package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.item.special.CampedFoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFood {
    public static final DeferredRegister.Items EDIBLE = DeferredRegister.createItems(Camped.MOD_ID);

    /* RAW MEAT */
    public static final DeferredItem<Item> BEAR = EDIBLE.register(
            "raw_bear",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.RAW_COMMON_MEAT)));
    public static final DeferredItem<Item> FOX = EDIBLE.register(
            "raw_fox",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.RAW_COMMON_MEAT)));

    /* COOKED MEAT */
    public static final DeferredItem<Item> COOKED_BEAR = EDIBLE.register(
            "cooked_bear",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.COOKED_COMMON_MEAT))
    );
    public static final DeferredItem<Item> COOKED_FOX = EDIBLE.register(
            "cooked_fox",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.COOKED_COMMON_MEAT))
    );

    /* SWEETS */
    public static final DeferredItem<Item> MARSHMALLOW = EDIBLE.register(
            "marshmallow",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.SWEET)));
    public static final DeferredItem<Item> MARSHMALLOW_ON_A_TWIG = EDIBLE.register(
            "marshmallow_on_a_twig",
            () -> new Item(new Item.Properties()
                    .food(CampedFoodProperties.SWEET_TWO)));


    public static void register(IEventBus eventBus) {
        EDIBLE.register(eventBus);
    }
}
