package com.avi.skram.datagen;

import com.avi.skram.Skram;
import com.avi.skram.blocks.SkramBlockTagsProvider;
import com.avi.skram.item.SkramItemTagsProvider;
import com.mojang.serialization.MapCodec;
import fr.samlegamer.potionring.PotionRing;
import fr.samlegamer.potionring.PotionRingNeoForge;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.function.Supplier;

@EventBusSubscriber(modid = Skram.MODID)
public class SkramDataGen {

  public static final Supplier<MapCodec<SpellScrollLootModifier>> MODIFIER =
    Skram.GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("random_spell_scroll", () -> SpellScrollLootModifier.CODEC);

  public static final Supplier<MapCodec<AddItemLootModifier>> ADD_ITEM_MODIFIER =
    Skram.GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("add_item_modifier", () -> AddItemLootModifier.CODEC);

  public static final Supplier<MapCodec<RandomRecordLootModifier>> RANDOM_RECORD_MODIFIER =
    Skram.GLOBAL_LOOT_MODIFIER_SERIALIZERS.register("random_random_record", () -> RandomRecordLootModifier.CODEC);

  public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
    .add(Registries.FEATURE, SkramFeatures::bootstrap)
    .add(Registries.PLACED_FEATURE, SkramPlacedFeatures::bootstrap)
    .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, SkramBiomeModifiers::bootstrap);

  @SubscribeEvent
  public static void gatherData(GatherDataEvent.Client event) {
    event.createProvider(SkramGlobalLootModifierProvider::new);
    event.addProvider(new SkramBlockTagsProvider(
      event.getGenerator().getPackOutput(),
      event.getWorldLookupProvider(),
      Skram.MODID
    ));
    event.addProvider(new SkramItemTagsProvider(
      event.getGenerator().getPackOutput(),
      event.getWorldLookupProvider()
    ));
    event.addProvider(DatapackBuiltinEntriesProvider.forWorldLayer(
      event.getGenerator().getPackOutput(),
      "skram_add_registries",
      event.getWorldLookupProvider(),
      BUILDER,
      Set.of(Skram.MODID)
    ));
  }

  @SubscribeEvent
  public static void gatherRegistryData(GatherDataRegistryEntriesEvent event) {
    event.gatherFor(Skram.MODID).lootTable(new LootTableProvider.SubProviderEntry(SkramEntityLootProvider::new, LootContextParamSets.ENTITY));
    event.gatherFor(Skram.MODID).lootTable(new LootTableProvider.SubProviderEntry(SkramBlockLoot::new, LootContextParamSets.BLOCK));
    event.gatherFor(Skram.MODID).recipe(SkramRecipeProvider::new);
    event.gatherFor(PotionRing.MODID).recipe(PotionRingRecipeOverrides::new);
  }

}
