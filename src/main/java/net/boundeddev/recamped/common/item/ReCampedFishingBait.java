package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.ReCamped;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedFishingBait {
    public static final DeferredRegister.Items BAIT = DeferredRegister.createItems(ReCamped.MOD_ID);

//  Common
    public static final DeferredItem<Item> WORM = BAIT.register(
            "worm",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BEETLE = BAIT.register(
            "beetle",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HOUSEFLY = BAIT.register(
            "housefly",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGGOT = BAIT.register(
            "maggot",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SEAWEED = BAIT.register(
            "seaweed",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MINNOW = BAIT.register(
            "minnow",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FISH_HEAD = BAIT.register(
            "fish_head",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRICKET = BAIT.register(
            "cricket",
            () -> new Item(new Item.Properties()));

//  Spider
    public static final DeferredItem<Item> SPIDER = BAIT.register(
            "spider",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CAVE_SPIDER = BAIT.register(
            "cave_spider",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TARANTULA = BAIT.register(
            "tarantula",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WOLF_SPIDER = BAIT.register(
            "wolf_spider",
            () -> new Item(new Item.Properties()));

//  Rare
    public static final DeferredItem<Item> BAT = BAIT.register(
            "bat",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FISH_EGGS = BAIT.register(
            "fish_eggs",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        BAIT.register(eventBus);
    }
}
