package net.bounded.camped.common.datagen;

import net.bounded.camped.Camped;
import net.bounded.camped.common.block.CampedBlocks;
import net.bounded.camped.common.block.CampedNaturalBlocks;
import net.bounded.camped.common.block.CampedBaitCrate;
import net.bounded.camped.common.block.plant.CampedSaplingBlocks;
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
//        tag(CPTags.Items.FISHING_BAIT)
//                .add(CampedItems.LANTERN_OIL.get());

        tag(BlockTags.SAPLINGS)
                .add(CampedSaplingBlocks.ASPEN_SAPLING.get());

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
