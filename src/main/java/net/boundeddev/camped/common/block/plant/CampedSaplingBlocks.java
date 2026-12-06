package net.boundeddev.camped.common.block.plant;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.item.CampedItems;
import net.boundeddev.camped.common.worldgen.tree.CampedTreeGrowers;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CampedSaplingBlocks {
    public static final DeferredRegister.Blocks SAPLINGBLOCK = DeferredRegister.createBlocks(Camped.MOD_ID);

    public static final DeferredBlock<Block> ASPEN_SAPLING = registerSaplingBlock("aspen_sapling",
            () -> new SaplingBlock(CampedTreeGrowers.ASPEN, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
    public static final DeferredBlock<Block> RED_OAK_SAPLING = registerSaplingBlock("red_oak_sapling",
            () -> new SaplingBlock(CampedTreeGrowers.RED_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> AUTUMN_OAK_SAPLING = registerSaplingBlock("autumn_oak_sapling",
            () -> new SaplingBlock(CampedTreeGrowers.AUTUMN_OAK, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)));
    public static final DeferredBlock<Block> GOLDEN_BIRCH_SAPLING = registerSaplingBlock("golden_birch_sapling",
            () -> new SaplingBlock(CampedTreeGrowers.GOLDEN_BIRCH, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));

/**
    public static final DeferredBlock<Block> GOLDEN_BIRCH_SAPLING = registerBlock("golden_birch_sapling",
            () -> new DualGrowerSaplingBlock(CampedTreeGrowers.GOLDEN_BIRCH, CampedTreeGrowers.DARK_GOLDEN_BIRCH, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_SAPLING)));
**/


    private static <T extends Block> DeferredBlock<T> registerSaplingBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = SAPLINGBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        SAPLINGBLOCK.register(eventBus);
    }
}
