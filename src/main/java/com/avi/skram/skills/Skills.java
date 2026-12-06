package com.avi.skram.skills;

import com.avi.skram.Skram;
import com.avi.skram.client.SkramClientSkillHooks;
import com.avi.skram.perks.Perks;
import com.mojang.datafixers.util.Pair;
import com.teammetallurgy.aquaculture.init.AquaItems;
import net.blay09.mods.waystones.block.ModBlocks;
import net.blay09.mods.waystones.item.ModItems;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

public class Skills {

  // Lord forgive me, for I have sinned.
  // Most of the pain here was just the fact that I can't use a generic type like:
  //   Supplier<AttachmentType<? extends Skill>>
  // As a result of using the non-typed Supplier, there WILL be unchecked casting.
  public static Map<String, Supplier> SKILLS_BY_NAME;

  public static Supplier<AttachmentType<SkillAcrobatics>> ACROBATICS;
  public static Supplier<AttachmentType<SkillAthletics>> ATHLETICS;
  public static Supplier<AttachmentType<SkillBotany>> BOTANY;
  public static Supplier<AttachmentType<SkillBrewing>> BREWING;
  public static Supplier<AttachmentType<SkillCooking>> COOKING;
  public static Supplier<AttachmentType<SkillDemolition>> DEMOLITION;
  public static Supplier<AttachmentType<SkillDigging>> DIGGING;
  public static Supplier<AttachmentType<SkillFarming>> FARMING;
  public static Supplier<AttachmentType<SkillFishing>> FISHING;
  public static Supplier<AttachmentType<SkillHealth>> HEALTH;
  public static Supplier<AttachmentType<SkillHusbandry>> HUSBANDRY;
  public static Supplier<AttachmentType<SkillMagic>> MAGIC;
  public static Supplier<AttachmentType<SkillMelee>> MELEE;
  public static Supplier<AttachmentType<SkillMercantile>> MERCANTILE;
  public static Supplier<AttachmentType<SkillMining>> MINING;
  public static Supplier<AttachmentType<SkillRanged>> RANGED;
  public static Supplier<AttachmentType<SkillSailing>> SAILING;
  public static Supplier<AttachmentType<SkillSmithing>> SMITHING;
  public static Supplier<AttachmentType<SkillStealth>> STEALTH;
  public static Supplier<AttachmentType<SkillWoodcutting>> WOODCUTTING;

  // Map skills to the item used for their icon.
  public static Map<String, Identifier> SKILL_ICONS;
  public static Identifier DEFAULT_ICON = Identifier.withDefaultNamespace("textures/item/cow_spawn_egg.png");

  public static Map<Block, Pair<String, Integer>> REQUIRED_LEVELS_FOR_BLOCK;
  public static Map<Item, Pair<String, Integer>> REQUIRED_LEVELS_FOR_ITEM;

