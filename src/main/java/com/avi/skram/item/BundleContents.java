package com.avi.skram.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.Bees;
import org.apache.commons.lang3.math.Fraction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class BundleContents {
  private static final Fraction NESTED_BUNDLE_WEIGHT = Fraction.getFraction(1, 16);
  private static final Fraction STANDARD_BUNDLE_WEIGHT = Fraction.ONE;

  private BundleContents() {
  }

  public static int tryInsert(ItemStack bundle, ItemStack item, int maxCapacity) {
    if (bundle.isEmpty() || bundle.getCount() != 1 || item.isEmpty() || maxCapacity <= 0) return 0;
    if (item.getItem() instanceof BundleItem) return 0;
    if (!net.minecraft.world.item.component.BundleContents.canItemBeInBundle(item)) return 0;

    net.minecraft.world.item.component.BundleContents initial = bundle.getOrDefault(
      DataComponents.BUNDLE_CONTENTS,
      net.minecraft.world.item.component.BundleContents.EMPTY
    );
    List<ItemStack> contents = new ArrayList<>(initial.itemCopies().toList());
    Optional<Fraction> currentWeight = getContentsWeight(contents);
    Optional<Fraction> addedItemWeight = getItemWeight(item);
    if (currentWeight.isEmpty() || addedItemWeight.isEmpty()) return 0;

    Fraction capacity = Fraction.getFraction(maxCapacity, 64);
    Fraction remainingWeight = capacity.subtract(currentWeight.get());
    if (remainingWeight.compareTo(Fraction.ZERO) <= 0) return 0;

    int amountToInsert = Math.min(
      item.getCount(),
      Math.max(remainingWeight.divideBy(addedItemWeight.get()).intValue(), 0)
    );
    if (amountToInsert == 0) return 0;

    int remaining = amountToInsert;
    if (item.isStackable()) {
      for (ItemStack existing : contents) {
        if (!ItemStack.isSameItemSameComponents(existing, item)) continue;

        int room = existing.getMaxStackSize() - existing.getCount();
        if (room <= 0) continue;
        int moved = Math.min(room, remaining);
        existing.grow(moved);
        remaining -= moved;
        if (remaining == 0) break;
      }
    }

    while (remaining > 0) {
      int stackCount = Math.min(item.getMaxStackSize(), remaining);
      contents.add(item.copyWithCount(stackCount));
      remaining -= stackCount;
    }

    item.shrink(amountToInsert);
    bundle.set(DataComponents.BUNDLE_CONTENTS, createContents(contents, initial.getSelectedItemIndex()));
    return amountToInsert;
  }

  public static ItemStack removeOne(ItemStack bundle) {
    net.minecraft.world.item.component.BundleContents initial = bundle.getOrDefault(
      DataComponents.BUNDLE_CONTENTS,
      net.minecraft.world.item.component.BundleContents.EMPTY
    );
    List<ItemStack> contents = new ArrayList<>(initial.itemCopies().toList());
    if (contents.isEmpty()) return ItemStack.EMPTY;

    int selected = initial.getSelectedItemIndex();
    int index = selected >= 0 && selected < contents.size() ? selected : 0;
    ItemStack stored = contents.get(index);
    int removedCount = Math.min(stored.getMaxStackSize(), stored.getCount());
    ItemStack removed = stored.copyWithCount(removedCount);
    if (removedCount == stored.getCount()) {
      contents.remove(index);
    } else {
      stored.shrink(removedCount);
    }
    bundle.set(DataComponents.BUNDLE_CONTENTS, createContents(contents, -1));
    return removed;
  }

  private static net.minecraft.world.item.component.BundleContents createContents(
    List<ItemStack> items,
    int selectedItemIndex
  ) {
    List<ItemStackTemplate> templates = items.stream()
      .filter(stack -> !stack.isEmpty())
      .map(ItemStackTemplate::fromNonEmptyStack)
      .toList();
    net.minecraft.world.item.component.BundleContents contents =
      new net.minecraft.world.item.component.BundleContents(templates);

    if (selectedItemIndex < 0 || selectedItemIndex >= templates.size()) return contents;

    net.minecraft.world.item.component.BundleContents.Mutable mutable = contents.asMutable();
    mutable.toggleSelectedItem(selectedItemIndex);
    return mutable.toImmutable();
  }

  private static Optional<Fraction> getContentsWeight(List<ItemStack> items) {
    try {
      Fraction total = Fraction.ZERO;
      for (ItemStack item : items) {
        Optional<Fraction> itemWeight = getItemWeight(item);
        if (itemWeight.isEmpty()) return Optional.empty();
        total = total.add(itemWeight.get().multiplyBy(Fraction.getFraction(item.getCount(), 1)));
      }
      return Optional.of(total);
    } catch (ArithmeticException exception) {
      return Optional.empty();
    }
  }

  private static Optional<Fraction> getItemWeight(ItemStack item) {
    try {
      net.minecraft.world.item.component.BundleContents nested = item.get(DataComponents.BUNDLE_CONTENTS);
      if (nested != null) {
        return nested.weight().result().map(weight -> weight.add(NESTED_BUNDLE_WEIGHT));
      }

      if (!item.getOrDefault(DataComponents.BEES, Bees.EMPTY).bees().isEmpty()) {
        return Optional.of(STANDARD_BUNDLE_WEIGHT);
      }

      int maxStackSize = item.getMaxStackSize();
      if (maxStackSize <= 0) return Optional.empty();
      return Optional.of(Fraction.getFraction(1, maxStackSize));
    } catch (ArithmeticException exception) {
      return Optional.empty();
    }
  }

}
