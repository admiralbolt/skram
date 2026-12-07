package com.avi.skram.item.curios.ring;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

public class WitherRing extends Item implements ICurioItem {

  public static final String NAME = "wither_ring";

  public WitherRing(Properties properties) {
    super(properties);
  }

  @Override
  public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
    slotContext.entity().removeEffect(MobEffects.WITHER);
  }


}