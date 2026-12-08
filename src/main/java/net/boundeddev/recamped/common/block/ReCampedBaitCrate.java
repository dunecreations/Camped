package net.boundeddev.recamped.common.block;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.item.ReCampedItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ReCampedBaitCrate {
    public static final DeferredRegister.Blocks BAITCRATE = DeferredRegister.createBlocks(ReCamped.MOD_ID);


    public static final DeferredBlock<Block> WOODEN_BAIT_CRATE = registerBlock("wooden_bait_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.WOOD).strength(2.4F)));
    public static final DeferredBlock<Block> STONE_BAIT_CRATE = registerBlock("stone_bait_crate",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.STONE).strength(2.4F)));



    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BAITCRATE.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ReCampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BAITCRATE.register(eventBus);
    }
}
