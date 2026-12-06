package com.avi.skram.blocks;

import com.avi.skram.Skram;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class SkramBlockTags {

  public static final TagKey<Block> INCORRECT_DROPS_FOR_ASTRALITE = TagKey.create(
    Registries.BLOCK,
    Identifier.fromNamespaceAndPath(Skram.MODID, "incorrect_drops_for_astralite")
  );

}
