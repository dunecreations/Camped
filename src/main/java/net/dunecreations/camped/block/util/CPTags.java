package net.dunecreations.camped.block.util;

import net.dunecreations.camped.Camped;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class CPTags {
    public static class Blocks {
        public static final TagKey<Block> IS_FLOAT_MISC = createTag("is_float_misc");
        public static final TagKey<Block> IS_BAIT_CRATE = createTag("is_bait_crate");


        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> IS_FISHING_BAIT = createTag("is_fishing_bait");

        public static final TagKey<Item> COMMON_BAIT = createTag("common_bait");
        public static final TagKey<Item> RARE_BAIT = createTag("rare_bait");
        public static final TagKey<Item> EPIC_BAIT = createTag("epic_bait");


        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID, name));
        }
    }
}
