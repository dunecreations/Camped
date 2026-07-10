package net.dunecreations.camped.datagen;

import net.dunecreations.camped.Camped;
import net.dunecreations.camped.block.custom.CampedBaitCrate;
import net.dunecreations.camped.block.util.CPTags;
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
//        tag(CPTags.Items.IS_FISHING_BAIT)
//                .add(CampedItems.LANTERN_OIL.get());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(CampedBaitCrate.BASIC_BAIT_CRATE.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(CampedBaitCrate.RARE_BAIT_CRATE.get())
                .add(CampedBaitCrate.EPIC_BAIT_CRATE.get());
    }
}
