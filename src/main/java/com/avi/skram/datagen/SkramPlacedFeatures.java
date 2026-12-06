package com.avi.skram.datagen;

import com.avi.skram.Skram;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class SkramPlacedFeatures {

  public static final ResourceKey<PlacedFeature> ORE_SILVER = createKey("ore_silver");
  public static final ResourceKey<PlacedFeature> ORE_SILVER_LOWER = createKey("ore_silver_lower");
  public static final ResourceKey<PlacedFeature> ORE_CORRUNDUM = createKey("ore_corrundum");
  public static final ResourceKey<PlacedFeature> ORE_ASTRALITE = createKey("ore_astralite");

  public static void bootstrap(BootstrapContext<PlacedFeature> context) {
    HolderGetter<Feature> configuredFeatures = context.lookup(Registries.FEATURE);
    Holder<Feature> oreSilver = configuredFeatures.getOrThrow(SkramFeatures.SILVER_ORE_KEY);

    PlacementUtils.register(context, ORE_SILVER, oreSilver, commonOrePlacement(4, HeightRangePlacement.triangle(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(32))));
    PlacementUtils.register(context, ORE_SILVER_LOWER, oreSilver, orePlacement(CountPlacement.of(UniformInt.of(0, 1)), HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-48))));
    Holder<Feature> oreCorrundum = configuredFeatures.getOrThrow(SkramFeatures.CORRUNDUM_ORE_KEY);
    PlacementUtils.register(context, ORE_CORRUNDUM, oreCorrundum, commonOrePlacement(10, PlacementUtils.RANGE_10_10));
    Holder<Feature> oreAstralite = configuredFeatures.getOrThrow(SkramFeatures.ASTRALITE_ORE_KEY);
    PlacementUtils.register(context, ORE_ASTRALITE, oreAstralite, commonOrePlacement(2, HeightRangePlacement.uniform(VerticalAnchor.absolute(0), VerticalAnchor.absolute(70))));
  }

  public static ResourceKey<PlacedFeature> createKey(String name) {
    return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(Skram.MODID, name));
  }

  public static List<PlacementModifier> orePlacement(PlacementModifier frequencyModifier, PlacementModifier heightRange) {
    return List.of(frequencyModifier, InSquarePlacement.spread(), heightRange, BiomeFilter.biome());
  }

  public static List<PlacementModifier> commonOrePlacement(int count, PlacementModifier heightRange) {
    return orePlacement(CountPlacement.of(count), heightRange);
  }

  public static List<PlacementModifier> rareOrePlacement(int rarity, PlacementModifier heightRange) {
    return orePlacement(RarityFilter.onAverageOnceEvery(rarity), heightRange);
  }


}
