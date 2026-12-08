package net.boundeddev.recamped.common.worldgen.tree;

import com.mojang.serialization.Codec;
import net.boundeddev.recamped.common.utility.NbtTreeConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;
import java.util.Optional;

public class RCPNbtTreeFeature extends Feature<NbtTreeConfig> {
    public RCPNbtTreeFeature(Codec<NbtTreeConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NbtTreeConfig> context) {
        List<ResourceLocation> structures = context.config().structures();
        if (structures.isEmpty()) return false;

        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        ResourceLocation chosenId = structures.get(random.nextInt(structures.size()));
        Optional<StructureTemplate> templateOpt = level.getLevel().getStructureManager().get(chosenId);
        if (templateOpt.isEmpty()) return false;

        StructureTemplate template = templateOpt.get();
        Rotation rotation = Rotation.getRandom(random);
        Vec3i size = template.getSize(rotation);

        BlockPos pivot = new BlockPos(size.getX() / 2, 0, size.getZ() / 2);
        BlockPos placePos = origin.offset(-pivot.getX(), 0, -pivot.getZ());

        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(rotation)
                .setRotationPivot(pivot)
                .setIgnoreEntities(true)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_AND_AIR);

        level.setBlock(origin, Blocks.AIR.defaultBlockState(), 4);
        return template.placeInWorld(level, placePos, placePos, settings, random, 2);
    }
}

