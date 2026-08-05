package net.dunecreations.camped.datagen;

import net.dunecreations.camped.block.custom.CampedBaitCrate;
import net.dunecreations.camped.block.util.CPTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class CPBlockLootTableProvider extends BlockLootSubProvider {
    protected CPBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

// Drops The Block Itself.
//        dropSelf(CaveMineralBlocks.EXAMPLE_BLOCK.get());


// Drops a Minimum to Maximum Amount of Item(s).
//        add(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(),
//                block -> createMultipleOreDrops(CaveMineralBlocks.TIDE_CRYSTAL_ORE.get(), CaveMineralItems.TIDE_CRYSTAL.get(), 1, 3));

// Drops ONE item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(ConstantValue.exactly(1.0F))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));

// Drops a Random Amount of an item from the specified Loot Table.
//        this.add(CampedBaitCrate.BASIC_BAIT_CRATE.get(),
//                block -> LootTable.lootTable().withPool(
//                        LootPool.lootPool()
//                                .setRolls(UniformGenerator.between(1.0F, 5.0f))
//                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT))));


        this.add(CampedBaitCrate.COMMON_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 5.0F))
                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT).setWeight(85))
                                .add(TagEntry.expandTag(CPTags.Items.RARE_BAIT).setWeight(15))));
        this.add(CampedBaitCrate.RARE_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 3.0F))
                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT).setWeight(20))
                                .add(TagEntry.expandTag(CPTags.Items.RARE_BAIT).setWeight(80))
                ));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return CampedBaitCrate.BAITCRATE.getEntries().stream().map(Holder::value)::iterator;
    }

}
