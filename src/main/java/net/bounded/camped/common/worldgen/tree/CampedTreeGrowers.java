package net.bounded.camped.common.worldgen.tree;

import net.bounded.camped.Camped;
import net.bounded.camped.common.worldgen.CPConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class CampedTreeGrowers {
    public static final TreeGrower ASPEN = new TreeGrower(Camped.MOD_ID + ":aspen",
            Optional.empty(), Optional.of(CPConfiguredFeatures.ASPEN_KEY), Optional.empty());
    public static final TreeGrower RED_OAK = new TreeGrower(Camped.MOD_ID + ":red_oak",
            Optional.empty(), Optional.of(CPConfiguredFeatures.RED_OAK_KEY), Optional.empty());
    public static final TreeGrower AUTUMN_OAK = new TreeGrower(Camped.MOD_ID + ":autumn_oak",
            Optional.empty(), Optional.of(CPConfiguredFeatures.AUTUMN_OAK_KEY), Optional.empty());
    public static final TreeGrower CLASSIC_AUTUMN_BIRCH = new TreeGrower(Camped.MOD_ID + ":autumn_oak",
            Optional.empty(), Optional.of(CPConfiguredFeatures.CLASSIC_AUTUMN_BIRCH_KEY), Optional.empty());
}