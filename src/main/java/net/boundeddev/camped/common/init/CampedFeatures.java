package net.boundeddev.camped.common.init;

import net.boundeddev.camped.Camped;
import net.boundeddev.camped.common.utility.NbtTreeConfig;
import net.boundeddev.camped.common.utility.CustomFallenTreeConfig;
import net.boundeddev.camped.common.worldgen.CustomFallenTreeFeature;
import net.boundeddev.camped.common.worldgen.tree.CPNbtTreeFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CampedFeatures {
    public static final DeferredRegister<Feature<?>> CAMPEDFEATURES =
            DeferredRegister.create(Registries.FEATURE, Camped.MOD_ID);

    public static final DeferredHolder<Feature<?>, CustomFallenTreeFeature> FALLEN_TREE =
            CAMPEDFEATURES.register("fallen_tree", () -> new CustomFallenTreeFeature(CustomFallenTreeConfig.CODEC));
    public static final DeferredHolder<Feature<?>, CPNbtTreeFeature> NBT_TREE =
            CAMPEDFEATURES.register("nbt_tree", () -> new CPNbtTreeFeature(NbtTreeConfig.CODEC));


    public static void register(IEventBus eventBus) {
        CAMPEDFEATURES.register(eventBus);
    }
}
