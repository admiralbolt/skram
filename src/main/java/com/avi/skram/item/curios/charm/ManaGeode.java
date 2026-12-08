package com.avi.skram.item.curios.charm;

import com.avi.skram.Skram;
import com.avi.skram.magic.SkramMagic;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jspecify.annotations.NonNull;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.function.Consumer;

public class ManaGeode extends Item implements ICurioItem {

  public static final String NAME = "mana_geode";
  public static final Identifier MANA_GEODE_CAPACITY = Identifier.fromNamespaceAndPath(Skram.MODID, "mana_geode_capacity");
  public static final int MANA_CAPACITY_BONUS = 750;

  public ManaGeode(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants +" + MANA_CAPACITY_BONUS + " Max Mana."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  @Override
  public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance manaCapacity = attributes.getInstance(SkramMagic.MAX_MANA);
    if (manaCapacity == null) return;

    manaCapacity.addOrReplacePermanentModifier(new AttributeModifier(MANA_GEODE_CAPACITY, MANA_CAPACITY_BONUS, AttributeModifier.Operation.ADD_VALUE));
  }

  @Override
  public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance manaCapacity = attributes.getInstance(SkramMagic.MAX_MANA);
    if (manaCapacity == null) return;

    manaCapacity.removeModifier(MANA_GEODE_CAPACITY);
  }
}
