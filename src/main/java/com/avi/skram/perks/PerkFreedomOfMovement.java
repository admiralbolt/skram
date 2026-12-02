package com.avi.skram.perks;

import com.avi.skram.skills.SkillAthletics;
import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.List;
import java.util.Map;

public class PerkFreedomOfMovement extends Perk {
  public static final String NAME = "freedom_of_movement";
  public static final String DESCRIPTION = "Gain immunity to slowness, and instantly destroy cobwebs on touching them.";
  public static final Map<String, Integer> REQUIRED_SKILLS = ImmutableMap.<String, Integer>builder()
    .put(SkillAthletics.NAME, 50)
    .build();
  public static final StreamCodec<ByteBuf, PerkFreedomOfMovement> STREAM_CODEC = StreamCodec.ofMember(Perk::encode, PerkFreedomOfMovement::new);

  public static List<ItemStack> getResearchCost() {
    return List.of(
      new ItemStack(Items.COBWEB, 128),
      new ItemStack(Items.SOUL_SAND, 128),
      new ItemStack(Items.GOLDEN_BOOTS, 4)
    );
  }

  public PerkFreedomOfMovement() {
    super(NAME, DESCRIPTION, REQUIRED_SKILLS);
  }

  public PerkFreedomOfMovement(ByteBuf buffer) {
    super(buffer, DESCRIPTION, REQUIRED_SKILLS);
  }

  public static void breakCobwebs(PlayerTickEvent.Pre event) {
    Player player = event.getEntity();
    Level level = player.level();
    AABB box = player.getBoundingBox();

    PerkFreedomOfMovement perk = player.getData(Perks.FREEDOM_OF_MOVEMENT);
    if (!perk.isFullyEnabled()) return;

    BlockPos.betweenClosedStream(box).forEach(pos -> {
      if (!level.getBlockState(pos).is(Blocks.COBWEB)) return;

      level.destroyBlock(pos, true);
    });
  }
}