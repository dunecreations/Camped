package net.boundeddev.camped.common.item;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.plant.CampedPlantBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedSeedItems {
    public static final DeferredRegister.Items SEED = DeferredRegister.createItems(Camped.MOD_ID);

    public static final DeferredItem<Item> SPRING_ONIONS_SEEDS = SEED.registerItem(
            "spring_onions_seeds",
            (properties) -> new BlockItem(CampedPlantBlocks.SPRING_ONIONS.get(), properties));


    public static void register(IEventBus eventBus) {
        SEED.register(eventBus);
    }
}
