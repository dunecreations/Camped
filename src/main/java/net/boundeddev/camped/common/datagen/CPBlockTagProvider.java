package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.CampedBaitCrate;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.boundeddev.camped.common.block.util.CPTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CPBlockTagProvider extends BlockTagsProvider {
    public CPBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Camped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(CPTags.Blocks.AUTUMN_LEAVES)
                .add(CampedNaturalBlocks.ORANGE_OAK_LEAVES.get())
                .add(CampedNaturalBlocks.YELLOW_OAK_LEAVES.get());

        tag(BlockTags.LEAVES)
                .add(CampedNaturalBlocks.ASPEN_LEAVES.get())
                .add(CampedNaturalBlocks.RED_OAK_LEAVES.get())
                .addTag(CPTags.Blocks.AUTUMN_LEAVES)
                .add(CampedNaturalBlocks.YELLOW_OAK_LEAVES.get())
                .add(CampedNaturalBlocks.YELLOW_BIRCH_LEAVES.get())
                .add(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get())
                .add(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get());

        tag(BlockTags.SAPLINGS)
                .add(CampedSaplingBlocks.ASPEN_SAPLING.get())
                .add(CampedSaplingBlocks.RED_OAK_SAPLING.get())
                .add(CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get())
                .add(CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get())
                .add(CampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get());

        tag(BlockTags.LOGS_THAT_BURN)
                .add(CampedNaturalBlocks.ASPEN_LOG.get())
                .add(CampedNaturalBlocks.ASPEN_WOOD.get())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(CampedBaitCrate.WOODEN_BAIT_CRATE.get())
                .add(CampedNaturalBlocks.ASPEN_LOG.get())
                .add(CampedNaturalBlocks.ASPEN_WOOD.get())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get())
                .add(CampedBlocks.ASPEN_PLANKS.get())
                .add(CampedBlocks.ASPEN_SLAB.get())
                .add((CampedBlocks.ASPEN_STAIRS.get()))
                .add((CampedBlocks.ASPEN_FENCE.get()))
                .add((CampedBlocks.ASPEN_FENCE_GATE.get()))
                .add((CampedBlocks.ASPEN_BUTTON.get()))
                .add((CampedBlocks.ASPEN_PRESSURE_PLATE.get()))
                .add((CampedBlocks.ASPEN_DOOR.get()))
                .add((CampedBlocks.ASPEN_TRAPDOOR.get()));

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(CampedBaitCrate.STONE_BAIT_CRATE.get());

        tag(BlockTags.FENCES)
                .add(CampedBlocks.ASPEN_FENCE.get());
        tag(BlockTags.WOODEN_FENCES)
                .add(CampedBlocks.ASPEN_FENCE.get());
    }
}
