package com.avi.skram.item.curios.necklace;

import com.avi.skram.effect.SkramEffects;
import com.avi.skram.item.SkramItems;
import com.avi.skram.utils.MinecraftUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class StoneOfTheSea extends Item implements ICurioItem {

  public static final String NAME = "stone_of_the_sea";

  public StoneOfTheSea(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants water breathing & dolphins grace. While in water gain resistance."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  @Override
  public void curioTick(SlotContext slotContext, ItemStack stack) {
    if (slotContext.entity().tickCount % 10 != 0) return;
    if (!MinecraftUtils.curioEquipped(slotContext.entity(), SkramItems.STONE_OF_THE_SEA.get())) return;

    int waterBreathingDuration = slotContext.entity().hasEffect(MobEffects.WATER_BREATHING) ? 11 : 20;
    slotContext.entity().addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, waterBreathingDuration, 0, true, true));
    int dolphinsGraceDuration = slotContext.entity().hasEffect(MobEffects.DOLPHINS_GRACE) ? 11 : 20;
    slotContext.entity().addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, dolphinsGraceDuration, 0, true, true));

    if (slotContext.entity().isInWater()) {
      int resistanceDuration = slotContext.entity().hasEffect(MobEffects.RESISTANCE) ? 11 : 20;
      slotContext.entity().addEffect(new MobEffectInstance(MobEffects.RESISTANCE, resistanceDuration, 0, true, true));
    }
  }
}
