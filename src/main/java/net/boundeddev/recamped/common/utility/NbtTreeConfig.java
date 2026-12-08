package net.boundeddev.recamped.common.utility;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.List;

public record NbtTreeConfig(List<ResourceLocation> structures) implements FeatureConfiguration {
    public static final Codec<NbtTreeConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    ResourceLocation.CODEC.listOf().fieldOf("structures").forGetter(NbtTreeConfig::structures)
            ).apply(instance, NbtTreeConfig::new)
    );
}
