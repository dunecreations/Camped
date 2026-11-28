package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.CampedNaturalBlocks;
import net.boundeddev.camped.common.block.CampedBaitCrate;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.boundeddev.camped.common.block.util.CPTags;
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
import java.util.stream.Stream;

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


        add(CampedBaitCrate.WOODEN_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 5.0F))
                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT).setWeight(85))
                                .add(TagEntry.expandTag(CPTags.Items.RARE_BAIT).setWeight(15))));
        add(CampedBaitCrate.STONE_BAIT_CRATE.get(),
                block -> LootTable.lootTable().withPool(
                        LootPool.lootPool()
                                .setRolls(UniformGenerator.between(1.0F, 3.0F))
                                .add(TagEntry.expandTag(CPTags.Items.COMMON_BAIT).setWeight(20))
                                .add(TagEntry.expandTag(CPTags.Items.RARE_BAIT).setWeight(80))
                ));


        dropSelf(CampedNaturalBlocks.ASPEN_LOG.get());
        dropSelf(CampedNaturalBlocks.ASPEN_WOOD.get());
        dropSelf(CampedNaturalBlocks.STRIPPED_ASPEN_LOG.get());
        dropSelf(CampedNaturalBlocks.STRIPPED_ASPEN_WOOD.get());

        dropSelf(CampedSaplingBlocks.ASPEN_SAPLING.get());
        dropSelf(CampedSaplingBlocks.RED_OAK_SAPLING.get());
        dropSelf(CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get());
        dropSelf(CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get());
        dropSelf(CampedSaplingBlocks.GOLDEN_BIRCH_SAPLING.get());

        dropSelf((CampedBlocks.ASPEN_PLANKS.get()));
        dropSelf((CampedBlocks.ASPEN_SLAB.get()));
        dropSelf((CampedBlocks.ASPEN_STAIRS.get()));
        dropSelf((CampedBlocks.ASPEN_FENCE.get()));
        dropSelf((CampedBlocks.ASPEN_FENCE_GATE.get()));
        dropSelf((CampedBlocks.ASPEN_BUTTON.get()));
        dropSelf((CampedBlocks.ASPEN_PRESSURE_PLATE.get()));
        dropSelf((CampedBlocks.ASPEN_DOOR.get()));
        dropSelf((CampedBlocks.ASPEN_TRAPDOOR.get()));

        add(CampedNaturalBlocks.ASPEN_LEAVES.get(), block ->
                createLeavesDrops(block, CampedSaplingBlocks.ASPEN_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(CampedNaturalBlocks.RED_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, CampedSaplingBlocks.RED_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(CampedNaturalBlocks.ORANGE_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(CampedNaturalBlocks.YELLOW_OAK_LEAVES.get(), block ->
                createOakLeavesDrops(block, CampedSaplingBlocks.AUTUMN_OAK_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(CampedNaturalBlocks.ORANGE_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(CampedNaturalBlocks.YELLOW_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(CampedNaturalBlocks.GOLDEN_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(CampedNaturalBlocks.DARK_GOLDEN_BIRCH_LEAVES.get(), block ->
                createLeavesDrops(block, CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        // Collect entries from all your block registries
        return Stream.of(
                        CampedBaitCrate.BAITCRATE,
                        CampedNaturalBlocks.NATURALBLOCK,
                        CampedBlocks.BLOCK,
                        CampedSaplingBlocks.SAPLINGBLOCK
                )
                .flatMap(deferredRegister -> deferredRegister.getEntries().stream())
                .map(Holder::value)
                .toList();
    }

}
