package net.boundeddev.recamped.common.worldgen;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

import static terrablender.api.ParameterUtils.*;

public class RCPOverworldRegion extends Region {
    public RCPOverworldRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        ResourceKey<Biome> ASPEN_FOREST = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("camped", "aspen_forest"));
        ResourceKey<Biome> RED_OAK_FOREST = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("camped", "red_oak_forest"));
        ResourceKey<Biome> AUTUMN_OAK_FOREST = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("camped", "autumn_oak_forest"));
        ResourceKey<Biome> GOLDEN_BIRCH_FOREST = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("camped", "golden_birch_forest"));

        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        // Target inland parameters so it won't spawn in oceans

//        new ParameterPointListBuilder()
//                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.NEUTRAL))
//                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
//                .continentalness(Continentalness.NEAR_INLAND)
//                .erosion(Erosion.EROSION_4, Erosion.EROSION_4)
//                .depth(Depth.SURFACE)
//                .weirdness(Weirdness.MID_SLICE_NORMAL_DESCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING)
//                .build().forEach(point -> builder.add(point, ASPEN_FOREST));

        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.NEUTRAL))
                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
                .continentalness(Continentalness.NEAR_INLAND)
                .erosion(Erosion.EROSION_4, Erosion.EROSION_4)
                .depth(Depth.SURFACE)
                .weirdness(Weirdness.MID_SLICE_NORMAL_DESCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING)
                .build().forEach(point -> builder.add(point, RED_OAK_FOREST));

        new ParameterPointListBuilder()
                .temperature(Temperature.span(Temperature.WARM, Temperature.WARM))
                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
                .continentalness(Continentalness.MID_INLAND)
                .erosion(Erosion.EROSION_4, Erosion.EROSION_4)
                .depth(Depth.SURFACE)
                .weirdness(Weirdness.MID_SLICE_NORMAL_DESCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING)
                .build().forEach(point -> builder.add(point, AUTUMN_OAK_FOREST));

        new ParameterPointListBuilder()
                .temperature(Temperature.NEUTRAL)
                .humidity(Humidity.WET)
                .continentalness(Continentalness.span(Continentalness.NEAR_INLAND, Continentalness.FAR_INLAND))
                .erosion(Erosion.span(Erosion.EROSION_2, Erosion.EROSION_4))
                .depth(Depth.SURFACE)
                .weirdness(
                        Weirdness.MID_SLICE_NORMAL_ASCENDING,
                        Weirdness.MID_SLICE_NORMAL_DESCENDING,
                        Weirdness.LOW_SLICE_NORMAL_DESCENDING,
                        Weirdness.HIGH_SLICE_NORMAL_ASCENDING,
                        Weirdness.HIGH_SLICE_NORMAL_DESCENDING
                )
                .build().forEach(point -> builder.add(point, GOLDEN_BIRCH_FOREST));


//        new ParameterPointListBuilder()
//                .temperature(Temperature.span(Temperature.NEUTRAL, Temperature.NEUTRAL))
//                .humidity(Humidity.span(Humidity.NEUTRAL, Humidity.NEUTRAL))
//                .continentalness(Continentalness.NEAR_INLAND)
//                .erosion(Erosion.EROSION_4, Erosion.EROSION_4)
//                .depth(Depth.SURFACE)
//                .weirdness(Weirdness.MID_SLICE_NORMAL_DESCENDING, Weirdness.MID_SLICE_NORMAL_DESCENDING)
//                .build().forEach(point -> builder.add(point, ASPEN_FOREST));

        // Add points to the mapper
        builder.build().forEach(mapper);
    }
}