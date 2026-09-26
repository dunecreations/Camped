package net.bounded.camped.common.init;

import net.bounded.camped.Camped;
import net.bounded.camped.common.worldgen.CustomFallenTreeConfig;
import net.bounded.camped.common.worldgen.CustomFallenTreeFeature;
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

    public static void register(IEventBus eventBus) {
        CAMPEDFEATURES.register(eventBus);
    }
}
