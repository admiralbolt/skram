package com.avi.skram.blocks.entity;

import com.avi.skram.blocks.SkramBlocks;
import com.avi.skram.inventory.AncientLampFabricatorMenu;
import com.avi.skram.item.SkillNameDataComponent;
import com.avi.skram.item.SkramItems;
import com.avi.skram.skills.Skills;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Prediction;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class AncientLampFabricatorBlockEntity extends BaseContainerBlockEntity implements WorldlyContainer {

  public static final String NAME = "ancient_lamp_fabricator";
  public static final int INPUT_SLOT = 0;
  public static final int XP_COST = 1395;
  public static final int CONTAINER_SIZE = 1;

  private NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

  public AncientLampFabricatorBlockEntity(BlockPos pos, BlockState state) {
    super(SkramBlocks.ANCIENT_LAMP_FABRICATOR_BLOCK_ENTITY.get(), pos, state);
  }

  @Override
  protected @NonNull Component getDefaultName() {
    return Component.translatable("container.ancient_lamp_fabricator");
  }

  @Override
  protected @NonNull NonNullList<ItemStack> getItems() {
    return this.items;
  }

  @Override
  protected void setItems(NonNullList<ItemStack> items) {
    this.items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    if (items.size() > INPUT_SLOT) this.items.set(INPUT_SLOT, items.get(INPUT_SLOT));
  }

  @Override
  protected void loadAdditional(net.minecraft.world.level.storage.ValueInput input) {
    super.loadAdditional(input);
    this.items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);
    ContainerHelper.loadAllItems(input, this.items);
  }

  @Override
  protected void saveAdditional(net.minecraft.world.level.storage.ValueOutput output) {
    super.saveAdditional(output);
    ContainerHelper.saveAllItems(output, this.items);
  }

  @Override
  protected AbstractContainerMenu createMenu(int containerId, Inventory inventory) {
    return new AncientLampFabricatorMenu(containerId, inventory, this, this);
  }

  @Override
  public int getContainerSize() {
    return CONTAINER_SIZE;
  }

  @Override
  public boolean canPlaceItem(int slot, ItemStack stack) {
    return slot == INPUT_SLOT && stack.is(SkramItems.CORRUNDUM_INGOT.get());
  }

  @Override
  public int[] getSlotsForFace(Direction side) {
    return new int[]{INPUT_SLOT};
  }

  @Override
  public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction direction) {
    return this.canPlaceItem(slot, stack);
  }

  @Override
  public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction direction) {
    return slot == INPUT_SLOT;
  }

  public boolean canCraft(Player player) {
    return !this.items.get(INPUT_SLOT).isEmpty()
      && this.items.get(INPUT_SLOT).is(SkramItems.CORRUNDUM_INGOT.get())
      && getTotalExperience(player) >= XP_COST;
  }

  public boolean craft(Player player) {
    if (!(this.level instanceof ServerLevel) || !this.canCraft(player)) return false;

    ItemStack lamp = new ItemStack(SkramItems.ANCIENT_LAMP.get());
    lamp.set(
      SkramItems.SKILL_NAME_DATA_COMPONENT.get(),
      new SkillNameDataComponent(Skills.getRandomSkill())
    );
    this.items.get(INPUT_SLOT).shrink(1);
    player.giveExperiencePoints(-XP_COST);
    this.setChanged();
    player.getInventory().add(lamp);
    if (!lamp.isEmpty()) player.drop(lamp, true, Prediction.PREDICTED);
    return true;
  }

  public static boolean hasEnoughExperience(Player player) {
    return getTotalExperience(player) >= XP_COST;
  }

  private static int getTotalExperience(Player player) {
    int level = player.experienceLevel;
    int pointsAtLevel = level <= 16
      ? level * level + 6 * level
      : level <= 31
        ? (int) (2.5F * level * level - 40.5F * level + 360.0F)
        : (int) (4.5F * level * level - 162.5F * level + 2220.0F);
    int pointsToNextLevel = level <= 15
      ? 2 * level + 7
      : level <= 30
        ? 5 * level - 38
        : 9 * level - 158;
    return pointsAtLevel + Math.round(player.experienceProgress * pointsToNextLevel);
  }

  @Override
  public boolean stillValid(Player player) {
    return this.level != null
      && this.level.getBlockEntity(this.worldPosition) == this
      && player.distanceToSqr(
        this.worldPosition.getX() + 0.5,
        this.worldPosition.getY() + 0.5,
        this.worldPosition.getZ() + 0.5
      ) <= 64.0;
  }
}
