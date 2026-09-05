package net.bounded.camped.datagen;

import net.bounded.camped.item.CampedBurnableItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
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
    }
}
