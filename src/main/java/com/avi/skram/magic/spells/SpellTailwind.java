package com.avi.skram.magic.spells;

import com.avi.skram.audio.SkramSounds;
import com.avi.skram.effect.SkramEffects;
import com.avi.skram.skills.SkillMagic;
import com.avi.skram.skills.Skills;
import com.avi.skram.utils.MathUtils;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class SpellTailwind extends Spell {

  public static String NAME = "tailwind";
  public static int REQUIRED_MAGIC_LEVEL = 16;
  public static int COST = 2100;
  public static int CASTING_TICKS = 80;

  public static int DURATION_TICKS = 500;
  public static double RADIUS = 5;
  public static int AMPLIFIER = 1;

  public SpellTailwind() {
    super(NAME, REQUIRED_MAGIC_LEVEL, COST, CASTING_TICKS, SkramSounds.SPELL_CAST_GENERIC3);
  }

  @Override
  public void doEffect(Player player, BlockHitResult hitResult) {
    super.doEffect(player, hitResult);

    SkillMagic magic = player.getData(Skills.MAGIC);
    int duration = (int) ((1 + magic.getSpellPower()) * DURATION_TICKS);

    List<Entity> entities = player.level().getEntities(
      player,
      player.getBoundingBox().inflate(RADIUS),
      entity -> (entity.distanceToSqr(player) < RADIUS * RADIUS) && (entity instanceof Player || entity instanceof Animal)
    );
    entities.add(player);

    for (Entity entity : entities) {
      if (!(entity instanceof LivingEntity live)) continue;

      live.addEffect(new MobEffectInstance(MobEffects.SPEED, duration, AMPLIFIER, false, true));
      live.addEffect(new MobEffectInstance(SkramEffects.TAILWIND, duration, AMPLIFIER, false, true));
    }


  }

  @Override
  public String getDescription(Player player) {
    SkillMagic magic = player.getData(Skills.MAGIC);
    return String.format("Appy Speed Lvl. 2 and Tailwind Lvl. 2 to all Players & Animals within %d blocks of you for %s.",
      (int) RADIUS, MathUtils.formatTicks((int) ((1 + magic.getSpellPower()) * DURATION_TICKS))
    );
  }
}
