package com.avi.skram.perks;

import com.avi.skram.skills.SkillAcrobatics;
import com.avi.skram.skills.SkillFarming;
import com.google.common.collect.ImmutableMap;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.List;
import java.util.Map;

public class PerkSoftLanding extends Perk {
  public static final String NAME = "soft_landing";
  public static final String DESCRIPTION = "Falling no longer disturbs crops.";
  public static final Map<String, Integer> REQUIRED_SKILLS = ImmutableMap.<String, Integer>builder()
    .put(SkillAcrobatics.NAME, 25)
    .put(SkillFarming.NAME, 15)
    .build();
  public static final StreamCodec<ByteBuf, PerkSoftLanding> STREAM_CODEC = StreamCodec.ofMember(Perk::encode, PerkSoftLanding::new);

  public static List<ItemStack> getResearchCost(RegistryAccess registryAccess) {
    ItemStack enchantedBook = new ItemStack(Items.ENCHANTED_BOOK);
    Holder<Enchantment> featherFalling = registryAccess.lookupOrThrow(Registries.ENCHANTMENT)
      .get(Enchantments.FEATHER_FALLING)
      .orElseThrow();
    enchantedBook.enchant(featherFalling, 3);

    return List.of(
      new ItemStack(Items.FEATHER, 128),
      new ItemStack(Items.GOLDEN_BOOTS, 4),
      enchantedBook
    );
  }

  @Override
  public List<ItemStack> getResearchCost(Player player) {
    return getResearchCost(player.level().registryAccess());
  }

  public PerkSoftLanding() {
    super(NAME, DESCRIPTION, REQUIRED_SKILLS);
  }

  public PerkSoftLanding(ByteBuf buffer) {
    super(buffer, DESCRIPTION, REQUIRED_SKILLS);
  }

  public static void handleTrample(BlockEvent.FarmlandTrampleEvent event) {
    if (!(event.getEntity() instanceof Player player)) return;

    PerkSoftLanding perk = player.getData(Perks.SOFT_LANDING);
    if (!perk.isFullyEnabled()) return;

    event.setCanceled(true);
  }
}
