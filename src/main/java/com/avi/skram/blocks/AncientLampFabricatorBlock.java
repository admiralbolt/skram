package com.avi.skram.blocks;

import com.avi.skram.blocks.entity.AncientLampFabricatorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class AncientLampFabricatorBlock extends BaseEntityBlock {

  public static final String NAME = "ancient_lamp_fabricator";

  public AncientLampFabricatorBlock(Properties properties) {
    super(properties);
  }

  @Override
  public @Nullable BlockEntity newBlockEntity(@NonNull BlockPos pos, @NonNull BlockState state) {
    return new AncientLampFabricatorBlockEntity(pos, state);
  }

  @Override
  protected @NonNull InteractionResult useWithoutItem(
    @NonNull BlockState state,
    @NonNull Level level,
    @NonNull BlockPos pos,
    @NonNull Player player,
    @NonNull BlockHitResult hitResult
  ) {
    if (!level.isClientSide() && level.getBlockEntity(pos) instanceof AncientLampFabricatorBlockEntity fabricator) {
      player.openMenu(fabricator);
    }
    return InteractionResult.SUCCESS;
  }

  @Override
  protected @NonNull RenderShape getRenderShape(@NonNull BlockState state) {
    return RenderShape.MODEL;
  }
}