  public static void register() {
    SKILLS_BY_NAME = new HashMap<>();
    Perks.SKILLS_TO_PERKS = new HashMap<>();

    ACROBATICS = Skram.ATTACHMENT_TYPES.register(
      SkillAcrobatics.NAME, () -> AttachmentType.serializable(() -> new SkillAcrobatics())
        .sync(new SkillSyncHandler<>(SkillAcrobatics.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillAcrobatics.NAME, ACROBATICS);
    Perks.SKILLS_TO_PERKS.put(SkillAcrobatics.NAME, new ArrayList<>());

    ATHLETICS = Skram.ATTACHMENT_TYPES.register(
      SkillAthletics.NAME, () -> AttachmentType.serializable(() -> new SkillAthletics())
        .sync(new SkillSyncHandler<>(SkillAthletics.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillAthletics.NAME, ATHLETICS);
    Perks.SKILLS_TO_PERKS.put(SkillAthletics.NAME, new ArrayList<>());

    BOTANY = Skram.ATTACHMENT_TYPES.register(
      SkillBotany.NAME, () -> AttachmentType.serializable(() -> new SkillBotany())
        .sync(new SkillSyncHandler<>(SkillBotany.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillBotany.NAME, BOTANY);
    Perks.SKILLS_TO_PERKS.put(SkillBotany.NAME, new ArrayList<>());

    BREWING = Skram.ATTACHMENT_TYPES.register(
      SkillBrewing.NAME, () -> AttachmentType.serializable(() -> new SkillBrewing())
        .sync(new SkillSyncHandler<>(SkillBrewing.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillBrewing.NAME, BREWING);
    Perks.SKILLS_TO_PERKS.put(SkillBrewing.NAME, new ArrayList<>());

    COOKING = Skram.ATTACHMENT_TYPES.register(
      SkillCooking.NAME, () -> AttachmentType.serializable(() -> new SkillCooking())
        .sync(new SkillSyncHandler<>(SkillCooking.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillCooking.NAME, COOKING);
    Perks.SKILLS_TO_PERKS.put(SkillCooking.NAME, new ArrayList<>());

    DEMOLITION = Skram.ATTACHMENT_TYPES.register(
      SkillDemolition.NAME, () -> AttachmentType.serializable(() -> new SkillDemolition())
        .sync(new SkillSyncHandler<>(SkillDemolition.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillDemolition.NAME, DEMOLITION);
    Perks.SKILLS_TO_PERKS.put(SkillDemolition.NAME, new ArrayList<>());

    DIGGING = Skram.ATTACHMENT_TYPES.register(
      SkillDigging.NAME, () -> AttachmentType.serializable(() -> new SkillDigging())
        .sync(new SkillSyncHandler<>(SkillDigging.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillDigging.NAME, DIGGING);
    Perks.SKILLS_TO_PERKS.put(SkillDigging.NAME, new ArrayList<>());

    FARMING = Skram.ATTACHMENT_TYPES.register(
      SkillFarming.NAME, () -> AttachmentType.serializable(() -> new SkillFarming())
        .sync(new SkillSyncHandler<>(SkillFarming.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillFarming.NAME, FARMING);
    Perks.SKILLS_TO_PERKS.put(SkillFarming.NAME, new ArrayList<>());

    FISHING = Skram.ATTACHMENT_TYPES.register(
      SkillFishing.NAME, () -> AttachmentType.serializable(() -> new SkillFishing())
        .sync(new SkillSyncHandler<>(SkillFishing.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillFishing.NAME, FISHING);
    Perks.SKILLS_TO_PERKS.put(SkillFishing.NAME, new ArrayList<>());

    HEALTH = Skram.ATTACHMENT_TYPES.register(
      SkillHealth.NAME, () -> AttachmentType.serializable(() -> new SkillHealth())
        .sync(new SkillSyncHandler<>(SkillHealth.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillHealth.NAME, HEALTH);
    Perks.SKILLS_TO_PERKS.put(SkillHealth.NAME, new ArrayList<>());

    HUSBANDRY = Skram.ATTACHMENT_TYPES.register(
      SkillHusbandry.NAME, () -> AttachmentType.serializable(() -> new SkillHusbandry())
        .sync(new SkillSyncHandler<>(SkillHusbandry.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillHusbandry.NAME, HUSBANDRY);
    Perks.SKILLS_TO_PERKS.put(SkillHusbandry.NAME, new ArrayList<>());

    MAGIC = Skram.ATTACHMENT_TYPES.register(
      SkillMagic.NAME, () -> AttachmentType.serializable(() -> new SkillMagic())
        .sync(new SkillSyncHandler<>(SkillMagic.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillMagic.NAME, MAGIC);
    Perks.SKILLS_TO_PERKS.put(SkillMagic.NAME, new ArrayList<>());

    MELEE = Skram.ATTACHMENT_TYPES.register(
      SkillMelee.NAME, () -> AttachmentType.serializable(() -> new SkillMelee())
        .sync(new SkillSyncHandler<>(SkillMelee.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillMelee.NAME, MELEE);
    Perks.SKILLS_TO_PERKS.put(SkillMelee.NAME, new ArrayList<>());

    MERCANTILE = Skram.ATTACHMENT_TYPES.register(
      SkillMercantile.NAME, () -> AttachmentType.serializable(() -> new SkillMercantile())
        .sync(new SkillSyncHandler<>(SkillMercantile.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillMercantile.NAME, MERCANTILE);
    Perks.SKILLS_TO_PERKS.put(SkillMercantile.NAME, new ArrayList<>());

    MINING = Skram.ATTACHMENT_TYPES.register(
      SkillMining.NAME, () -> AttachmentType.serializable(() -> new SkillMining())
        .sync(new SkillSyncHandler<>(SkillMining.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillMining.NAME, MINING);
    Perks.SKILLS_TO_PERKS.put(SkillMining.NAME, new ArrayList<>());

    RANGED = Skram.ATTACHMENT_TYPES.register(
      SkillRanged.NAME, () -> AttachmentType.serializable(() -> new SkillRanged())
        .sync(new SkillSyncHandler<>(SkillRanged.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillRanged.NAME, RANGED);
    Perks.SKILLS_TO_PERKS.put(SkillRanged.NAME, new ArrayList<>());

    SAILING = Skram.ATTACHMENT_TYPES.register(
      SkillSailing.NAME, () -> AttachmentType.serializable(() -> new SkillSailing())
        .sync(new SkillSyncHandler<>(SkillSailing.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillSailing.NAME, SAILING);
    Perks.SKILLS_TO_PERKS.put(SkillSailing.NAME, new ArrayList<>());

    SMITHING = Skram.ATTACHMENT_TYPES.register(
      SkillSmithing.NAME, () -> AttachmentType.serializable(() -> new SkillSmithing())
        .sync(new SkillSyncHandler<>(SkillSmithing.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillSmithing.NAME, SMITHING);
    Perks.SKILLS_TO_PERKS.put(SkillSmithing.NAME, new ArrayList<>());

    STEALTH = Skram.ATTACHMENT_TYPES.register(
      SkillStealth.NAME, () -> AttachmentType.serializable(() -> new SkillStealth())
        .sync(new SkillSyncHandler<>(SkillStealth.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillStealth.NAME, STEALTH);
    Perks.SKILLS_TO_PERKS.put(SkillStealth.NAME, new ArrayList<>());

    WOODCUTTING = Skram.ATTACHMENT_TYPES.register(
      SkillWoodcutting.NAME, () -> AttachmentType.serializable(() -> new SkillWoodcutting())
        .sync(new SkillSyncHandler<>(SkillWoodcutting.STREAM_CODEC))
        .copyOnDeath()
        .build()
    );
    SKILLS_BY_NAME.put(SkillWoodcutting.NAME, WOODCUTTING);
    Perks.SKILLS_TO_PERKS.put(SkillWoodcutting.NAME, new ArrayList<>());

    // Using this for other scripts.
    Skram.LOGGER.debug("HEY! LISTEN!");
    Skram.LOGGER.debug("Registered skills: {}", SKILLS_BY_NAME.keySet().stream().sorted().toList());
  }

  // This needs to be done in a separate handler to ensure that items have been registered.
  public static void setupSkillIcons() {
    SKILL_ICONS = new HashMap<>();

    SKILL_ICONS.put(SkillAcrobatics.NAME, Identifier.withDefaultNamespace("textures/item/netherite_boots.png"));
    SKILL_ICONS.put(SkillAthletics.NAME, Identifier.withDefaultNamespace("textures/item/rabbit_foot.png"));
    SKILL_ICONS.put(SkillBotany.NAME, Identifier.withDefaultNamespace("textures/item/wildflowers.png"));
    SKILL_ICONS.put(SkillBrewing.NAME, Identifier.withDefaultNamespace("textures/item/brewing_stand.png"));
    SKILL_ICONS.put(SkillCooking.NAME, Identifier.withDefaultNamespace("textures/item/cooked_beef.png"));
    SKILL_ICONS.put(SkillDemolition.NAME, Identifier.withDefaultNamespace("textures/block/tnt_side.png"));
    SKILL_ICONS.put(SkillDigging.NAME, Identifier.withDefaultNamespace("textures/item/stone_shovel.png"));
    SKILL_ICONS.put(SkillFarming.NAME, Identifier.withDefaultNamespace("textures/item/iron_hoe.png"));
    SKILL_ICONS.put(SkillFishing.NAME, Identifier.withDefaultNamespace("textures/item/fishing_rod.png"));
    SKILL_ICONS.put(SkillHealth.NAME, Identifier.withDefaultNamespace("textures/gui/sprites/hud/heart/full.png"));
    SKILL_ICONS.put(SkillHusbandry.NAME, Identifier.withDefaultNamespace("textures/item/cow_spawn_egg.png"));
    SKILL_ICONS.put(SkillMagic.NAME, Identifier.withDefaultNamespace("textures/item/enchanted_book.png"));
    SKILL_ICONS.put(SkillMelee.NAME, Identifier.withDefaultNamespace("textures/item/iron_sword.png"));
    SKILL_ICONS.put(SkillMercantile.NAME, Identifier.withDefaultNamespace("textures/item/emerald.png"));
    SKILL_ICONS.put(SkillMining.NAME, Identifier.withDefaultNamespace("textures/item/stone_pickaxe.png"));
    SKILL_ICONS.put(SkillRanged.NAME, Identifier.withDefaultNamespace("textures/item/bow.png"));
    SKILL_ICONS.put(SkillSmithing.NAME, Identifier.withDefaultNamespace("textures/item/campfire.png"));
    SKILL_ICONS.put(SkillSailing.NAME, Identifier.withDefaultNamespace("textures/item/oak_boat.png"));
    SKILL_ICONS.put(SkillStealth.NAME, Identifier.withDefaultNamespace("textures/environment/celestial/moon/waning_gibbous.png"));
    SKILL_ICONS.put(SkillWoodcutting.NAME, Identifier.withDefaultNamespace("textures/item/stone_axe.png"));
  }

  // Same here, done in a separate handler to ensure that items have been registered.
  public static void setupSkillXPMaps() {
    SkillBrewing.registerXPMap();
    SkillCooking.setupXPMap();
    SkillDigging.setupXPMap();
    SkillFarming.setupXPMap();
    SkillMining.setupXPMap();
    SkillSmithing.setupXPMap();
    SkillWoodcutting.setupXPMap();
  }

  public static Set<String> EXCLUDE_FROM_LEVEL_CHECK = Set.of(
    "horse_armor"
  );

  public static int requiredLevel(ItemStack stack) {
    // This is a pretty unfortunate way of checking, but the materials themselves aren't actually stored on the items
    // in any way, they are simply used to set attribute values on construction.
    // We instead check the names for the appropriate material.
    String itemID = stack.getItem().toString();

    if (EXCLUDE_FROM_LEVEL_CHECK.contains(itemID)) return 1;

    // A funny-ish hack for melee weapons, but this should work fine.
    if (itemID.contains("mace")) return 25;
    if (itemID.contains("trident")) return 20;

    if (itemID.contains("astralite")) return 35;
    if (itemID.contains("netherite")) return 25;
    if (itemID.contains("diamond")) return 20;
    if (itemID.contains("neptunium")) return 20;
    if (itemID.contains("gold")) return 15;
    if (itemID.contains("iron")) return 15;
    if (itemID.contains("chainmail")) return 13;
    if (itemID.contains("copper")) return 10;
    if (itemID.contains("stone")) return 5;

    return 1;
  }

  public static void setupRequiredLevels() {
    REQUIRED_LEVELS_FOR_BLOCK = new HashMap<>();
    REQUIRED_LEVELS_FOR_ITEM = new HashMap<>();

    // Waystones!
    ModBlocks.waystones.values().forEach(block -> {
      REQUIRED_LEVELS_FOR_BLOCK.put(block.asBlock(), Pair.of(SkillMagic.NAME, 30));
    });
    ModBlocks.portstones.values().forEach(block -> {
      REQUIRED_LEVELS_FOR_BLOCK.put(block.asBlock(), Pair.of(SkillMagic.NAME, 30));
    });
    ModBlocks.sharestones.values().forEach(block -> {
      REQUIRED_LEVELS_FOR_BLOCK.put(block.asBlock(), Pair.of(SkillMagic.NAME, 40));
    });
    REQUIRED_LEVELS_FOR_BLOCK.put(ModBlocks.warpPlate.asBlock(), Pair.of(SkillMagic.NAME, 45));

    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.returnScroll.asItem(), Pair.of(SkillMagic.NAME, 15));
    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.twinboundFeather.asItem(), Pair.of(SkillMagic.NAME, 20));
    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.warpScroll.asItem(), Pair.of(SkillMagic.NAME, 30));
    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.portalScroll.asItem(), Pair.of(SkillMagic.NAME, 35));
    ModItems.warpStones.values().forEach(item -> {
      REQUIRED_LEVELS_FOR_ITEM.put(item.asItem(), Pair.of(SkillMagic.NAME, 40));
    });
    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.dormantShard.asItem(), Pair.of(SkillMagic.NAME, 45));
    REQUIRED_LEVELS_FOR_ITEM.put(ModItems.attunedShard.asItem(), Pair.of(SkillMagic.NAME, 45));

    // Aqua rods!
    REQUIRED_LEVELS_FOR_ITEM.put(AquaItems.IRON_FISHING_ROD.get(), Pair.of(SkillFishing.NAME, 15));
    REQUIRED_LEVELS_FOR_ITEM.put(AquaItems.GOLD_FISHING_ROD.get(),  Pair.of(SkillFishing.NAME, 15));
    REQUIRED_LEVELS_FOR_ITEM.put(AquaItems.DIAMOND_FISHING_ROD.get(), Pair.of(SkillFishing.NAME, 20));
    REQUIRED_LEVELS_FOR_ITEM.put(AquaItems.NEPTUNIUM_FISHING_ROD.get(), Pair.of(SkillFishing.NAME, 20));

    // Gun.
    REQUIRED_LEVELS_FOR_ITEM.put(reliquary.init.ModItems.HANDGUN.get(), Pair.of(SkillRanged.NAME, 15));
  }


  public static void handleRequiredLevels(PlayerInteractEvent.RightClickBlock event) {
    Block block = event.getLevel().getBlockState(event.getPos()).getBlock();
    if (!REQUIRED_LEVELS_FOR_BLOCK.containsKey(block)) return;

    Pair<String, Integer> skillReq = REQUIRED_LEVELS_FOR_BLOCK.get(block);
    Skill skill = (Skill) event.getEntity().getData(SKILLS_BY_NAME.get(skillReq.getFirst()));
    if (skill.level >= skillReq.getSecond()) return;

    // You shall not pass!
    event.setCanceled(true);
    if (!event.getLevel().isClientSide()) return;

    SkramClientSkillHooks.showRequiredLevelToast(skill, "Using a " + block.getName().getString() + " requires a " + skill.name + " level of " + skillReq.getSecond() + ".");
  }

  public static void handleRequiredLevels(PlayerInteractEvent.RightClickItem event) {
    Item item = event.getItemStack().getItem();
    if (!REQUIRED_LEVELS_FOR_ITEM.containsKey(item)) return;

    Pair<String, Integer> skillReq = REQUIRED_LEVELS_FOR_ITEM.get(item);
    Skill skill = (Skill) event.getEntity().getData(SKILLS_BY_NAME.get(skillReq.getFirst()));
    if (skill.level >= skillReq.getSecond()) return;

    // You shall not pass!
    event.setCanceled(true);
    if (!event.getLevel().isClientSide()) return;

    SkramClientSkillHooks.showRequiredLevelToast(skill, "Using a " + item.getName(event.getItemStack()) + " requires a " + skill.name + " level of " + skillReq.getSecond() + ".");
  }

  public static String getRandomSkill() {
    return Skills.SKILLS_BY_NAME.keySet().stream().skip(ThreadLocalRandom.current().nextInt(Skills.SKILLS_BY_NAME.size())).findFirst().get();
  }

}
