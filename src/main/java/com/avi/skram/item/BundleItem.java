package com.avi.skram.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.math.Fraction;

public class BundleItem extends net.minecraft.world.item.BundleItem {
  private static final int FULL_BAR_COLOR = ARGB.colorFromFloat(1.0F, 1.0F, 0.33F, 0.33F);
  private static final int BAR_COLOR = ARGB.colorFromFloat(1.0F, 0.44F, 0.53F, 1.0F);
  private final int defaultCapacity;

  public BundleItem(Properties properties, int defaultCapacity) {
    super(properties);
    this.defaultCapacity = defaultCapacity;
  }

  public int getMaxCapacity(ItemStack stack) {
    return stack.getOrDefault(SkramItems.BUNDLE_CAPACITY.get(), this.defaultCapacity);
  }

  private Fraction getWeight(ItemStack stack) {
    return stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, net.minecraft.world.item.component.BundleContents.EMPTY)
      .weight()
      .result()
      .orElse(Fraction.ONE);
  }

  private Fraction getCapacityWeight(ItemStack stack) {
    return Fraction.getFraction(this.getMaxCapacity(stack), 64);
  }

  @Override
  public boolean isBarVisible(ItemStack stack) {
    return this.getWeight(stack).compareTo(Fraction.ZERO) > 0;
  }

  @Override
  public int getBarWidth(ItemStack stack) {
    Fraction capacity = this.getCapacityWeight(stack);
    if (capacity.compareTo(Fraction.ZERO) <= 0) return 13;

    Fraction fullness = this.getWeight(stack).divideBy(capacity);
    return Math.min(1 + Mth.mulAndTruncate(fullness, 12), 13);
  }

  @Override
  public int getBarColor(ItemStack stack) {
    return this.getWeight(stack).compareTo(this.getCapacityWeight(stack)) >= 0
      ? FULL_BAR_COLOR
      : BAR_COLOR;
  }

  @Override
  public boolean overrideStackedOnOther(ItemStack bundle, Slot slot, ClickAction action, Player player) {
    if (bundle.getCount() != 1) return false;

    ItemStack slotStack = slot.getItem();
    net.minecraft.world.item.component.BundleContents initial =
      bundle.get(DataComponents.BUNDLE_CONTENTS);
    if (initial == null) return false;

    if (action == ClickAction.PRIMARY && !slotStack.isEmpty()) {
      int inserted = slot.allowModification(player)
        ? BundleContents.tryInsert(bundle, slotStack, this.getMaxCapacity(bundle))
        : 0;
      if (inserted > 0) {
        this.playInsertSound(player);
        slot.setChanged();
      } else {
        this.playInsertFailSound(player);
      }
      this.broadcastMenuChanges(player);
      return true;
    }

    if (action == ClickAction.SECONDARY && slotStack.isEmpty() && slot.allowModification(player)) {
      ItemStack removed = BundleContents.removeOne(bundle);
      if (!removed.isEmpty()) {
        ItemStack remainder = slot.safeInsert(removed);
        if (!remainder.isEmpty()) {
          BundleContents.tryInsert(bundle, remainder, this.getMaxCapacity(bundle));
        } else {
          this.playRemoveSound(player);
        }
        slot.setChanged();
      }
      this.broadcastMenuChanges(player);
      return true;
    }

    return false;
  }

  @Override
  public boolean overrideOtherStackedOnMe(
    ItemStack bundle,
    ItemStack carried,
    Slot slot,
    ClickAction action,
    Player player,
    SlotAccess carriedItem
  ) {
    if (bundle.getCount() != 1) return false;

    if (action == ClickAction.PRIMARY && carried.isEmpty()) {
      net.minecraft.world.item.BundleItem.toggleSelectedItem(bundle, -1);
      return false;
    }

    net.minecraft.world.item.component.BundleContents initial =
      bundle.get(DataComponents.BUNDLE_CONTENTS);
    if (initial == null) return false;

    if (action == ClickAction.PRIMARY && !carried.isEmpty()) {
      int inserted = slot.allowModification(player)
        ? BundleContents.tryInsert(bundle, carried, this.getMaxCapacity(bundle))
        : 0;
      if (inserted > 0) {
        this.playInsertSound(player);
        slot.setChanged();
      } else {
        this.playInsertFailSound(player);
      }
      this.broadcastMenuChanges(player);
      return true;
    }

    if (action == ClickAction.SECONDARY && carried.isEmpty() && slot.allowModification(player)) {
      ItemStack removed = BundleContents.removeOne(bundle);
      if (!removed.isEmpty()) {
        this.playRemoveSound(player);
        carriedItem.set(removed);
        slot.setChanged();
      }
      this.broadcastMenuChanges(player);
      return true;
    }

    net.minecraft.world.item.BundleItem.toggleSelectedItem(bundle, -1);
    return false;
  }

  @Override
  public void onUseTick(Level level, LivingEntity entity, ItemStack bundle, int ticksRemaining) {
    if (!(entity instanceof Player player)) return;

    int useDuration = this.getUseDuration(bundle, entity);
    if (ticksRemaining == useDuration || (ticksRemaining < useDuration - 10 && ticksRemaining % 2 == 0)) {
      ItemStack removed = BundleContents.removeOne(bundle);
      if (!removed.isEmpty()) {
        this.playRemoveSound(player);
        player.drop(removed, true, Prediction.PREDICTED);
        level.playSound(
          null,
          player.blockPosition(),
          SoundEvents.BUNDLE_DROP_CONTENTS,
          SoundSource.PLAYERS,
          0.8F,
          0.8F + level.getRandom().nextFloat() * 0.4F
        );
        player.awardStat(Stats.ITEM_USED.get(this));
      }
    }
  }

  private void broadcastMenuChanges(Player player) {
    if (player.containerMenu != null) {
      player.containerMenu.slotsChanged(player.getInventory());
    }
  }

  private void playInsertSound(Player player) {
    player.playSound(SoundEvents.BUNDLE_INSERT, 0.8F, 0.8F + player.level().getRandom().nextFloat() * 0.4F);
  }

  private void playInsertFailSound(Player player) {
    player.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
  }

  private void playRemoveSound(Player player) {
    player.playSound(SoundEvents.BUNDLE_REMOVE_ONE, 0.8F, 0.8F + player.level().getRandom().nextFloat() * 0.4F);
  }
}
