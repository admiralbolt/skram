package com.avi.skram.item;

import com.avi.skram.Skram;
import io.github.jamalam360.rightclickharvest.RightClickHarvest;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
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

    this.tag(ItemTags.AXES).add(SkramItems.ASTRALITE_AXE.key());
    this.tag(ItemTags.HOES).add(SkramItems.ASTRALITE_HOE.key());
    this.tag(ItemTags.PICKAXES).add(SkramItems.ASTRALITE_PICKAXE.key());
    this.tag(ItemTags.SHOVELS).add(SkramItems.ASTRALITE_SHOVEL.key());
    this.tag(ItemTags.SPEARS).add(SkramItems.ASTRALITE_SPEAR.key());
    this.tag(ItemTags.SWORDS).add(SkramItems.ASTRALITE_SWORD.key());
    this.tag(ItemTags.HEAD_ARMOR).add(SkramItems.ASTRALITE_HELMET.key());
    this.tag(ItemTags.CHEST_ARMOR).add(SkramItems.ASTRALITE_CHEST.key());
    this.tag(ItemTags.LEG_ARMOR).add(SkramItems.ASTRALITE_LEGGINGS.key());
    this.tag(ItemTags.FOOT_ARMOR).add(SkramItems.ASTRALITE_BOOTS.key());
  }
}
