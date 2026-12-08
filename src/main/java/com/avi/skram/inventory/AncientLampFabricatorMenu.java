package com.avi.skram.inventory;

import com.avi.skram.blocks.entity.AncientLampFabricatorBlockEntity;
import com.avi.skram.item.SkramItems;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class AncientLampFabricatorMenu extends AbstractContainerMenu {

  public static final int CRAFT_BUTTON_ID = 0;
  private static final int INPUT_SLOT = 0;
  private static final int MACHINE_SLOT_COUNT = 1;
  private final Container container;
  private final AncientLampFabricatorBlockEntity fabricator;

  public AncientLampFabricatorMenu(int containerId, Inventory playerInventory) {
    this(containerId, playerInventory, new SimpleContainer(MACHINE_SLOT_COUNT), null);
  }

  public AncientLampFabricatorMenu(
    int containerId,
    Inventory playerInventory,
    Container container,
    AncientLampFabricatorBlockEntity fabricator
  ) {
    super(SkramMenus.ANCIENT_LAMP_FABRICATOR.get(), containerId);
    this.container = container;
    this.fabricator = fabricator;

    this.addSlot(new Slot(container, INPUT_SLOT, 80, 33) {
      @Override
      public boolean mayPlace(ItemStack stack) {
        return stack.is(SkramItems.CORRUNDUM_INGOT.get());
      }

      @Override
      public int getMaxStackSize() {
        return 1;
      }
    });

    this.addStandardInventorySlots(playerInventory, 8, 84);
  }

  public boolean canCraft(Player player) {
    return this.container.getItem(INPUT_SLOT).is(SkramItems.CORRUNDUM_INGOT.get())
      && AncientLampFabricatorBlockEntity.hasEnoughExperience(player);
  }

  @Override
  public boolean clickMenuButton(Player player, int buttonId) {
    if (buttonId != CRAFT_BUTTON_ID || this.fabricator == null || !this.stillValid(player)) return false;
    if (!this.fabricator.craft(player)) return false;
    this.broadcastChanges();
    return true;
  }

  @Override
  public ItemStack quickMoveStack(Player player, int slotIndex) {
    if (slotIndex < 0 || slotIndex >= this.slots.size()) return ItemStack.EMPTY;
    Slot slot = this.slots.get(slotIndex);
    if (!slot.hasItem() || !slot.mayPickup(player)) return ItemStack.EMPTY;

    ItemStack original = slot.getItem();
    ItemStack moved = original.copy();

    if (slotIndex < MACHINE_SLOT_COUNT) {
      if (!this.moveItemStackTo(original, MACHINE_SLOT_COUNT, this.slots.size(), true)) {
        return ItemStack.EMPTY;
      }
    } else if (original.is(SkramItems.CORRUNDUM_INGOT.get())) {
      if (!this.moveItemStackTo(original, INPUT_SLOT, INPUT_SLOT + 1, false)) {
        return ItemStack.EMPTY;
      }
    } else if (slotIndex < MACHINE_SLOT_COUNT + 27) {
      if (!this.moveItemStackTo(original, MACHINE_SLOT_COUNT + 27, this.slots.size(), false)) {
        return ItemStack.EMPTY;
      }
    } else if (!this.moveItemStackTo(original, MACHINE_SLOT_COUNT, MACHINE_SLOT_COUNT + 27, false)) {
      return ItemStack.EMPTY;
    }

    if (original.isEmpty()) {
      slot.setByPlayer(ItemStack.EMPTY);
    } else {
      slot.setChanged();
    }
    return moved;
  }

  @Override
  public boolean stillValid(Player player) {
    return this.container.stillValid(player);
  }
}
