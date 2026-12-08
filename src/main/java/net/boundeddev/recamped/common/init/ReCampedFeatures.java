package net.boundeddev.recamped.common.init;

import net.boundeddev.recamped.ReCamped;
import net.boundeddev.recamped.common.utility.NbtTreeConfig;
import net.boundeddev.recamped.common.utility.CustomFallenTreeConfig;
import net.boundeddev.recamped.common.worldgen.CustomFallenTreeFeature;
import net.boundeddev.recamped.common.worldgen.tree.RCPNbtTreeFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReCampedFeatures {
    public static final DeferredRegister<Feature<?>> CAMPEDFEATURES =
            DeferredRegister.create(Registries.FEATURE, ReCamped.MOD_ID);

    public static final DeferredHolder<Feature<?>, CustomFallenTreeFeature> FALLEN_TREE =
            CAMPEDFEATURES.register("fallen_tree", () -> new CustomFallenTreeFeature(CustomFallenTreeConfig.CODEC));
    public static final DeferredHolder<Feature<?>, RCPNbtTreeFeature> NBT_TREE =
            CAMPEDFEATURES.register("nbt_tree", () -> new RCPNbtTreeFeature(NbtTreeConfig.CODEC));


    public static void register(IEventBus eventBus) {
        CAMPEDFEATURES.register(eventBus);
    }
}
