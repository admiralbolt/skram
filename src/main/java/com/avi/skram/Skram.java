package com.avi.skram;

import com.avi.skram.advancements.ArbitraryStringTrigger;
import com.avi.skram.advancements.BreakBlockTrigger;
import com.avi.skram.advancements.ItemSmeltedTrigger;
import com.avi.skram.attachments.MiscAttachments;
import com.avi.skram.audio.SkramSounds;
import com.avi.skram.blocks.BlockData;
import com.avi.skram.blocks.SkramBlocks;
import com.avi.skram.effect.SkramEffects;
import com.avi.skram.entity.SkramEntities;
import com.avi.skram.inventory.SkramMenus;
import com.avi.skram.item.SkillNameDataComponent;
import com.avi.skram.item.SkramItems;
import com.avi.skram.item.SpellNameDataComponent;
import com.avi.skram.magic.SkramMagic;
import com.avi.skram.magic.spells.Spells;
import com.avi.skram.perks.Perks;
import com.avi.skram.skills.Skills;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.advancements.triggers.CriterionTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

import java.util.function.Supplier;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Skram.MODID)
public class Skram {
  // Define mod id in a common place for everything to reference
  public static final String MODID = "skram";
  // Directly reference a slf4j logger
  public static final Logger LOGGER = LogUtils.getLogger();
  // Create a Deferred Register to hold Blocks which will all be registered under the "skram" namespace
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
  // Create a Deferred Register to hold Items which will all be registered under the "skram" namespace
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
  // Create a Deferred Register    to hold CreativeModeTabs which will all be registered under the "skram" namespace
  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
  public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MODID);
  public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MODID);
  public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, MODID);
  public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, MODID);
  public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(BuiltInRegistries.POTION, MODID);
  public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);
  public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLOBAL_LOOT_MODIFIER_SERIALIZERS =
    DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Skram.MODID);

  public static final DeferredRegister<LootTable> LOOT_TABLES = DeferredRegister.create(Registries.LOOT_TABLE, MODID);

  public static Supplier<CreativeModeTab> SKRAM_TAB;

  public static final DeferredRegister<CriterionTrigger<?>> TRIGGER_TYPES =
    DeferredRegister.create(Registries.TRIGGER_TYPE, Skram.MODID);

  public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Skram.MODID);

  public static final Supplier<BreakBlockTrigger> BREAK_BLOCK_TRIGGER =
    TRIGGER_TYPES.register("break_block", BreakBlockTrigger::new);
  public static final Supplier<ItemSmeltedTrigger> ITEM_SMELTED_TRIGGER =
    TRIGGER_TYPES.register("item_smelted", ItemSmeltedTrigger::new);
  public static final Supplier<ArbitraryStringTrigger> ARBITRARY_STRING_TRIGGER =
    TRIGGER_TYPES.register("arbitrary_string_trigger", ArbitraryStringTrigger::new);


  // The constructor for the mod class is the first code that is run when your mod is loaded.
  // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
  public Skram(IEventBus modEventBus, ModContainer modContainer) {
    // Register the commonSetup method for modloading
    modEventBus.addListener(this::commonSetup);

    SkramEntities.register();
    ENTITY_TYPES.register(modEventBus);

    SkramBlocks.registerBlocks();
    BLOCKS.register(modEventBus);
    SkramMenus.register(modEventBus);
    SkramItems.register();
    ITEMS.register(modEventBus);
    SkramBlocks.registerBlockEntities();
    BLOCK_ENTITY_TYPES.register(modEventBus);

    LOOT_TABLES.register(modEventBus);
    DATA_COMPONENTS.register(modEventBus);

    SKRAM_TAB = Skram.CREATIVE_MODE_TABS.register("skram", () -> CreativeModeTab.builder()
      .title(Component.literal("Skram!"))
      .icon(() -> new ItemStack(SkramItems.AWESOME_SNAKE.get()))
      .displayItems((params, output) -> {
        output.accept(SkramItems.AWESOME_SNAKE.get());
        for (String spellName : Spells.ALL_SPELLS) {
          ItemStack stack = new ItemStack(SkramItems.SPELL_SCROLL.get());
          stack.set(SkramItems.SPELL_NAME_DATA_COMPONENT.get(), new SpellNameDataComponent(spellName));
          output.accept(stack);
        }
        output.accept(SkramBlocks.MEGA_CHEST_ITEM.get());
        output.accept(SkramBlocks.GIGA_CHEST_ITEM.get());
        for (String skillName : Skills.SKILLS_BY_NAME.keySet().stream().sorted().toList()) {
          ItemStack stack = new ItemStack(SkramItems.ANCIENT_LAMP.get());
          stack.set(SkramItems.SKILL_NAME_DATA_COMPONENT.get(), new SkillNameDataComponent(skillName));
          output.accept(stack);
        }

        output.accept(SkramItems.MEGA_BUNDLE.get());
        output.accept(SkramItems.GIGA_BUNDLE.get());
        output.accept(SkramItems.LOOTING_BAG.get());
        output.accept(SkramBlocks.RAW_SILVER_BLOCK.get());
        SkramItems.COLORED_BUNDLES.values().forEach(output::accept);

        SkramItems.ADD_TO_CREATIVE_TAB.forEach(output::accept);

        SkramItems.musicDiscs().forEach(output::accept);
      })
      .build()
    );
    CREATIVE_MODE_TABS.register(modEventBus);

    BlockData.register();
    Skills.register();
    Perks.register();
    MiscAttachments.register();
    SkramMagic.register();
    ATTACHMENT_TYPES.register(modEventBus);
    ATTRIBUTES.register(modEventBus);
    TRIGGER_TYPES.register(modEventBus);

    SkramEffects.register();
    EFFECTS.register(modEventBus);
    POTIONS.register(modEventBus);

    SkramSounds.SOUND_EVENTS.register(modEventBus);
    GLOBAL_LOOT_MODIFIER_SERIALIZERS.register(modEventBus);

    // Register the item to a creative tab
    modEventBus.addListener(this::addCreative);

    // Register our mod's ModConfigSpec so that FML can create and load the config file for us
    modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);
  }

  private void commonSetup(FMLCommonSetupEvent event) {
    event.enqueueWork(Skills::setupSkillIcons);
    event.enqueueWork(Skills::setupSkillXPMaps);
    event.enqueueWork(Skills::setupRequiredLevels);
    event.enqueueWork(EventHandler::overwriteVanilla);
  }

  private void addCreative(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
      for (DeferredItem<Item> itemHolder : SkramItems.ALL_SPAWN_EGGS) {
        event.accept(itemHolder.get());
      }
    }
  }
}
