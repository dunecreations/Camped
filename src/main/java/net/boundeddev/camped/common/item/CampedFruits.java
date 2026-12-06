package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.item.special.CampedFoodProperties;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFruits {
    public static final DeferredRegister.Items FRUITVEGGIEITEM = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> ORANGE = FRUITVEGGIEITEM.register("orange",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> TOMATO = FRUITVEGGIEITEM.register("tomato",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> CUCUMBER = FRUITVEGGIEITEM.register("cucumber",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> PLUM = FRUITVEGGIEITEM.register("plum",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));

    private static Item.Properties fruitItem(FoodProperties foodProperties) {
        return new Item.Properties()
                .food(foodProperties);
    }


    public static void register(IEventBus eventBus) {
        FRUITVEGGIEITEM.register(eventBus);
    }
}
