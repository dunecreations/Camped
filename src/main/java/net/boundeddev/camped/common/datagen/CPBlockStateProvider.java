package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class CPBlockStateProvider extends BlockStateProvider {
    public CPBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Camped.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(CampedBlocks.ASPEN_PLANKS);

        stairsBlock(CampedBlocks.ASPEN_STAIRS.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));
        slabBlock(CampedBlocks.ASPEN_SLAB.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        buttonBlock(CampedBlocks.ASPEN_BUTTON.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));
        pressurePlateBlock(CampedBlocks.ASPEN_PRESSURE_PLATE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        fenceBlock(CampedBlocks.ASPEN_FENCE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        fenceGateBlock(CampedBlocks.ASPEN_FENCE_GATE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        doorBlockWithRenderType(CampedBlocks.ASPEN_DOOR.get(), modLoc("block/aspen_door_bottom"), modLoc("block/aspen_door_top"), "cutout");
        trapdoorBlockWithRenderType(CampedBlocks.ASPEN_TRAPDOOR.get(), modLoc("block/aspen_trapdoor"), true, "cutout");

        logBlock(((RotatedPillarBlock) CampedNaturalBlocks.ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) CampedNaturalBlocks.ASPEN_WOOD.get(), blockTexture(CampedNaturalBlocks.ASPEN_LOG.get()), blockTexture(CampedNaturalBlocks.ASPEN_LOG.get()));
        logBlock(((RotatedPillarBlock) CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));
        axisBlock((RotatedPillarBlock) CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), blockTexture(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()), blockTexture(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get()));

        leavesBlock(CampedNaturalBlocks.ASPEN_LEAVES);
        leavesBlock(CampedNaturalBlocks.RED_OAK_LEAVES);
        leavesBlock(CampedNaturalBlocks.ORANGE_OAK_LEAVES);
        leavesBlock(CampedNaturalBlocks.YELLOW_OAK_LEAVES);
        leavesBlock(CampedNaturalBlocks.ORANGE_BIRCH_LEAVES);
        leavesBlock(CampedNaturalBlocks.YELLOW_BIRCH_LEAVES);
        leavesBlock(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        leavesBlock(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);

        saplingBlock(CampedSaplingBlocks.ASPEN_SAPLING);
        saplingBlock(CampedSaplingBlocks.RED_OAK_SAPLING);
        saplingBlock(CampedSaplingBlocks.AUTUMN_OAK_SAPLING);
        saplingBlock(CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING);
        saplingBlock(CampedSaplingBlocks.GOLDEN_BIRCH_SAPLING);

        blockItem(CampedBlocks.ASPEN_STAIRS);
        blockItem(CampedBlocks.ASPEN_SLAB);
        blockItem(CampedBlocks.ASPEN_PRESSURE_PLATE);
        blockItem(CampedBlocks.ASPEN_FENCE_GATE);
        blockItem(CampedBlocks.ASPEN_TRAPDOOR, "_bottom");


        blockItem(CampedNaturalBlocks.ASPEN_LOG);
        blockItem(CampedNaturalBlocks.ASPEN_WOOD);
        blockItem(CampedNaturalBlocks.STRIPPED_ASPEN_LOG);
        blockItem(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD);

        blockItem(CampedNaturalBlocks.ASPEN_LEAVES);
        blockItem(CampedNaturalBlocks.RED_OAK_LEAVES);
        blockItem(CampedNaturalBlocks.ORANGE_OAK_LEAVES);
        blockItem(CampedNaturalBlocks.YELLOW_OAK_LEAVES);
        blockItem(CampedNaturalBlocks.ORANGE_BIRCH_LEAVES);
        blockItem(CampedNaturalBlocks.YELLOW_BIRCH_LEAVES);
        blockItem(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES);
        blockItem(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES);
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
