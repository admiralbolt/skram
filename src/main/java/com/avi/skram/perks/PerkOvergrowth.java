package com.avi.skram.perks;

import com.avi.skram.skills.SkillFarming;
import com.avi.skram.skills.SkillMagic;
import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

import java.util.List;
import java.util.Map;

public class PerkOvergrowth extends Perk {
  public static final String NAME = "overgrowth";
  public static final String DESCRIPTION = "Harvesting a fully grown crop drops 1 xp.";
  public static final Map<String, Integer> REQUIRED_SKILLS = ImmutableMap.<String, Integer>builder()
    .put(SkillFarming.NAME, 30)
    .put(SkillMagic.NAME, 20)
    .build();
  public static final StreamCodec<ByteBuf, PerkOvergrowth> STREAM_CODEC = StreamCodec.ofMember(Perk::encode, PerkOvergrowth::new);

  public static List<ItemStack> getResearchCost() {
    return List.of(
      new ItemStack(Items.WHEAT_SEEDS, 512),
      new ItemStack(Items.EXPERIENCE_BOTTLE, 64)
    );
  }

  public PerkOvergrowth() {
    super(NAME, DESCRIPTION, REQUIRED_SKILLS);
  }

  public PerkOvergrowth(ByteBuf buffer) {
    super(buffer, DESCRIPTION, REQUIRED_SKILLS);
  }

  public static void addXpOrbToCropHarvest(BlockDropsEvent event) {
    if (!SkillFarming.XP_MAP.containsKey(event.getState().getBlock())) return;
    if (!(event.getBreaker() instanceof Player player)) return;

    PerkOvergrowth perk = player.getData(Perks.OVERGROWTH);
    if (!perk.isFullyEnabled()) return;

    event.setDroppedExperience(1);
  }
}
