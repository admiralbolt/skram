package com.avi.skram.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.NeoForgeMod;
import org.jspecify.annotations.NonNull;

public class BleedEffect extends MobEffect {

  public static final String NAME = "bleed";

  public BleedEffect(MobEffectCategory category, int color) {
    super(category, color);
  }

  public boolean applyEffectTick(@NonNull ServerLevel level, LivingEntity mob, int amplification) {
    Registry<DamageType> dTypeReg = mob.damageSources().damageTypes;
    Holder.Reference<DamageType> dType = dTypeReg.get(NeoForgeMod.POISON_DAMAGE).orElse(dTypeReg.getOrThrow(DamageTypes.MAGIC));
    mob.hurtServer(level, new DamageSource(dType), 1.0F);

    return true;
  }

  public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
    int interval = 25 >> amplification;
    return interval <= 0 || tickCount % interval == 0;
  }
}
