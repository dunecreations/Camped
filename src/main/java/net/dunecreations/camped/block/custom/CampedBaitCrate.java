package net.dunecreations.camped.block.custom;

import net.dunecreations.camped.Camped;
import net.dunecreations.camped.item.CampedItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CampedBaitCrate {
    public static final DeferredRegister.Blocks BAITCRATE = DeferredRegister.createBlocks(Camped.MOD_ID);


    public static final DeferredBlock<Block> COMMON_BAIT_CRATE = BAITCRATE.register("common_bait_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.WOOD).strength(2.4F)));
    public static final DeferredBlock<Block> RARE_BAIT_CRATE = BAITCRATE.register("rare_bait_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).strength(2.4F)));
    public static final DeferredBlock<Block> EPIC_BAIT_CRATE = BAITCRATE.register("epic_bait_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).strength(2.4F)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BAITCRATE.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CampedItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BAITCRATE.register(eventBus);
    }
}
