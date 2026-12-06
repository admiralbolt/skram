package com.avi.skram.item;

import com.avi.skram.Skram;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class SkramItemTags {

  public static final TagKey<Item> ASTRALITE_TOOL_MATERIALS = TagKey.create(
    Registries.ITEM,
    Identifier.fromNamespaceAndPath(Skram.MODID, "astralite_tool_materials")
  );

  public static final TagKey<Item> REPAIRS_ASTRALITE_ARMOR = TagKey.create(
    Registries.ITEM,
    Identifier.fromNamespaceAndPath(Skram.MODID, "repairs_astralite_armor")
  );
}
