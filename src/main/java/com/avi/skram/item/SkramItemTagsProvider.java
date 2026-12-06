package com.avi.skram.item;

import com.avi.skram.Skram;
import io.github.jamalam360.rightclickharvest.RightClickHarvest;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class SkramItemTagsProvider extends ItemTagsProvider {

  public SkramItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
    super(output, lookupProvider, Skram.MODID);
  }

  @Override
  protected void addTags(HolderLookup.@NonNull Provider provider) {
    this.tag(RightClickHarvest.HIGH_TIER_HOES).add(SkramItems.ASTRALITE_HOE.key());
  }
}
