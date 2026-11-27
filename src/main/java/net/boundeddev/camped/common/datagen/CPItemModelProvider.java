package net.boundeddev.camped.common.datagen;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.block.CampedBlocks;
import net.boundeddev.camped.common.block.plant.CampedSaplingBlocks;
import net.boundeddev.camped.common.item.CampedFood;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class CPItemModelProvider extends ItemModelProvider {
    public CPItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Camped.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        buttonItem(CampedBlocks.ASPEN_BUTTON, CampedBlocks.ASPEN_PLANKS);
        fenceItem(CampedBlocks.ASPEN_FENCE, CampedBlocks.ASPEN_PLANKS);

        saplingItem(CampedSaplingBlocks.ASPEN_SAPLING);
        saplingItem(CampedSaplingBlocks.RED_OAK_SAPLING);
        saplingItem(CampedSaplingBlocks.AUTUMN_OAK_SAPLING);
        saplingItem(CampedSaplingBlocks.CLASSIC_AUTUMN_BIRCH_SAPLING);
        saplingItem(CampedSaplingBlocks.GOLDEN_BIRCH_SAPLING);

        basicItem(CampedFood.BEAR.get());
        basicItem(CampedFood.FOX.get());
        basicItem(CampedFood.COOKED_BEAR.get());
        basicItem(CampedFood.COOKED_FOX.get());
    }

    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void customSimpleBlockItem(DeferredBlock<?> block) {
        this.withExistingParent(block.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID, "block/" + block.getId().getPath()));
    }

    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(Camped.MOD_ID,
                        "block/" + baseBlock.getId().getPath()));
    }
}
