package com.avi.skram.item.curios.charm;

import com.avi.skram.Skram;
import com.avi.skram.item.SkramItems;
import com.avi.skram.item.SpellNameDataComponent;
import com.avi.skram.magic.SkramMagic;
import com.avi.skram.magic.spells.Spell;
import com.avi.skram.magic.spells.Spells;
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

public class ManaEarrings extends Item implements ICurioItem {

  public static String NAME = "mana_earrings";

  public static final Identifier MANA_EARRING_REGEN = Identifier.fromNamespaceAndPath(Skram.MODID, "mana_earring_regen");

  public ManaEarrings(Properties properties) {
    super(properties);
  }

  @Override
  public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display, @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
    builder.accept(Component.literal("Grants +0.25 Mana Regen."));
    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
  }

  @Override
  public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance manaRegen = attributes.getInstance(SkramMagic.MANA_REGENERATION);
    if (manaRegen == null) return;

    manaRegen.addOrReplacePermanentModifier(new AttributeModifier(MANA_EARRING_REGEN, 0.25, AttributeModifier.Operation.ADD_VALUE));
  }

  @Override
  public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
    AttributeMap attributes = slotContext.entity().getAttributes();

    AttributeInstance manaRegen = attributes.getInstance(SkramMagic.MANA_REGENERATION);
    if (manaRegen == null) return;

    manaRegen.removeModifier(MANA_EARRING_REGEN);
  }


}
