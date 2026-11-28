package net.bounded.camped.common.worldgen.tree;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class CPNbtTreeFeature extends Feature<NoneFeatureConfiguration> {
    private final ResourceLocation structureId;

    public CPNbtTreeFeature(Codec<NoneFeatureConfiguration> codec, ResourceLocation structureId) {
        super(codec);
        this.structureId = structureId;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        StructureTemplateManager manager = level.getLevel().getStructureManager();
        Optional<StructureTemplate> templateOpt = manager.get(this.structureId);
        if (templateOpt.isEmpty()) return false;

        StructureTemplate template = templateOpt.get();
        Rotation rotation = Rotation.getRandom(random);
        Vec3i size = template.getSize(rotation);

        // Offset so the bottom-center of the structure sits on the sapling position
        BlockPos pivot = new BlockPos(size.getX() / 2, 0, size.getZ() / 2);
        BlockPos placePos = origin.offset(-pivot.getX(), 0, -pivot.getZ());

        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(rotation)
                .setRotationPivot(pivot)
                .setIgnoreEntities(true)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_AND_AIR);

        // Remove the sapling block before placing the trunk
        level.setBlock(origin, Blocks.AIR.defaultBlockState(), 4);

        return template.placeInWorld(level, placePos, placePos, settings, random, 2);
    }
}
