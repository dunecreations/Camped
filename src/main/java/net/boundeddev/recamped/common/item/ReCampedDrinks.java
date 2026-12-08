package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.item.special.ReCampedFoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedDrinks {
    public static final DeferredRegister.Items DRINK = DeferredRegister.createItems(ReCamped.MOD_ID);

    public static final DeferredItem<Item> WOODEN_MUG_OF_BEER = DRINK.register(
            "wooden_mug_of_beer",
            () -> new DefaultDrinkProvider(new Item.Properties()
                    .food(ReCampedFoodProperties.ALCHOHOL)
                    .stacksTo(1)));


    public static void register(IEventBus eventBus) {
        DRINK.register(eventBus);
    }
}
