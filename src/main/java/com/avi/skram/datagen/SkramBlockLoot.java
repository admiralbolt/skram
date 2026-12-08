package com.avi.skram.datagen;

import com.avi.skram.blocks.SkramBlocks;
import com.avi.skram.item.SkramItems;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Set;

public class SkramBlockLoot extends BlockLootSubProvider {

  protected SkramBlockLoot(Context output) {
    super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
  }

  @Override
  protected @NonNull Iterable<Block> getKnownBlocks() {
    return List.of(
      SkramBlocks.MEGA_CHEST.get(),
      SkramBlocks.GIGA_CHEST.get(),
      SkramBlocks.SLOT_MACHINE.get(),
      SkramBlocks.ANCIENT_LAMP_FABRICATOR.get(),
      SkramBlocks.RAW_SILVER_BLOCK.get(),
      SkramBlocks.SILVER_ORE.get(),
      SkramBlocks.DEEPSLATE_SILVER_ORE.get(),
      SkramBlocks.SILVER_BLOCK.get(),
      SkramBlocks.RAW_CORRUNDUM_BLOCK.get(),
      SkramBlocks.CORRUNDUM_ORE.get(),
      SkramBlocks.CORRUNDUM_BLOCK.get(),
      SkramBlocks.RAW_ASTRALITE_BLOCK.get(),
      SkramBlocks.ASTRALITE_ORE.get(),
      SkramBlocks.ASTRALITE_BLOCK.get()
    );
  }

  @Override
  protected void generate() {
    this.dropSelf(SkramBlocks.MEGA_CHEST.get());
    this.dropSelf(SkramBlocks.GIGA_CHEST.get());
    this.dropSelf(SkramBlocks.SLOT_MACHINE.get());
    this.dropSelf(SkramBlocks.ANCIENT_LAMP_FABRICATOR.get());
    this.dropSelf(SkramBlocks.RAW_SILVER_BLOCK.get());
    this.dropSelf(SkramBlocks.SILVER_BLOCK.get());
    this.add(SkramBlocks.SILVER_ORE.get(), block -> this.createOreDrop(block, SkramItems.RAW_SILVER.get()));
    this.add(SkramBlocks.DEEPSLATE_SILVER_ORE.get(), block -> this.createOreDrop(block, SkramItems.RAW_SILVER.get()));
    this.dropSelf(SkramBlocks.RAW_CORRUNDUM_BLOCK.get());
    this.dropSelf(SkramBlocks.CORRUNDUM_BLOCK.get());
    this.add(SkramBlocks.CORRUNDUM_ORE.get(), block -> this.createOreDrop(block, SkramItems.RAW_CORRUNDUM.get()));
    this.dropSelf(SkramBlocks.RAW_ASTRALITE_BLOCK.get());
    this.dropSelf(SkramBlocks.ASTRALITE_BLOCK.get());
    this.add(SkramBlocks.ASTRALITE_ORE.get(), block -> this.createOreDrop(block, SkramItems.RAW_ASTRALITE.get()));
  }
}
