package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.common.item.CampedBurnableItem;
import net.boundeddev.camped.common.item.CampedSeedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class CPDataMapProvider extends DataMapProvider {
    protected CPDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(CampedBurnableItem.LANTERN_OIL.getId(), new FurnaceFuel(600), false)
                .add(CampedBurnableItem.SUNFLOWER_OIL.getId(), new FurnaceFuel(150), false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(CampedSeedItems.SPRING_ONIONS_SEEDS.getId(), new Compostable(0.25f),  false);
    }
}
