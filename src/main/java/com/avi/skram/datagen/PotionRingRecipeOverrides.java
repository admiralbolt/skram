package com.avi.skram.datagen;

import com.avi.skram.blocks.SkramBlocks;
import com.avi.skram.item.SkramItems;
import com.teammetallurgy.aquaculture.init.AquaItems;
import fuzs.mutantmonsters.common.init.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.NeverCondition;

import static fr.samlegamer.potionring.util.PRFunc.ringSearch;

public class PotionRingRecipeOverrides extends RecipeProvider {

  protected PotionRingRecipeOverrides(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
    super(recipeOutput, advancementOutput);
  }

  @Override
  protected void buildRecipes() {
    rings(this.output, ringSearch("ring_of_haste"), Items.EMERALD_BLOCK, SkramItems.SILVER_INGOT);
    rings(this.output, ringSearch("ring_of_invisibility"), Items.FERMENTED_SPIDER_EYE, Items.HOWL_POTTERY_SHERD);
    rings(this.output, ringSearch("ring_of_regeneration"), Items.GHAST_TEAR, Items.NETHER_STAR);
    rings(this.output, ringSearch("ring_of_resistance"), Items.CRYING_OBSIDIAN, SkramBlocks.CORRUNDUM_BLOCK);
    rings(this.output, ringSearch("ring_of_speed"), Items.SUGAR, Items.REDSTONE);
    rings(this.output, ringSearch("ring_of_strength"), Items.BLAZE_POWDER, ModItems.HULK_HAMMER_ITEM.value());
    rings(this.output, ringSearch("ring_of_saturation"), Items.ENCHANTED_GOLDEN_APPLE, Items.GLISTERING_MELON_SLICE);
    rings(this.output, ringSearch("ring_of_jump_boost"), Items.RABBIT_FOOT, Items.SLIME_BLOCK);
    rings(this.output, ringSearch("ring_of_fire_resistance"), Items.MAGMA_CREAM, Items.BURN_POTTERY_SHERD);
    rings(this.output, ringSearch("ring_of_night_vision"), Items.GOLDEN_CARROT, Items.ENDER_EYE);
    rings(this.output, ringSearch("ring_of_water_breathing"), Items.SPONGE, Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE);
    rings(this.output, ringSearch("ring_of_glowing"), Items.GLOWSTONE_DUST, Items.LANTERN);
    rings(this.output, ringSearch("ring_of_levitation"), Items.SHULKER_SHELL, Items.BREEZE_ROD);
    rings(this.output, ringSearch("ring_of_conduit_power"), Items.CONDUIT, Items.DIAMOND_NAUTILUS_ARMOR);
    rings(this.output, ringSearch("ring_of_dolphins_grace"), Items.HEART_OF_THE_SEA, AquaItems.NEPTUNIUM_INGOT.get());

    deleteRecipe(this.output,  ringSearch("ring_of_poison"));
    deleteRecipe(this.output,  ringSearch("ring_of_blindness"));
    deleteRecipe(this.output,  ringSearch("ring_of_hunger"));
    deleteRecipe(this.output,  ringSearch("ring_of_nausea"));
    deleteRecipe(this.output,  ringSearch("ring_of_wither"));
    deleteRecipe(this.output,  ringSearch("ring_of_darkness"));
    deleteRecipe(this.output,  ringSearch("ring_of_luck"));
    deleteRecipe(this.output,  ringSearch("ring_of_slow_falling"));
    deleteRecipe(this.output,  ringSearch("ring_of_weakness"));
    deleteRecipe(this.output,  ringSearch("ring_of_unluck"));
  }

  public void rings(RecipeOutput consumer, ItemLike result, ItemLike ingredient1, ItemLike ingredient2) {
    shaped(RecipeCategory.BREWING, result)
      .define('#', ingredient1)
      .define('R', ringSearch("potion_ring"))
      .define('G', SkramItems.GLOWING_GEM.get())
      .define('S', ingredient2)
      .pattern("S#G")
      .pattern("#R#")
      .pattern("G#G")
      .group("rings")
      .unlockedBy("has_ring", has(ringSearch("potion_ring")))
      .save(consumer);
  }

  public void deleteRecipe(RecipeOutput consumer, ItemLike result) {
    RecipeOutput conditionalOutput = consumer.withConditions(NeverCondition.INSTANCE);
    shaped(RecipeCategory.BREWING, result)
      .pattern("X")
      .define('X', Blocks.BEDROCK)
      .unlockedBy("impossible", has(Items.AIR))
      .save(conditionalOutput);
  }


}
