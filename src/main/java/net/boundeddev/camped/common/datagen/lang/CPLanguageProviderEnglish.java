package net.boundeddev.camped.common.datagen.lang;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.boundeddev.camped.common.item.CampedFood;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CPLanguageProviderEnglish extends LanguageProvider {
    public CPLanguageProviderEnglish(PackOutput output, String locale) {
        super(output, Camped.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add("creative.camped.camped", "Camped");

        add("biome.camped.aspen_forest", "Aspen Forest");
        add("biome.camped.red_oak_forest", "Red Oak Forest");
        add("biome.camped.autumn_oak_forest", "Autumn Oak Forest");
        add("biome.camped.classic_autumn_birch_forest", "Classic Autumn Birch Forest");
        add("biome.camped.golden_birch_forest", "Golden Birch Forest");

        add(CampedNaturalBlocks.ASPEN_LOG.get(), "Aspen Log");
        add(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get(), "Stripped Aspen Log");
        add(CampedNaturalBlocks.ASPEN_WOOD.get(), "Aspen Wood");
        add(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), "Stripped Aspen Wood");
        add(CampedNaturalBlocks.RED_OAK_LEAVES.get(), "Red Oak Leaves");
        add(CampedNaturalBlocks.ORANGE_OAK_LEAVES.get(), "Orange Oak Leaves");
        add(CampedNaturalBlocks.YELLOW_OAK_LEAVES.get(), "Yellow Oak Leaves");
        add(CampedNaturalBlocks.ORANGE_BIRCH_LEAVES.get(), "Orange Birch Leaves");
        add(CampedNaturalBlocks.YELLOW_BIRCH_LEAVES.get(), "Yellow Birch Leaves");
        add(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get(), "Golden Birch Leaves");
        add(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get(), "Dark Golden Birch Leaves");

        add(CampedSaplingBlocks.ASPEN_SAPLING.get(), "Aspen Sapling");
        add(CampedSaplingBlocks.RED_OAK_SAPLING.get(), "Red Oak Sapling");
        add(CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), "Autumn Oak Sapling");
        add(CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get(), "Classic Autumn Birch Sapling");
        add(CampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get(), "Golden Birch Sapling");

        add(CampedFood.BEAR.get(), "Raw Bear");
        add(CampedFood.COOKED_BEAR.get(), "Cooked Bear");
        add(CampedFood.FOX.get(), "Raw Bear");
        add(CampedFood.COOKED_FOX.get(), "Cooked Fox");
    }
}
