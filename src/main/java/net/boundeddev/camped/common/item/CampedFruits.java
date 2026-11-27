package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.item.special.CampedFoodProperties;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFruits {
    public static final DeferredRegister.Items FRUITITEM = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> ORANGE = FRUITITEM.register("orange",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> TOMATO = FRUITITEM.register("tomato",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));
    public static final DeferredItem<Item> CUCUMBER = FRUITITEM.register("cucumber",
            () -> new Item(fruitItem(CampedFoodProperties.FRUIT)));

    private static final Item.Properties fruitItem(FoodProperties foodProperties) {
        return new Item.Properties()
                .food(foodProperties);
    }
}
