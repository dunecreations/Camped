package net.boundeddev.recamped.common.item;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.plant.ReCampedPlantBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedSeedItems {
    public static final DeferredRegister.Items SEED = DeferredRegister.createItems(ReCamped.MOD_ID);

    public static final DeferredItem<Item> SPRING_ONIONS_SEEDS = SEED.registerItem(
            "spring_onions_seeds",
            (properties) -> new BlockItem(ReCampedPlantBlocks.SPRING_ONIONS.get(), properties));


    public static void register(IEventBus eventBus) {
        SEED.register(eventBus);
    }
}
