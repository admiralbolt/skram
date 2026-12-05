package com.avi.skram.magic.spells;

import com.avi.skram.audio.SkramSounds;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.phys.BlockHitResult;

public class SpellConjureSupplies extends Spell {

  public static String NAME = "conjure_supplies";
  public static int REQUIRED_MAGIC_LEVEL = 9;
  public static int COST = 1600;
  public static int CASTING_TICKS = 80;

  public SpellConjureSupplies() {
    super(NAME, REQUIRED_MAGIC_LEVEL, COST, CASTING_TICKS, SkramSounds.SPELL_CAST_GENERIC4);
  }

  @Override
  public void doEffect(Player player, BlockHitResult hitResult) {
    super.doEffect(player, hitResult);

    player.getInventory().add(new ItemStack(Items.TORCH, 3));
    player.getInventory().add(new ItemStack(Items.BREAD, 2));
    player.getInventory().add(PotionContents.createItemStack(Items.POTION, Potions.WATER));
  }

  @Override
  public String getDescription(Player player) {
    return "Conjures some basic supplies: 3x Torch, 2x Bread, 1x Water Bottle.";
  }
}
