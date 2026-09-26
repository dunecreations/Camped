package net.bounded.camped.common.worldgen.tree;

import net.bounded.camped.Camped;
import net.bounded.camped.common.worldgen.CPConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class CampedTreeGrowers {
    public static final TreeGrower ASPEN = new TreeGrower(Camped.MOD_ID + ":aspen",
            Optional.empty(), Optional.of(CPConfiguredFeatures.ASPEN_KEY), Optional.empty());
}