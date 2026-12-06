package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.util.CPTags;
import net.boundeddev.camped.common.item.CampedBurnableItem;
import net.boundeddev.camped.common.item.CampedFishingBait;
import net.boundeddev.camped.common.item.CampedFruits;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CPItemTagProvider extends ItemTagsProvider {
    public CPItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Camped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(CPTags.Items.FRUIT)
                .add(Items.APPLE)
                .add(Items.BEETROOT)
                .add(Items.MELON)
                .add(Items.PUMPKIN)
                .add(CampedFruits.ORANGE.get())
                .add(CampedFruits.TOMATO.get())
                .add(CampedFruits.CUCUMBER.get())
                .add(CampedFruits.PLUM.get());

        tag(CPTags.Items.FISHING_BAIT)
                .addTag(CPTags.Items.COMMON_BAIT)
                .addTag(CPTags.Items.RARE_BAIT);

        tag(CPTags.Items.SPIDER)
                .add(CampedFishingBait.SPIDER.get())
                .add(CampedFishingBait.CAVE_SPIDER.get())
                .add(CampedFishingBait.TARANTULA.get())
                .add(CampedFishingBait.WOLF_SPIDER.get());

        tag(CPTags.Items.COMMON_BAIT)
                .add(CampedFishingBait.WORM.get())
                .add(CampedFishingBait.BEETLE.get())
                .add(CampedFishingBait.HOUSEFLY.get())
                .add(CampedFishingBait.MAGGOT.get())
                .add(CampedFishingBait.SEAWEED.get())
                .add(CampedFishingBait.MINNOW.get())
                .add(CampedFishingBait.FISH_HEAD.get())
                .add(CampedFishingBait.CRICKET.get());

        tag(CPTags.Items.RARE_BAIT)
                .add(CampedFishingBait.BAT.get())
                .add(Items.EGG)
                .add(CampedFishingBait.FISH_EGGS.get())
                .addTag(CPTags.Items.SPIDER);

        tag(CPTags.Items.OIL)
                .add(CampedBurnableItem.LANTERN_OIL.get())
                .add(CampedBurnableItem.SUNFLOWER_OIL.get());

        tag(ItemTags.LOGS_THAT_BURN)
                .add(CampedNaturalBlocks.ASPEN_LOG.get().asItem())
                .add(CampedNaturalBlocks.ASPEN_WOOD.get().asItem())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get().asItem())
                .add(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get().asItem());

        tag(ItemTags.PLANKS)
                .add(CampedBlocks.ASPEN_PLANKS.get().asItem());
    }
}