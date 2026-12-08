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

public class VoidEffect extends MobEffect {

  public static final String NAME = "void";

  public VoidEffect(MobEffectCategory category, int color) {
    super(category, color);
  }

  @Override
  public boolean applyEffectTick(@NonNull ServerLevel level, LivingEntity mob, int amplification) {
    if (mob.tickCount % 50 != 0) return true;

    Registry<DamageType> dTypeReg = mob.damageSources().damageTypes;
    Holder.Reference<DamageType> dType = dTypeReg.get(NeoForgeMod.POISON_DAMAGE).orElse(dTypeReg.getOrThrow(DamageTypes.MAGIC));
    mob.hurtServer(level, new DamageSource(dType), 0.5F);

    return true;
  }

  @Override
  public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
    return true;
  }
}
