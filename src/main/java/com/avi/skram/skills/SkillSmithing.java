package com.avi.skram.skills;

import com.avi.skram.Skram;
import com.avi.skram.item.SkramItems;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.entity.player.AnvilCraftEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import org.w3c.dom.Attr;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SkillSmithing extends Skill {

  public static final String NAME = "smithing";
  public static final StreamCodec<ByteBuf, SkillSmithing> STREAM_CODEC = StreamCodec.ofMember(Skill::encode, SkillSmithing::new);
  public static final String DESCRIPTION = """
    Mr. Smith.
    
    Smithing Speed and XP gained for brewing are tied directly to the furnace itself. Furnaces YOU place will be marked as yours, and will burn faster based on YOUR level and give YOU XP.
    If you smelt in someone else's furnace, THEY will get XP.
    If you open the furnace interface and see your name, it is YOUR furnace.
    If you open the furnace interface and see someone else's name, it is THEIR furnace.
    
    XP is gained for repairing items, and smelting stuff:
    """;
  public static Map<Item, Integer> XP_MAP;

  public static final int SMITHING_SPEED_INDEX = 0;
  public static final int DOUBLE_PRODUCTION_INDEX = 1;
  public static final int ENHANCE_REPAIR_INDEX = 2;
  public static final int SHARPENED_EDGE_INDEX = 3;

  public static final Identifier SHARPENED_EDGE = Identifier.fromNamespaceAndPath(Skram.MODID, "smithing_sharpened_edge");

  public SkillSmithing() {
    super(NAME, 1, 0);
    this.enabledAbilities = new boolean[]{true, true, true, true};
  }

  public SkillSmithing(ByteBuf buffer) {
    super(buffer);
    this.ensureSharpenedEdgeAbility();
  }

  private void ensureSharpenedEdgeAbility() {
    if (this.enabledAbilities.length <= SHARPENED_EDGE_INDEX) {
      int previousLength = this.enabledAbilities.length;
      this.enabledAbilities = Arrays.copyOf(this.enabledAbilities, SHARPENED_EDGE_INDEX + 1);
      this.enabledAbilities[previousLength] = true;
    }
  }

  @Override
  public void deserialize(net.minecraft.world.level.storage.ValueInput input) {
    super.deserialize(input);
    this.ensureSharpenedEdgeAbility();
  }

  public static void setupXPMap() {
    XP_MAP = new HashMap<>();

    // Ingots.
    XP_MAP.put(SkramItems.ASTRALITE_INGOT.get(), 800);
    XP_MAP.put(Items.COPPER_INGOT, 200);
    XP_MAP.put(SkramItems.CORRUNDUM_INGOT.get(), 400);
    XP_MAP.put(Items.IRON_INGOT, 240);
    XP_MAP.put(Items.GOLD_INGOT, 340);
    XP_MAP.put(Items.NETHERITE_SCRAP, 520);
    XP_MAP.put(SkramItems.SILVER_INGOT.get(), 350);

    // Nuggets, from smelting things down.
    XP_MAP.put(Items.COPPER_NUGGET, 40);
    XP_MAP.put(Items.IRON_NUGGET, 60);
    XP_MAP.put(Items.GOLD_NUGGET, 80);

    // Stone.
    XP_MAP.put(Items.STONE, 40);
    XP_MAP.put(Items.SMOOTH_STONE, 40);
    XP_MAP.put(Items.CRACKED_STONE_BRICKS, 40);
    XP_MAP.put(Items.DEEPSLATE, 40);
    XP_MAP.put(Items.CRACKED_DEEPSLATE_BRICKS, 40);
    XP_MAP.put(Items.CRACKED_DEEPSLATE_TILES, 40);
    XP_MAP.put(Items.SMOOTH_SANDSTONE, 80);
    XP_MAP.put(Items.SMOOTH_RED_SANDSTONE, 120);
    XP_MAP.put(Items.CRACKED_NETHER_BRICKS, 80);
    XP_MAP.put(Items.SMOOTH_BASALT, 40);
    XP_MAP.put(Items.CRACKED_POLISHED_BLACKSTONE_BRICKS, 40);
    XP_MAP.put(Items.SMOOTH_QUARTZ, 40);
    XP_MAP.put(Items.TERRACOTTA, 80);

    for (Item item : Items.GLAZED_TERRACOTTA.asList()) {
      XP_MAP.put(item, 120);
    }

    // Misc.
    XP_MAP.put(Items.GLASS, 60);
    XP_MAP.put(Items.BRICK, 80);
    XP_MAP.put(Items.NETHER_BRICK, 100);
    XP_MAP.put(Items.RESIN_BRICK, 120);
  }

  @Override
  public void addXp(Player player, double xp) {
    super.addXp(player, xp);
    player.setData(Skills.SMITHING, player.getData(Skills.SMITHING));
  }

  public float getSmithingSpeed() {
    return 0.03f * this.level;
  }

  public double getDoubleProductionChance() {
    return 0.01 * this.level;
  }

  public double getRepairBonus() {
    return 0.02 * this.level;
  }

  public double getSharpenedEdgeBonus() {
    return 0.02 * this.level;
  }

  public static void handleDamageEvent(LivingDamageEvent.Pre event) {
    if (!(event.getSource().getDirectEntity() instanceof Player player)) return;
    if (event.getSource().getEntity() instanceof Projectile) return;
    if (player.level().isClientSide()) return;

    SkillSmithing smithing = player.getData(Skills.SMITHING);
    if (smithing.enabledAbilities[SHARPENED_EDGE_INDEX]) {
      event.setNewDamage(event.getNewDamage() * (float) (1 + smithing.getSharpenedEdgeBonus()));
    }
  }

  public static void handleAnvilUpdate(AnvilUpdateEvent event) {
    // Check to see if it's a repair event.
    ItemStack left = event.getLeft();
    ItemStack right = event.getRight();
    if (left.isValidRepairItem(right)) {
      Player player = event.getPlayer();
      SkillSmithing smithing = player.getData(Skills.SMITHING);
      ItemStack output = event.getOutput();
      if (smithing.enabledAbilities[ENHANCE_REPAIR_INDEX]) {
        int additionalRepair = (int) ((left.getDamageValue() - output.getDamageValue()) * smithing.getRepairBonus());
        output.setDamageValue(output.getDamageValue() - additionalRepair);
      }
      return;
    }

    // Check to see if it's a sharpening event.
    if (right.getItem() == SkramItems.SHARPENING_STONE.get() && (left.is(ItemTags.SWORDS) || left.is(ItemTags.AXES) || left.is(ItemTags.SPEARS))) {
      Player player = event.getPlayer();
      SkillSmithing smithing = player.getData(Skills.SMITHING);
      if (!smithing.enabledAbilities[SHARPENED_EDGE_INDEX]) return;

      ItemAttributeModifiers modifiers = left.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
      AttributeModifier bonusDamage = new AttributeModifier(
        SHARPENED_EDGE,
        smithing.getSharpenedEdgeBonus(),
        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
      );
      ItemStack output = left.copy();
      output.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers.withModifierAdded(
        Attributes.ATTACK_DAMAGE,
        bonusDamage,
        EquipmentSlotGroup.MAINHAND
      ));
      event.setOutput(output);
      event.setXpCost(10);
    }
  }

  public static void handleAnvilCraft(AnvilCraftEvent.Pre event) {
    // Make sure it's a repair event!
    ItemStack left = event.getLeft();
    ItemStack right = event.getRight();
    if (left.isValidRepairItem(right)) {
      Player player = event.getEntity();
      if (player.level().isClientSide()) return;

      SkillSmithing smithing = player.getData(Skills.SMITHING);
      ItemStack output = event.getOutput();

      smithing.addXp(player, 2 * (left.getDamageValue() - output.getDamageValue()));
    }

    if (right.getItem() == SkramItems.SHARPENING_STONE.get() && (left.is(ItemTags.SWORDS) || left.is(ItemTags.AXES) || left.is(ItemTags.SPEARS))) {
      Player player = event.getEntity();
      if (player.level().isClientSide()) return;

      SkillSmithing smithing = player.getData(Skills.SMITHING);
      smithing.addXp(player, 600);
    }
  }

  @Override
  public java.util.List<AbilityDescription> getAbilityDescriptions() {
    return java.util.List.of(
      new AbilityDescription("Furnace Speed: +" + (int) (100 * this.getSmithingSpeed()) + "%.", SMITHING_SPEED_INDEX),
      new AbilityDescription("Double Production Chance: " + (int) (100 * this.getDoubleProductionChance()) + "%.", DOUBLE_PRODUCTION_INDEX),
      new AbilityDescription("Enhance Repairs: +" + (int) (100 * this.getRepairBonus()) + "%.", ENHANCE_REPAIR_INDEX),
      new AbilityDescription("Sharpened Edge: +" + (int) (100 * this.getSharpenedEdgeBonus()) + "%.", SHARPENED_EDGE_INDEX)
    );
  }

  @Override
  public String getDescription() {
    return DESCRIPTION;
  }

  @Override
  public Map<Item, Integer> getItemXpMap() {
    return XP_MAP;
  }

}
