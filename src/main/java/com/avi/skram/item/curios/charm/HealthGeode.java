package com.avi.skram.item.curios.charm;

import com.avi.skram.Skram;
import com.avi.skram.magic.SkramMagic;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class HealthGeode extends Item implements ICurioItem {

  public static final String NAME = "health_geode";
  public static final Identifier HEALTH_GEODE_CAPACITY = Identifier.fromNamespaceAndPath(Skram.MODID, "health_geode_capacity");
  public static final int HEALTH_CAPACITY_BONUS = 6;

  public HealthGeode(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants +" + HEALTH_CAPACITY_BONUS + " Max Health."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  @Override
  public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance maxHealth = attributes.getInstance(Attributes.MAX_HEALTH);
    if (maxHealth == null) return;

    maxHealth.addOrReplacePermanentModifier(new AttributeModifier(HEALTH_GEODE_CAPACITY, HEALTH_CAPACITY_BONUS, AttributeModifier.Operation.ADD_VALUE));
  }

  @Override
  public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance maxHealth = attributes.getInstance(Attributes.MAX_HEALTH);
    if (maxHealth == null) return;

    maxHealth.removeModifier(HEALTH_GEODE_CAPACITY);
  }
}
