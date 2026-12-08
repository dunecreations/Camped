package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.item.special.ReCampedFoodProperties;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedFruits {
    public static final DeferredRegister.Items FRUITVEGGIEITEM = DeferredRegister.createItems(ReCamped.MOD_ID);

    public static final DeferredItem<Item> ORANGE = FRUITVEGGIEITEM.register("orange",
            () -> new Item(fruitItem(ReCampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> TOMATO = FRUITVEGGIEITEM.register("tomato",
            () -> new Item(fruitItem(ReCampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> CUCUMBER = FRUITVEGGIEITEM.register("cucumber",
            () -> new Item(fruitItem(ReCampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> PLUM = FRUITVEGGIEITEM.register("plum",
            () -> new Item(fruitItem(ReCampedFoodProperties.FRUIT)));

    private static Item.Properties fruitItem(FoodProperties foodProperties) {
        return new Item.Properties()
                .food(foodProperties);
    }


    public static void register(IEventBus eventBus) {
        FRUITVEGGIEITEM.register(eventBus);
    }
}
