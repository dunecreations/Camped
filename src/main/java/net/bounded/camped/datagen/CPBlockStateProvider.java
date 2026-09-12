package net.bounded.camped.datagen;

import net.bounded.camped.Camped;
import net.bounded.camped.block.CampedBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class CPBlockStateProvider extends BlockStateProvider {
    public CPBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Camped.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        stairsBlock(CampedBlocks.ASPEN_STAIRS.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));
        slabBlock(CampedBlocks.ASPEN_SLAB.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        buttonBlock(CampedBlocks.ASPEN_BUTTON.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));
        pressurePlateBlock(CampedBlocks.ASPEN_PRESSURE_PLATE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        fenceBlock(CampedBlocks.ASPEN_FENCE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));
        fenceGateBlock(CampedBlocks.ASPEN_FENCE_GATE.get(), blockTexture(CampedBlocks.ASPEN_PLANKS.get()));

        doorBlockWithRenderType(CampedBlocks.ASPEN_DOOR.get(), modLoc("block/aspen_door_bottom"), modLoc("block/aspen_door_top"), "cutout");
        trapdoorBlockWithRenderType(CampedBlocks.ASPEN_TRAPDOOR.get(), modLoc("block/aspen_trapdoor"), true, "cutout");

        blockItem(CampedBlocks.ASPEN_STAIRS);
        blockItem(CampedBlocks.ASPEN_SLAB);
        blockItem(CampedBlocks.ASPEN_PRESSURE_PLATE);
        blockItem(CampedBlocks.ASPEN_FENCE_GATE);
        blockItem(CampedBlocks.ASPEN_TRAPDOOR, "_bottom");
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("camped:block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("camped:block/" + deferredBlock.getId().getPath() + appendix));
    }
}
