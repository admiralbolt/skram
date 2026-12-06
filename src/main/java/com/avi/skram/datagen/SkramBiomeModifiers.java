package com.avi.skram.datagen;

import com.avi.skram.Skram;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class SkramBiomeModifiers {

  public static final ResourceKey<BiomeModifier> ADD_OVERWORLD_SILVER_ORE = registerKey("add_overworld_silver_ore");
  public static final ResourceKey<BiomeModifier> ADD_OVERWORLD_SILVER_ORE_LOWER = registerKey("add_overworld_silver_ore_lower");
  public static final ResourceKey<BiomeModifier> ADD_NETHER_CORRUNDUM_ORE = registerKey("add_nether_corrundum_ore");
  public static final ResourceKey<BiomeModifier> ADD_END_ASTRALITE_ORE = registerKey("add_end_astralite_ore");

  public static void bootstrap(BootstrapContext<BiomeModifier> context) {
    HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
    HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);

    context.register(
      ADD_OVERWORLD_SILVER_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
        biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
        HolderSet.direct(placedFeatures.getOrThrow(SkramPlacedFeatures.ORE_SILVER)),
        GenerationStep.Decoration.UNDERGROUND_ORES
      )
    );

    context.register(
      ADD_OVERWORLD_SILVER_ORE_LOWER, new BiomeModifiers.AddFeaturesBiomeModifier(
        biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
        HolderSet.direct(placedFeatures.getOrThrow(SkramPlacedFeatures.ORE_SILVER_LOWER)),
        GenerationStep.Decoration.UNDERGROUND_ORES
      )
    );

    context.register(
      ADD_NETHER_CORRUNDUM_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
        biomes.getOrThrow(BiomeTags.IS_NETHER),
        HolderSet.direct(placedFeatures.getOrThrow(SkramPlacedFeatures.ORE_CORRUNDUM)),
        GenerationStep.Decoration.UNDERGROUND_DECORATION
      )
    );
    context.register(
      ADD_END_ASTRALITE_ORE, new BiomeModifiers.AddFeaturesBiomeModifier(
        biomes.getOrThrow(BiomeTags.IS_END),
        HolderSet.direct(placedFeatures.getOrThrow(SkramPlacedFeatures.ORE_ASTRALITE)),
        GenerationStep.Decoration.UNDERGROUND_DECORATION
      )
    );
  }

  public static ResourceKey<BiomeModifier> registerKey(String name) {
    return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(Skram.MODID, name));
  }
}
