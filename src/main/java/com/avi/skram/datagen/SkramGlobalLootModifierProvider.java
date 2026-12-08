package com.avi.skram.datagen;

import com.avi.skram.Skram;
import com.avi.skram.item.SkramItems;
import com.google.common.collect.ImmutableMap;
import fuzs.mutantmonsters.common.init.ModEntityTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.petemc.mutantszombies.entity.ModEntities;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class SkramGlobalLootModifierProvider extends GlobalLootModifierProvider {

  public SkramGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
    super(output, registries, Skram.MODID);
  }

  public static Map<String, Float> spellScrollChances = ImmutableMap.<String, Float>builder()
    .put("entities/guardian", 0.03f)
    .put("entities/elder_guardian", 0.1f)
    .put("entities/witch", 0.11f)
    .put("entities/evoker", 0.6f)
    .put("entities/illusioner", 0.8f)
    .put("chests/abandoned_camp_common_chest", 0.11f)
    .put("chests/abandoned_camp_secret_chest", 0.14f)
    .put("chests/abandoned_mineshaft", 0.11f)
    .put("chests/ancient_city", 0.16f)
    .put("chests/bastion_treasure", 0.11f)
    .put("chests/buried_treasure", 0.18f)
    .put("chests/desert_pyramid", 0.14f)
    .put("chests/end_city_treasure", 0.19f)
    .put("chests/igloo_chest", 0.09f)
    .put("chests/jungle_temple", 0.17f)
    .put("chests/nether_bridge", 0.07f)
    .put("chests/pillager_outpost", 0.19f)
    .put("chests/ruined_portal", 0.14f)
    .put("chests/shipwreck_treasure", 0.13f)
    .put("chests/simple_dungeon", 0.1f)
    .put("chests/stronghold_corridor", 0.06f)
    .put("chests/stronghold_crossing", 0.06f)
    .put("chests/stronghold_library", 0.39f)
    .put("chests/trial_chambers/reward", 0.33f)
    .put("chests/trial_chambers/reward_rare", 0.56f)
    .put("chests/trial_chambers/reward_unique", 0.85f)
    .put("chests/village/village_cartographer", 0.31f)
    .put("chests/woodland_mansion", 0.41f)
    .build();

  public static List<String> allChests = List.of(
    "chests/abandoned_camp_common_chest",
    "chests/abandoned_camp_secret_chest",
    "chests/abandoned_mineshaft",
    "chests/ancient_city",
    "chests/bastion_treasure",
    "chests/buried_treasure",
    "chests/desert_pyramid",
    "chests/end_city_treasure",
    "chests/igloo_chest",
    "chests/jungle_temple",
    "chests/nether_bridge",
    "chests/pillager_outpost",
    "chests/ruined_portal",
    "chests/shipwreck_treasure",
    "chests/simple_dungeon",
    "chests/stronghold_corridor",
    "chests/stronghold_crossing",
    "chests/stronghold_library",
    "chests/trial_chambers/reward",
    "chests/trial_chambers/reward_rare",
    "chests/trial_chambers/reward_unique",
    "chests/village/village_cartographer",
    "chests/woodland_mansion"
  );

  @Override
  protected void start() {
    for (Map.Entry<String, Float> entry : spellScrollChances.entrySet()) {
      this.add("add_spell_scroll_to_" + entry.getKey().replace("/", "_"), new SpellScrollLootModifier(
        Optional.of(Holder.direct(
          AllOfCondition.allOf(
            HolderSet.direct(
              Holder.direct(new LootTableIdCondition.Builder(Identifier.withDefaultNamespace(entry.getKey())).build()),
              Holder.direct(
                LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
                  this.registries.lookupOrThrow(Registries.ENCHANTMENT), entry.getValue(), entry.getValue() / 10
                ).build()
              )
            )
          )
        )),
        IGlobalLootModifier.DEFAULT_PRIORITY
      ));
    }

    // Records!!!!
    for (String table : allChests) {
      this.add("add_random_record_to_" + table.replace("/", "_"), new RandomRecordLootModifier(
        Optional.of(Holder.direct(
          AllOfCondition.allOf(
            HolderSet.direct(
              Holder.direct(new LootTableIdCondition.Builder(Identifier.withDefaultNamespace(table)).build()),
              Holder.direct(LootItemRandomChanceCondition.randomChance(0.11f).build())
            )
          )
        )),
        IGlobalLootModifier.DEFAULT_PRIORITY
      ));
    }

    // The Batman.
    this.add("add_spawn_egg_to_bat", new AddItemLootModifier(
      Optional.of(Holder.direct(
        AllOfCondition.allOf(
          HolderSet.direct(
            Holder.direct(new LootTableIdCondition.Builder(Identifier.withDefaultNamespace("entities/bat")).build()),
            Holder.direct(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
              this.registries.lookupOrThrow(Registries.ENCHANTMENT), 0.2f, 0.05f
            ).build()
          ))
        )
      )), IGlobalLootModifier.DEFAULT_PRIORITY, Items.BAT_SPAWN_EGG
    ));

    // Mutant Essence.
    List<EntityType<?>> mutantTypes = List.of(
      ModEntityTypes.MUTANT_CREEPER_ENTITY_TYPE.value(),
      ModEntityTypes.MUTANT_ENDERMAN_ENTITY_TYPE.value(),
      ModEntityTypes.MUTANT_SKELETON_ENTITY_TYPE.value(),
      ModEntityTypes.MUTANT_ZOMBIE_ENTITY_TYPE.value(),
      ModEntityTypes.SPIDER_PIG_ENTITY_TYPE.value(),
      ModEntityTypes.MUTANT_SNOW_GOLEM_ENTITY_TYPE.value()
    );
    for (EntityType<?> mutant : mutantTypes) {
      this.add("add_mutant_essence_to_mutant", new AddItemLootModifier(
        Optional.of(Holder.direct(
          AllOfCondition.allOf(
            HolderSet.direct(
              Holder.direct(new LootTableIdCondition.Builder(BuiltInRegistries.ENTITY_TYPE.getKey(mutant)).build()),
              Holder.direct(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
                  this.registries.lookupOrThrow(Registries.ENCHANTMENT), 0.2f, 0.05f
                ).build()
              ))
          )
        )), IGlobalLootModifier.DEFAULT_PRIORITY, SkramItems.MUTANT_ESSENCE.get()
      ));
    }

    // Bezoar.
    this.add("add_bezoar_to_cave_spider", new AddItemLootModifier(
      Optional.of(Holder.direct(
        AllOfCondition.allOf(
          HolderSet.direct(
            Holder.direct(new LootTableIdCondition.Builder(Identifier.withDefaultNamespace("entities/cave_spider")).build()),
            Holder.direct(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
                this.registries.lookupOrThrow(Registries.ENCHANTMENT), 0.06f, 0.01f
              ).build()
            ))
        )
      )), IGlobalLootModifier.DEFAULT_PRIORITY, SkramItems.MUTANT_ESSENCE.get()
    ));

    this.add("add_bezoar_to_spitter", new AddItemLootModifier(
      Optional.of(Holder.direct(
        AllOfCondition.allOf(
          HolderSet.direct(
            Holder.direct(new LootTableIdCondition.Builder(BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.SPITTER.get())).build()),
            Holder.direct(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(
                this.registries.lookupOrThrow(Registries.ENCHANTMENT), 0.2f, 0.03f
              ).build()
            ))
        )
      )), IGlobalLootModifier.DEFAULT_PRIORITY, SkramItems.MUTANT_ESSENCE.get()
    ));
  }


}
