package com.avi.skram.perks;

import com.avi.skram.skills.SkillAcrobatics;
import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Map;

import static fr.samlegamer.potionring.util.PRFunc.ringSearch;

public class PerkSpaceJump extends Perk {

  public static final String NAME = "space_jump";
  public static final String DESCRIPTION = "Gain a double jump.";
  public static final Map<String, Integer> REQUIRED_SKILLS = ImmutableMap.<String, Integer>builder().put(SkillAcrobatics.NAME, 50).build();
  public static final StreamCodec<ByteBuf, PerkSpaceJump> STREAM_CODEC = StreamCodec.ofMember(Perk::encode, PerkSpaceJump::new);

  public static List<ItemStack> getResearchCost() {
    return List.of(
      new ItemStack(ringSearch("ring_of_jump_boost"))
    );
  }

  public PerkSpaceJump() {
    super(NAME, DESCRIPTION, REQUIRED_SKILLS);
  }

  public PerkSpaceJump(ByteBuf buffer) {
    super(buffer, DESCRIPTION, REQUIRED_SKILLS);
  }
}