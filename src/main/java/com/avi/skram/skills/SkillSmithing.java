package com.avi.skram.skills;

import com.avi.skram.item.SkramItems;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.entity.player.AnvilCraftEvent;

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

  public SkillSmithing() {
    super(NAME, 1, 0);
    this.enabledAbilities = new boolean[]{true, true, true};
  }

  public SkillSmithing(ByteBuf buffer) {
    super(buffer);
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

  public static void handleAnvilUpdate(AnvilUpdateEvent event) {
    // Check to see if it's a repair event.
    ItemStack left = event.getLeft();
    ItemStack right = event.getRight();
    if (!left.isValidRepairItem(right)) return;

    Player player = event.getPlayer();
    SkillSmithing smithing = player.getData(Skills.SMITHING);
    ItemStack output = event.getOutput();
    if (smithing.enabledAbilities[ENHANCE_REPAIR_INDEX]) {
      int additionalRepair = (int) ((left.getDamageValue() - output.getDamageValue()) * smithing.getRepairBonus());
      output.setDamageValue(output.getDamageValue() - additionalRepair);
    }
  }

  public static void handleAnvilCraft(AnvilCraftEvent.Pre event) {
    // Make sure it's a repair event!
    ItemStack left = event.getLeft();
    ItemStack right = event.getRight();
    if (!left.isValidRepairItem(right)) return;

    Player player = event.getEntity();
    SkillSmithing smithing = player.getData(Skills.SMITHING);
    ItemStack output = event.getOutput();

    if (player.level().isClientSide()) return;

    smithing.addXp(player, 2 * (left.getDamageValue() - output.getDamageValue()));
  }

  @Override
  public java.util.List<AbilityDescription> getAbilityDescriptions() {
    return java.util.List.of(
      new AbilityDescription("Furnace Speed: +" + (int) (100 * this.getSmithingSpeed()) + "%.", SMITHING_SPEED_INDEX),
      new AbilityDescription("Double Production Chance: " + (int) (100 * this.getDoubleProductionChance()) + "%.", DOUBLE_PRODUCTION_INDEX),
      new AbilityDescription("Enhance Repairs: +" + (int) (100 * this.getRepairBonus()) + "%.", ENHANCE_REPAIR_INDEX)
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
