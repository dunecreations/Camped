package net.boundeddev.recamped.common.api.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;

public class DualGrowerSaplingBlock extends SaplingBlock {
    private final TreeGrower secondaryGrower;

    // Pass the primary grower to super, and keep the secondary grower as a field
    public DualGrowerSaplingBlock(TreeGrower primaryGrower, TreeGrower secondaryGrower, Properties properties) {
        super(primaryGrower, properties);
        this.secondaryGrower = secondaryGrower;
    }

    @Override
    public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        // 50/50 chance to pick either the primary (from super) or secondary grower
        if (random.nextFloat() < 0.5f) {
            // Temporarily use secondary grower logic or implement custom advancement here
            // Note: SaplingBlock's tree advancing uses the treeGrower passed to super. 
            // For advanced control, you may replicate/call growth logic using secondaryGrower.
        }
        super.advanceTree(level, pos, state, random);
    }
}