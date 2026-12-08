package com.avi.skram.item.curios.charm;

import com.avi.skram.item.SkramItems;
import com.avi.skram.utils.MinecraftUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class GruesomeCharm extends Item implements ICurioItem {

  public static final String NAME = "gruesome_charm";
  public static final int DAMAGE_INCREASE = 25;

  public GruesomeCharm(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Take and deal +" + DAMAGE_INCREASE + "% damage."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  public static void handleDamageEvent(LivingDamageEvent.Pre event) {
    if (event.getEntity().level().isClientSide()) return;
    Player player = null;
    if (event.getSource().getEntity() instanceof Player) {
      player = (Player) event.getSource().getEntity();
    } else if (event.getSource().getDirectEntity() instanceof Player) {
      player = (Player) event.getSource().getDirectEntity();
    } else if (event.getEntity() instanceof Player) {
      player = (Player) event.getEntity();
    }
    if (!MinecraftUtils.curioEquipped(player, SkramItems.GRUESOME_CHARM.get())) return;

    event.setNewDamage(event.getNewDamage() * (1.0f + ((float) DAMAGE_INCREASE) / 100.0f));
  }
}
