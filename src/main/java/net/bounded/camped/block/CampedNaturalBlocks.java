package net.bounded.camped.block;

import net.bounded.camped.Camped;
import net.bounded.camped.block.noted.CPFlammableRotatedPillarBlock;
import net.bounded.camped.item.CampedItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CampedNaturalBlocks {
    public static final DeferredRegister.Blocks NATURALBLOCKS = DeferredRegister.createBlocks(Camped.MOD_ID);

    public static final DeferredBlock<Block> ASPEN_LOG = registerNaturalBlock("aspen_log",
            () -> new CPFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_LOG)));
    public static final DeferredBlock<Block> STRIPPED_ASPEN_LOG = registerNaturalBlock("stripped_aspen_log",
            () -> new CPFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BIRCH_LOG)));
    public static final DeferredBlock<Block> ASPEN_WOOD = registerNaturalBlock("aspen_wood",
            () -> new CPFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_WOOD)));
    public static final DeferredBlock<Block> STRIPPED_ASPEN_WOOD = registerNaturalBlock("stripped_aspen_wood",
            () -> new CPFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BIRCH_WOOD)));


    private static <T extends Block> DeferredBlock<T> registerNaturalBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = NATURALBLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }
    public static void regsiter(IEventBus eventBus) {
        NATURALBLOCKS.register(eventBus);
    }
}
