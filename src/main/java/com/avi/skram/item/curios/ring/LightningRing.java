package com.avi.skram.item.curios.ring;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class LightningRing extends Item implements ICurioItem {

  public static final String NAME = "lightning_ring";
  public static final int CASTING_SPEED_REDUCTION = 25;

  public LightningRing(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Increase casting speed by " + CASTING_SPEED_REDUCTION + "%"));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }
}
