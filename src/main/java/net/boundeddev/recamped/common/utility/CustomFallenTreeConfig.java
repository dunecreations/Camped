package net.boundeddev.recamped.common.utility;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;

import java.util.List;

public record CustomFallenTreeConfig(
        BlockStateProvider trunkProvider,
        IntProvider logLength,
        List<TreeDecorator> logDecorators
) implements FeatureConfiguration {

    public static final Codec<CustomFallenTreeConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockStateProvider.CODEC.fieldOf("trunk_provider").forGetter(CustomFallenTreeConfig::trunkProvider),
                    IntProvider.CODEC.fieldOf("log_length").forGetter(CustomFallenTreeConfig::logLength),
                    TreeDecorator.CODEC.listOf().fieldOf("log_decorators").forGetter(CustomFallenTreeConfig::logDecorators)
            ).apply(instance, CustomFallenTreeConfig::new)
    );
}
