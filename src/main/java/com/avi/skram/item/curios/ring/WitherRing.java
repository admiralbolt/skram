package com.avi.skram.item.curios.ring;

import com.avi.skram.item.SkramItems;
import com.avi.skram.utils.MinecraftUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class WitherRing extends Item implements ICurioItem {

  public static final String NAME = "wither_ring";

  public WitherRing(Properties properties) {
    super(properties);
  }

  @Override
  public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
    slotContext.entity().removeEffect(MobEffects.WITHER);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants immunity to Wither."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  public static void handleEffectApplied(MobEffectEvent.Applicable event) {
    if (event.getEffectInstance().getEffect() == MobEffects.WITHER) {
      if (MinecraftUtils.curioEquipped(event.getEntity(), SkramItems.WITHER_RING.get())) {
        event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
      }
    }
  }

}