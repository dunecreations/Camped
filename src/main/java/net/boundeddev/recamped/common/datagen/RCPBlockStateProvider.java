package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.block.ReCampedBlocks;
import net.boundeddev.recamped.common.block.ReCampedNaturalBlocks;
import net.boundeddev.recamped.common.block.plant.ReCampedSaplingBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class RCPBlockStateProvider extends BlockStateProvider {
    public RCPBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ReCamped.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ReCampedBlocks.ASPEN_PLANKS);

        stairsBlock(ReCampedBlocks.ASPEN_STAIRS.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));
        slabBlock(ReCampedBlocks.ASPEN_SLAB.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        buttonBlock(ReCampedBlocks.ASPEN_BUTTON.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));
        pressurePlateBlock(ReCampedBlocks.ASPEN_PRESSURE_PLATE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        fenceBlock(ReCampedBlocks.ASPEN_FENCE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        fenceGateBlock(ReCampedBlocks.ASPEN_FENCE_GATE.get(), blockTexture(ReCampedBlocks.ASPEN_PLANKS.get()));

        doorBlockWithRenderType(ReCampedBlocks.ASPEN_DOOR.get(), modLoc("block/aspen_door_bottom"), modLoc("block/aspen_door_top"), "cutout");
        trapdoorBlockWithRenderType(ReCampedBlocks.ASPEN_TRAPDOOR.get(), modLoc("block/aspen_trapdoor"), true, "cutout");

        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.ASPEN_WOOD.get(), blockTexture(ReCampedNaturalBlocks.ASPEN_LOG.get()), blockTexture(ReCampedNaturalBlocks.ASPEN_LOG.get()));
        logBlock(((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), blockTexture(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()), blockTexture(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));

        leavesBlock(ReCampedNaturalBlocks.ASPEN_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.RED_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        leavesBlock(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);

        saplingBlock(ReCampedSaplingBlocks.ASPEN_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.RED_OAK_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.AUTUMN_OAK_SAPLING);
        saplingBlock(ReCampedSaplingBlocks.GOLDEN_BIRCH_SAPLING);

        blockItem(ReCampedBlocks.ASPEN_STAIRS);
        blockItem(ReCampedBlocks.ASPEN_SLAB);
        blockItem(ReCampedBlocks.ASPEN_PRESSURE_PLATE);
        blockItem(ReCampedBlocks.ASPEN_FENCE_GATE);
        blockItem(ReCampedBlocks.ASPEN_TRAPDOOR, "_bottom");


        blockItem(ReCampedNaturalBlocks.ASPEN_LOG);
        blockItem(ReCampedNaturalBlocks.ASPEN_WOOD);
        blockItem(ReCampedNaturalBlocks.STRIPPED_ASPEN_LOG);
        blockItem(ReCampedNaturalBlocks.STRIPPED_ASPEN_WOOD);

        blockItem(ReCampedNaturalBlocks.ASPEN_LEAVES);
        blockItem(ReCampedNaturalBlocks.RED_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.ORANGE_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.YELLOW_OAK_LEAVES);
        blockItem(ReCampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        blockItem(ReCampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);
    }

    private void saplingBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<LeavesBlock> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath() + appendix));
    }
}
