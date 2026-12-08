package net.boundeddev.recamped.common.datagen;

import net.boundeddev.recamped.common.item.ReCampedBurnableItem;
import net.boundeddev.recamped.common.item.ReCampedSeedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class RCPDataMapProvider extends DataMapProvider {
    protected RCPDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather() {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(ReCampedBurnableItem.LANTERN_OIL.getId(), new FurnaceFuel(600), false)
                .add(ReCampedBurnableItem.SUNFLOWER_OIL.getId(), new FurnaceFuel(150), false);

        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ReCampedSeedItems.SPRING_ONIONS_SEEDS.getId(), new Compostable(0.25f),  false);
    }
}
