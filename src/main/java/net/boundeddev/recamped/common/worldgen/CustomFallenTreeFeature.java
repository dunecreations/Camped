package net.boundeddev.recamped.common.worldgen;

import com.mojang.serialization.Codec;
import net.boundeddev.recamped.common.block.noted.RCPFlammableRotatedPillarBlock;
import net.boundeddev.recamped.common.utility.CustomFallenTreeConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;

import java.util.Set;

public class CustomFallenTreeFeature extends Feature<CustomFallenTreeConfig> {
    public CustomFallenTreeFeature(Codec<CustomFallenTreeConfig> configCodec) {
        super(configCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CustomFallenTreeConfig> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        CustomFallenTreeConfig config = context.config();

        // 1. Placement ground verification
        if (!level.getBlockState(origin.below()).isSolid()) {
            return false;
        }

        // 2. Determine random horizontal direction and axis
        Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        Direction.Axis axis = direction.getAxis();

        int length = config.logLength().sample(random);
        int gapSize = 1 + random.nextInt(2);

        // 3. Place the Tree Stump (Vertical Log)
        BlockState stumpState = config.trunkProvider().getState(random, origin);
        if (stumpState.hasProperty(RCPFlammableRotatedPillarBlock.AXIS)) {
            stumpState = stumpState.setValue(RCPFlammableRotatedPillarBlock.AXIS, Direction.Axis.Y);
        }
        level.setBlock(origin, stumpState, 3);

        ObjectArrayList<BlockPos> logPositions = new ObjectArrayList<>();
        BlockPos.MutableBlockPos currentPos = origin.mutable();

        // 4. Advance horizontally past the stump break gap
        for (int g = 0; g < gapSize; g++) {
            currentPos.move(direction);
        }

        // 5. Log generation loop with advanced ground tracking
        for (int i = 0; i < length; i++) {

            // RAYCAST DOWN
            if (level.getBlockState(currentPos.below()).isAir() || !level.getBlockState(currentPos.below()).isSolid()) {
                int dropDistance = 0;
                while (dropDistance < 3 && level.getBlockState(currentPos.below()).isAir()) {
                    currentPos.move(Direction.DOWN);
                    dropDistance++;
                }
            }
            // STEP UP
            else if (level.getBlockState(currentPos).isSolid()) {
                int climbDistance = 0;
                while (climbDistance < 2 && level.getBlockState(currentPos).isSolid()) {
                    currentPos.move(Direction.UP);
                    climbDistance++;
                }
            }

            if (!level.getBlockState(currentPos).isAir() && level.getFluidState(currentPos).isEmpty()) {
                break;
            }

            BlockState logState = config.trunkProvider().getState(random, currentPos);
            if (logState.hasProperty(RCPFlammableRotatedPillarBlock.AXIS)) {
                logState = logState.setValue(RCPFlammableRotatedPillarBlock.AXIS, axis);
            }

            level.setBlock(currentPos, logState, 3);
            logPositions.add(currentPos.immutable());

            currentPos.move(direction);
        }

        // 6. Fire official decorators dynamic system from JSON configuration
        if (!logPositions.isEmpty() && !config.logDecorators().isEmpty()) {
            Set<BlockPos> positionsSet = Set.copyOf(logPositions);

            TreeDecorator.Context decoratorContext = new TreeDecorator.Context(
                    level,
                    (pos, state) -> level.setBlock(pos, state, 3),
                    random,
                    positionsSet,     // logs
                    positionsSet,     // foliage (passing logs here tricks attached_to_leaves into working)
                    Set.of()          // roots
            );

            for (TreeDecorator decorator : config.logDecorators()) {
                decorator.place(decoratorContext);
            }
        }

        return true;
    }
}
