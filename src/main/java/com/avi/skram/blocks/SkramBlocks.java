package com.avi.skram.blocks;

import com.avi.skram.Skram;
import com.avi.skram.blocks.entity.AncientLampFabricatorBlockEntity;
import com.avi.skram.blocks.entity.GigaChestBlockEntity;
import com.avi.skram.blocks.entity.MegaChestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class SkramBlocks {

  public static List<DeferredBlock<? extends Block>> ADD_TO_CREATIVE_TAB = new ArrayList<>();

  public static DeferredBlock<GigaChestBlock> GIGA_CHEST;
  public static DeferredBlock<MegaChestBlock> MEGA_CHEST;
  public static DeferredBlock<SlotMachineBlock> SLOT_MACHINE;
  public static DeferredBlock<AncientLampFabricatorBlock> ANCIENT_LAMP_FABRICATOR;
  public static DeferredBlock<DropExperienceBlock> RAW_SILVER_BLOCK;
  public static DeferredBlock<DropExperienceBlock> SILVER_ORE;
  public static DeferredBlock<DropExperienceBlock> DEEPSLATE_SILVER_ORE;
  public static DeferredBlock<Block> SILVER_BLOCK;
  public static DeferredBlock<DropExperienceBlock> RAW_CORRUNDUM_BLOCK;
  public static DeferredBlock<DropExperienceBlock> CORRUNDUM_ORE;
  public static DeferredBlock<Block> CORRUNDUM_BLOCK;
  public static DeferredBlock<DropExperienceBlock> RAW_ASTRALITE_BLOCK;
  public static DeferredBlock<DropExperienceBlock> ASTRALITE_ORE;
  public static DeferredBlock<Block> ASTRALITE_BLOCK;

  public static Supplier<BlockEntityType<GigaChestBlockEntity>> GIGA_CHEST_BLOCK_ENTITY;
  public static Supplier<BlockEntityType<MegaChestBlockEntity>> MEGA_CHEST_BLOCK_ENTITY;
  public static Supplier<BlockEntityType<AncientLampFabricatorBlockEntity>> ANCIENT_LAMP_FABRICATOR_BLOCK_ENTITY;

  public static void registerBlocks() {
    ANCIENT_LAMP_FABRICATOR = Skram.BLOCKS.register(
      AncientLampFabricatorBlock.NAME,
      registryName -> new AncientLampFabricatorBlock(
        BlockBehaviour.Properties.of()
          .mapColor(MapColor.METAL)
          .requiresCorrectToolForDrops()
          .strength(4.0F, 6.0F)
          .sound(SoundType.METAL)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(ANCIENT_LAMP_FABRICATOR);

    SLOT_MACHINE = Skram.BLOCKS.register(
      SlotMachineBlock.NAME,
      registryName -> new SlotMachineBlock(SlotMachineBlock.properties(ResourceKey.create(Registries.BLOCK, registryName)))
    );
    registerItemAndCreative(SLOT_MACHINE);

    GIGA_CHEST = Skram.BLOCKS.register(
      GigaChestBlock.NAME, (registryName) -> new GigaChestBlock(
        BlockBehaviour.Properties.of()
          .destroyTime(18.0f)
          .explosionResistance(1200.0f)
          .noOcclusion()
          .sound(SoundType.WOOD)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(GIGA_CHEST);

    MEGA_CHEST = Skram.BLOCKS.register(
      MegaChestBlock.NAME, (registryName) -> new MegaChestBlock(
        BlockBehaviour.Properties.of()
          .destroyTime(6.0f)
          .explosionResistance(50.0f)
          .noOcclusion()
          .sound(SoundType.WOOD)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(MEGA_CHEST);

    RAW_SILVER_BLOCK = Skram.BLOCKS.register(
      "raw_silver_block", registryName -> new DropExperienceBlock(
        ConstantInt.of(0),
        BlockBehaviour.Properties.of()
          .mapColor(MapColor.STONE)
          .requiresCorrectToolForDrops()
          .strength(6.5f, 4.5f)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(RAW_SILVER_BLOCK);

    SILVER_ORE = Skram.BLOCKS.register(
      "silver_ore", registryName -> new DropExperienceBlock(
        UniformInt.of(1, 2),
        BlockBehaviour.Properties.of()
          .mapColor(MapColor.STONE)
          .requiresCorrectToolForDrops()
          .strength(3.0f, 3.5f)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(SILVER_ORE);

    DEEPSLATE_SILVER_ORE = Skram.BLOCKS.register(
      "deepslate_silver_ore", registryName -> new DropExperienceBlock(
        UniformInt.of(1, 2),
        BlockBehaviour.Properties.of()
          .mapColor(MapColor.DEEPSLATE)
          .requiresCorrectToolForDrops()
          .strength(4.5f, 3.0f)
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
      )
    );
    registerItemAndCreative(DEEPSLATE_SILVER_ORE);

    SILVER_BLOCK = Skram.BLOCKS.register(
      "silver_block", registryName -> new DropExperienceBlock(
        ConstantInt.of(0),
        BlockBehaviour.Properties.of()
          .mapColor(MapColor.METAL)
          .instrument(NoteBlockInstrument.CHIME)
          .requiresCorrectToolForDrops()
          .setId(ResourceKey.create(Registries.BLOCK, registryName))
          .strength(3.0F, 6.0F)
          .sound(SoundType.METAL)
      ));
    registerItemAndCreative(SILVER_BLOCK);

      RAW_CORRUNDUM_BLOCK = Skram.BLOCKS.register(
        "raw_corrundum_block", registryName -> new DropExperienceBlock(
          ConstantInt.of(0),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .requiresCorrectToolForDrops()
            .strength(6.5f, 4.5f)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
        )
      );
      registerItemAndCreative(RAW_CORRUNDUM_BLOCK);

      CORRUNDUM_ORE = Skram.BLOCKS.register(
        "corrundum_ore", registryName -> new DropExperienceBlock(
          UniformInt.of(1, 2),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .requiresCorrectToolForDrops()
            .strength(3.0f, 3.5f)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
        )
      );
      registerItemAndCreative(CORRUNDUM_ORE);

      CORRUNDUM_BLOCK = Skram.BLOCKS.register(
        "corrundum_block", registryName -> new DropExperienceBlock(
          ConstantInt.of(0),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .instrument(NoteBlockInstrument.CHIME)
            .requiresCorrectToolForDrops()
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
            .strength(3.0F, 6.0F)
            .sound(SoundType.METAL)
        )
      );
      registerItemAndCreative(CORRUNDUM_BLOCK);

      RAW_ASTRALITE_BLOCK = Skram.BLOCKS.register(
        "raw_astralite_block", registryName -> new DropExperienceBlock(
          ConstantInt.of(0),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .requiresCorrectToolForDrops()
            .strength(6.5f, 4.5f)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
        )
      );
      registerItemAndCreative(RAW_ASTRALITE_BLOCK);

      ASTRALITE_ORE = Skram.BLOCKS.register(
        "astralite_ore", registryName -> new DropExperienceBlock(
          UniformInt.of(1, 2),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .requiresCorrectToolForDrops()
            .strength(3.0f, 3.5f)
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
        )
      );
      registerItemAndCreative(ASTRALITE_ORE);

      ASTRALITE_BLOCK = Skram.BLOCKS.register(
        "astralite_block", registryName -> new DropExperienceBlock(
          ConstantInt.of(0),
          BlockBehaviour.Properties.of()
            .mapColor(MapColor.METAL)
            .instrument(NoteBlockInstrument.CHIME)
            .requiresCorrectToolForDrops()
            .setId(ResourceKey.create(Registries.BLOCK, registryName))
            .strength(3.0F, 6.0F)
            .sound(SoundType.METAL)
        )
      );
      registerItemAndCreative(ASTRALITE_BLOCK);
  }

  public static void registerItemAndCreative(DeferredBlock<? extends Block> holder) {
    Skram.ITEMS.registerSimpleBlockItem(holder);
    ADD_TO_CREATIVE_TAB.add(holder);
  }

  public static void registerBlockEntities() {
    GIGA_CHEST_BLOCK_ENTITY = Skram.BLOCK_ENTITY_TYPES.register(
      GigaChestBlockEntity.NAME, () -> new BlockEntityType<>(
        GigaChestBlockEntity::new,
        false,
        GIGA_CHEST.get()
      )
    );

    MEGA_CHEST_BLOCK_ENTITY = Skram.BLOCK_ENTITY_TYPES.register(
      MegaChestBlockEntity.NAME, () -> new BlockEntityType<>(
        MegaChestBlockEntity::new,
        false,
        MEGA_CHEST.get()
      )
    );

    ANCIENT_LAMP_FABRICATOR_BLOCK_ENTITY = Skram.BLOCK_ENTITY_TYPES.register(
      AncientLampFabricatorBlockEntity.NAME, () -> new BlockEntityType<>(
        AncientLampFabricatorBlockEntity::new,
        false,
        ANCIENT_LAMP_FABRICATOR.get()
      )
    );
  }


}
