package com.avi.skram.item.curios.charm;

import com.avi.skram.effect.SkramEffects;
import com.avi.skram.item.SkramItems;
import com.avi.skram.utils.MathUtils;
import com.avi.skram.utils.MinecraftUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class SteelClaws extends Item implements ICurioItem {

  public static final String NAME = "steel_claws";
  public static final int BLEED_DURATION_TICKS = 100;

  public SteelClaws(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Melee attacks apply bleed for " + MathUtils.formatTicks(BLEED_DURATION_TICKS) + "."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  public static void handleDamageEvent(LivingDamageEvent.Pre event) {
    if (!(event.getSource().getDirectEntity() instanceof Player player)) return;
    if (player.level().isClientSide()) return;
    // Reliquary implemented their entities backwards for the handgun :/
    if (event.getSource().getEntity() instanceof Projectile) return;
    if (!MinecraftUtils.curioEquipped(player, SkramItems.STEEL_CLAWS.get())) return;

    event.getEntity().addEffect(new MobEffectInstance(SkramEffects.BLEED, 100, 0, false, true));
  }
}
