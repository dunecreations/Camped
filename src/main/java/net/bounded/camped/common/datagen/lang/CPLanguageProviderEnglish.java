package net.bounded.camped.common.datagen.lang;

import net.bounded.camped.Camped;
import net.bounded.camped.common.block.CampedNaturalBlocks;
import net.bounded.camped.common.block.plant.CampedSaplingBlocks;
import net.bounded.camped.common.item.CampedFood;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CPLanguageProviderEnglish extends LanguageProvider {
    public CPLanguageProviderEnglish(PackOutput output, String locale) {
        super(output, Camped.MOD_ID, "en_us");
    }

    @Override protected void addTranslations() {
        add("creative.camped.camped", "Camped");

        add("biome.camped.aspen_forest", "Aspen Forest");
        add("biome.camped.red_oak", "Red Oak Forest");
        add("biome.camped.autumn_oak", "Autumn Oak Forest");
        add("biome.camped.classic_autumn_birch_forest", "Autumn Oak Forest");

        add(CampedNaturalBlocks.ASPEN_LOG.get(), "Aspen Log");
        add(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get(), "Stripped Aspen Log");
        add(CampedNaturalBlocks.ASPEN_WOOD.get(), "Aspen Wood");
        add(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get(), "Stripped Aspen Wood");
        add(CampedNaturalBlocks.RED_OAK_LEAVES.get(), "Red Oak Leaves");
        add(CampedNaturalBlocks.ORANGE_OAK_LEAVES.get(), "Orange Oak Leaves");
        add(CampedNaturalBlocks.YELLOW_OAK_LEAVES.get(), "Yellow Oak Leaves");

        add(CampedSaplingBlocks.ASPEN_SAPLING.get(), "Aspen Sapling");
        add(CampedSaplingBlocks.RED_OAK_SAPLING.get(), "Red Oak Sapling");
        add(CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), "Autumn Oak Sapling");

        add(CampedFood.BEAR.get(), "Raw Bear");
        add(CampedFood.COOKED_BEAR.get(), "Cooked Bear");
        add(CampedFood.FOX.get(), "Raw Bear");
        add(CampedFood.COOKED_FOX.get(), "Cooked Fox");
    }
}
