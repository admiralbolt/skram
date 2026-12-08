package com.avi.skram.item.curios.necklace;

import com.avi.skram.Skram;
import com.avi.skram.item.SkramItems;
import com.avi.skram.utils.MinecraftUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class EnderNecklace extends Item implements ICurioItem {

  public static final String NAME = "ender_necklace";

  public EnderNecklace(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants immunity to blindness, can't be targeted by endermangs, and weakness to water."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  @EventBusSubscriber(modid = Skram.MODID)
  public static class EnderNecklaceHandler {
    @SubscribeEvent
    public static void onTick(PlayerTickEvent.Pre event) {
      if (event.getEntity().level().isClientSide()) return;
      if (!MinecraftUtils.curioEquipped(event.getEntity(), SkramItems.ENDER_NECKLACE.get())) return;
      if (!event.getEntity().isInWaterOrRain()) return;

      ServerLevel level = (ServerLevel) event.getEntity().level();
      if (event.getEntity().getInvulnerableTime() <= 0) {
        event.getEntity().hurtServer(level, new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.DROWN)), 2.0f);
        event.getEntity().setInvulnerableTime(10);
      }
    }

    @SubscribeEvent
    public static void onTargetedEvent(LivingChangeTargetEvent event) {
      if (event.getEntity().level().isClientSide()) return;
      if (!(event.getEntity() instanceof Enderman mang)) return;
      if (!MinecraftUtils.curioEquipped(event.getNewAboutToBeSetTarget(), SkramItems.ENDER_NECKLACE.get())) return;

      event.setNewAboutToBeSetTarget(mang.getTarget());
    }

    @SubscribeEvent
    public static void onEffectApplied(MobEffectEvent.Applicable event) {
      if (!MinecraftUtils.curioEquipped(event.getEntity(), SkramItems.ENDER_NECKLACE.get())) return;
      if (event.getEffectInstance().getEffect() != MobEffects.BLINDNESS) return;

      event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
    }
  }
}
