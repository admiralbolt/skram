package com.avi.skram.blocks;

import com.avi.skram.Skram;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class SlotMachineBlock extends Block {

  public static final String NAME = "slot_machine";
  public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
  public static final ResourceKey<net.minecraft.world.level.storage.loot.LootTable> LOOT_TABLE =
    ResourceKey.create(
      Registries.LOOT_TABLE,
      Identifier.fromNamespaceAndPath(Skram.MODID, "slot_machine")
    );

  public SlotMachineBlock(BlockBehaviour.Properties properties) {
    super(properties);
    this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
  }

  @Override
  public @NonNull BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
    return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
  }

  @Override
  protected @NonNull BlockState rotate(@NonNull BlockState state, @NonNull Rotation rotation) {
    return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
  }

  @Override
  protected @NonNull BlockState mirror(@NonNull BlockState state, @NonNull Mirror mirror) {
    return this.rotate(state, mirror.getRotation(state.getValue(FACING)));
  }

  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(FACING);
  }

  @Override
  protected @NonNull InteractionResult useItemOn(
    @NonNull ItemStack stack,
    @NonNull BlockState state,
    @NonNull Level level,
    @NonNull BlockPos pos,
    @NonNull Player player,
    @NonNull InteractionHand hand,
    @NonNull BlockHitResult hitResult
  ) {
    if (!stack.is(Items.EMERALD)) return InteractionResult.TRY_WITH_EMPTY_HAND;
    if (level instanceof net.minecraft.server.level.ServerLevel serverLevel) {
      roll(serverLevel, pos, player, stack);
    }
    return InteractionResult.SUCCESS_SERVER;
  }

  public static BlockBehaviour.Properties properties(ResourceKey<Block> blockId) {
    return BlockBehaviour.Properties.of()
      .mapColor(MapColor.METAL)
      .requiresCorrectToolForDrops()
      .strength(4.0F, 6.0F)
      .sound(SoundType.METAL)
      .setId(blockId);
  }

  public static void roll(ServerLevel level, BlockPos pos, Player player, ItemStack paymentStack) {
    ItemStack payment = paymentStack.copyWithCount(1);
    LootParams params = new LootParams.Builder(level)
      .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
      .withParameter(LootContextParams.THIS_ENTITY, player)
      .withParameter(LootContextParams.TOOL, payment)
      .withLuck(player.getLuck())
      .create(LootContextParamSets.VAULT);

    LootTable lootTable = level.getServer().reloadableRegistries()
      .getLootTable(SlotMachineBlock.LOOT_TABLE);
    List<ItemStack> rewards = lootTable.getRandomItems(params);

    paymentStack.consume(1, player);
    player.awardStat(Stats.ITEM_USED.get(Items.EMERALD));
    level.playSound(null, pos, SoundEvents.VAULT_INSERT_ITEM, SoundSource.BLOCKS);

    for (ItemStack reward : rewards) {
      Block.popResourceFromFace(level, pos, Direction.UP, reward);
    }

    if (!rewards.isEmpty()) {
      level.playSound(null, pos, SoundEvents.VAULT_EJECT_ITEM, SoundSource.BLOCKS);
    }
  }
}
