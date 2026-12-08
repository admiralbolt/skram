package com.avi.skram.blocks;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class SkramBlockTagsProvider extends BlockTagsProvider {

  public SkramBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
    super(output, lookupProvider, modId);
  }

  @Override
  protected void addTags(HolderLookup.@NonNull Provider provider) {
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.RAW_SILVER_BLOCK.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.SILVER_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.DEEPSLATE_SILVER_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.SILVER_BLOCK.key());
    this.tag(BlockTags.NEEDS_IRON_TOOL).add(SkramBlocks.SILVER_ORE.key());
    this.tag(BlockTags.NEEDS_IRON_TOOL).add(SkramBlocks.DEEPSLATE_SILVER_ORE.key());
    this.tag(BlockTags.NEEDS_IRON_TOOL).add(SkramBlocks.SILVER_BLOCK.key());
    this.tag(BlockTags.BEACON_BASE_BLOCKS).add(SkramBlocks.SILVER_BLOCK.key());
    this.tag(BlockTags.ORES).add(SkramBlocks.SILVER_ORE.key());
    this.tag(BlockTags.ORES).add(SkramBlocks.DEEPSLATE_SILVER_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.RAW_CORRUNDUM_BLOCK.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.CORRUNDUM_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.CORRUNDUM_BLOCK.key());
    this.tag(BlockTags.NEEDS_DIAMOND_TOOL).add(SkramBlocks.CORRUNDUM_ORE.key());
    this.tag(BlockTags.NEEDS_DIAMOND_TOOL).add(SkramBlocks.CORRUNDUM_BLOCK.key());
    this.tag(BlockTags.BEACON_BASE_BLOCKS).add(SkramBlocks.CORRUNDUM_BLOCK.key());
    this.tag(BlockTags.ORES).add(SkramBlocks.CORRUNDUM_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.RAW_ASTRALITE_BLOCK.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.ANCIENT_LAMP_FABRICATOR.key());
    this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(SkramBlocks.ASTRALITE_BLOCK.key()).add(SkramBlocks.SLOT_MACHINE.key()).add(SkramBlocks.ANCIENT_LAMP_FABRICATOR.key());
    this.tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_COPPER_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_IRON_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).add(SkramBlocks.ASTRALITE_ORE.key());
    this.tag(BlockTags.INCORRECT_FOR_WOODEN_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.INCORRECT_FOR_STONE_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.INCORRECT_FOR_COPPER_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.INCORRECT_FOR_IRON_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.INCORRECT_FOR_GOLD_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.BEACON_BASE_BLOCKS).add(SkramBlocks.ASTRALITE_BLOCK.key());
    this.tag(BlockTags.ORES).add(SkramBlocks.ASTRALITE_ORE.key());

    this.tag(BlockTags.MINEABLE_WITH_AXE).add(SkramBlocks.MEGA_CHEST.key()).add(SkramBlocks.GIGA_CHEST.key());
  }
}
