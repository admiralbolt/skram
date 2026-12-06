package com.avi.skram.datagen;

import com.avi.skram.Skram;
import com.avi.skram.blocks.SkramBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.HeightMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class SkramFeatures {

  public static final RuleTest NATURAL_STONE = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);
  public static final RuleTest STONE_ORE = RuleTest.either(
    new TagMatchTest(BlockTags.HEIGHT_SPECIFIC_ORE_REPLACEABLES), HeightMatchTest.min(0), new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES)
  );
  public static final RuleTest DEEPSLATE_ORE = RuleTest.either(
    new TagMatchTest(BlockTags.HEIGHT_SPECIFIC_ORE_REPLACEABLES), HeightMatchTest.max(8), new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
  );
  public static final RuleTest NETHER_ORE = new TagMatchTest(BlockTags.BASE_STONE_NETHER);
  public static final RuleTest END_ORE = new BlockMatchTest(Blocks.END_STONE);


  public static final ResourceKey<Feature> SILVER_ORE_KEY = registerKey("overworld_silver_ore");
  public static final ResourceKey<Feature> CORRUNDUM_ORE_KEY = registerKey("nether_corrundum_ore");
  public static final ResourceKey<Feature> ASTRALITE_ORE_KEY = registerKey("end_astralite_ore");

  public static void bootstrap(BootstrapContext<Feature> context) {
    context.register(SILVER_ORE_KEY, new OreFeature(List.of(
      BlockReplacement.replace(STONE_ORE, SkramBlocks.SILVER_ORE.get().defaultBlockState()),
      BlockReplacement.replace(DEEPSLATE_ORE, SkramBlocks.DEEPSLATE_SILVER_ORE.get().defaultBlockState())
    ), 9));
    context.register(CORRUNDUM_ORE_KEY, new OreFeature(List.of(
      BlockReplacement.replace(NETHER_ORE, SkramBlocks.CORRUNDUM_ORE.get().defaultBlockState())
    ), 4));
    context.register(ASTRALITE_ORE_KEY, new OreFeature(List.of(
      BlockReplacement.replace(END_ORE, SkramBlocks.ASTRALITE_ORE.get().defaultBlockState())
    ), 3));
  }

  public static ResourceKey<Feature> registerKey(String name) {
    return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Skram.MODID, name));
  }
}
