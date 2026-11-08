package net.bounded.camped.common.block.plant;

import net.bounded.camped.Camped;
import net.bounded.camped.common.block.custom.FlowerBlockBOPCopy;
import net.bounded.camped.common.block.plant.crop.SpringOnionsCropBlock;
import net.bounded.camped.common.item.CampedItems;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class CampedPlantBlocks {
    public static final DeferredRegister.Blocks PLANTBLOCK = DeferredRegister.createBlocks(Camped.MOD_ID);


    public static final DeferredBlock<Block> SPRING_ONIONS = PLANTBLOCK.registerBlock(
            "spring_onions",
            (properties) -> new SpringOnionsCropBlock(properties.mapColor(MapColor.PLANT)
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CROP)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
                    .noCollission()
            ));
    public static final DeferredBlock<FlowerBlock> TULSI = registerPlantBlock(
            "tulsi",
            () -> new FlowerBlock(
                    MobEffects.REGENERATION,
                    9.0F,
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.PLANT)
                            .noCollission()
                            .instabreak()
                            .sound(SoundType.GRASS)
                            .ignitedByLava()
                            .pushReaction(PushReaction.DESTROY)
                            .noCollission()
            ));

    private static <T extends Block> DeferredBlock<T> registerPlantBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = PLANTBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        CampedItems.CAMPITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        PLANTBLOCK.register(eventBus);
    }
}
