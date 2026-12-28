package appeng.core.definitions.occult;

import appeng.items.occult.AscensionSealItem;
import appeng.block.occult.ConclavePillarBlock;
import appeng.block.occult.ConclaveThroneBlock;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.block.occult.EtherealCableBlock;
import appeng.blockentity.occult.EtherealCableBlockEntity;
import appeng.block.occult.LampWardenBlock;
import appeng.blockentity.occult.LampWardenBlockEntity;
import appeng.block.occult.RitualChamberBlock;
import appeng.blockentity.occult.RitualChamberBlockEntity;
import appeng.block.occult.RitualTerminalBlock;
import appeng.blockentity.occult.RitualTerminalBlockEntity;
import appeng.block.occult.SoulDistillerBlock;
import appeng.blockentity.occult.SoulDistillerBlockEntity;
import appeng.block.occult.SoulEmitterBlock;
import appeng.blockentity.occult.SoulEmitterBlockEntity;
import appeng.block.occult.SoulReliquaryBlock;
import appeng.blockentity.occult.SoulReliquaryBlockEntity;
import appeng.block.occult.SpiritCrystallizerBlock;
import appeng.blockentity.occult.SpiritCrystallizerBlockEntity;
import appeng.block.occult.SpiritFurnaceBlock;
import appeng.blockentity.occult.SpiritFurnaceBlockEntity;
import appeng.block.occult.SpiritGeodeBlock;
import appeng.block.occult.SpiritMachineBlock;
import appeng.items.occult.SpiritMachineItem;
import appeng.block.occult.SpiritMillBlock;
import appeng.blockentity.occult.SpiritMillBlockEntity;
import appeng.block.occult.SpiritTraderBlock;
import appeng.blockentity.occult.SpiritTraderBlockEntity;
import appeng.block.occult.SummonAnchorBlock;
import appeng.block.occult.SummonerBlock;
import appeng.blockentity.occult.SummonerBlockEntity;
import appeng.items.occult.ReliquaryCardItem;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.helpers.occult.ChamberTier;
import appeng.helpers.occult.Demon;
import appeng.items.occult.SigilItem;
import appeng.api.integrations.occultism.infusion.InfusionRitual;
import appeng.api.integrations.occultism.infusion.RitualInfusion;
import appeng.menu.occult.ConclaveMenu;
import appeng.menu.occult.MachineStatusMenu;
import appeng.menu.occult.RitualChamberMenu;
import appeng.menu.occult.RitualTerminalMenu;
import appeng.menu.occult.SoulReliquaryMenu;
import appeng.menu.occult.SpiritMachineMenu;
import appeng.menu.occult.SummonerMenu;
import appeng.items.occult.SoulCellItem;
import appeng.items.occult.SoulDesignatorItem;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.klikli_dev.occultism.common.item.tool.ChalkItem;
import com.klikli_dev.occultism.common.ritual.RitualFactory;
import com.klikli_dev.occultism.registry.OccultismRituals;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.CreativeModeTab.Output;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityType.Builder;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredRegister.Blocks;
import net.neoforged.neoforge.registries.DeferredRegister.Items;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public final class ModRegistry {
   private static final Blocks BLOCKS = DeferredRegister.createBlocks("ae2");
   private static final Items ITEMS = DeferredRegister.createItems("ae2");
   private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "ae2");
   private static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, "ae2");
   private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, "ae2");
   private static final DeferredRegister<MapCodec<? extends ICondition>> CONDITIONS = DeferredRegister.create(Keys.CONDITION_CODECS, "ae2");
   public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<FeatureEnabledCondition>> FEATURE_ENABLED = CONDITIONS.register(
      "feature_enabled", () -> FeatureEnabledCondition.CODEC
   );
   public static final Map<ChamberTier, DeferredBlock<RitualChamberBlock>> RITUAL_CHAMBERS;
   public static final Map<ChamberTier, DeferredItem<BlockItem>> RITUAL_CHAMBER_ITEMS;
   public static final DeferredBlock<SoulReliquaryBlock> SOUL_RELIQUARY;
   public static final DeferredItem<BlockItem> SOUL_RELIQUARY_ITEM;
   public static final DeferredBlock<SummonerBlock> SUMMONER;
   public static final DeferredItem<BlockItem> SUMMONER_ITEM;
   public static final DeferredBlock<SoulDistillerBlock> SOUL_DISTILLER;
   public static final DeferredItem<BlockItem> SOUL_DISTILLER_ITEM;
   public static final DeferredBlock<SpiritMillBlock> SPIRIT_MILL;
   public static final DeferredItem<BlockItem> SPIRIT_MILL_ITEM;
   public static final DeferredBlock<SpiritFurnaceBlock> SPIRIT_FURNACE;
   public static final DeferredItem<BlockItem> SPIRIT_FURNACE_ITEM;
   public static final DeferredBlock<SpiritCrystallizerBlock> SPIRIT_CRYSTALLIZER;
   public static final DeferredItem<BlockItem> SPIRIT_CRYSTALLIZER_ITEM;
   public static final DeferredBlock<SpiritTraderBlock> SPIRIT_TRADER;
   public static final DeferredItem<BlockItem> SPIRIT_TRADER_ITEM;
   public static final DeferredBlock<RitualTerminalBlock> RITUAL_TERMINAL;
   public static final DeferredItem<BlockItem> RITUAL_TERMINAL_ITEM;
   public static final DeferredBlock<SummonAnchorBlock> SUMMON_ANCHOR;
   public static final DeferredItem<BlockItem> SUMMON_ANCHOR_ITEM;
   public static final DeferredItem<SoulDesignatorItem> SOUL_DESIGNATOR;
   public static final DeferredBlock<LampWardenBlock> LAMP_WARDEN;
   public static final DeferredItem<BlockItem> LAMP_WARDEN_ITEM;
   public static final DeferredBlock<SoulEmitterBlock> SOUL_EMITTER;
   public static final DeferredItem<BlockItem> SOUL_EMITTER_ITEM;
   public static final Map<Integer, DeferredItem<SoulCellItem>> SOUL_CELLS;
   public static final DeferredItem<ThaumaturgicCardItem> CELERITY_CARD;
   public static final DeferredItem<ThaumaturgicCardItem> EPIPHANY_CARD;
   public static final DeferredItem<ReliquaryCardItem> RANGE_CARD;
   public static final DeferredItem<ReliquaryCardItem> AMPLIFIER_CARD;
   public static final DeferredItem<Item> SPIRIT_QUARTZ;
   public static final DeferredBlock<SpiritGeodeBlock> SPIRIT_GEODE;
   public static final DeferredItem<BlockItem> SPIRIT_GEODE_ITEM;
   public static final DeferredBlock<AmethystClusterBlock> SPIRIT_QUARTZ_CLUSTER;
   public static final DeferredBlock<AmethystClusterBlock> LARGE_SPIRIT_QUARTZ_BUD;
   public static final DeferredBlock<AmethystClusterBlock> MEDIUM_SPIRIT_QUARTZ_BUD;
   public static final DeferredBlock<AmethystClusterBlock> SMALL_SPIRIT_QUARTZ_BUD;
   public static final DeferredItem<BlockItem> SPIRIT_QUARTZ_CLUSTER_ITEM;
   public static final DeferredItem<BlockItem> LARGE_SPIRIT_QUARTZ_BUD_ITEM;
   public static final DeferredItem<BlockItem> MEDIUM_SPIRIT_QUARTZ_BUD_ITEM;
   public static final DeferredItem<BlockItem> SMALL_SPIRIT_QUARTZ_BUD_ITEM;
   public static final int ANIMA_CHALK_COLOR = -13121840;
   public static final DeferredBlock<ChalkGlyphBlock> CHALK_GLYPH_ANIMA;
   public static final DeferredItem<ChalkItem> ANIMA_CHALK;
   public static final DeferredItem<Item> ANIMA_CHALK_IMPURE;
   public static final DeferredItem<Item> ANIMA_ALLOY_INGOT;
   public static final DeferredItem<Item> ANIMA_PRESS;
   public static final DeferredItem<Item> PRINTED_ANIMA_CIRCUIT;
   public static final DeferredItem<Item> ANIMA_PROCESSOR;
   public static final DeferredItem<Item> IESNIUM_ALLOY_INGOT;
   public static final Map<ChamberTier, DeferredItem<AscensionSealItem>> ASCENSION_SEALS;
   public static final DeferredBlock<Block> CONCLAVE_STONE;
   public static final DeferredItem<BlockItem> CONCLAVE_STONE_ITEM;
   public static final DeferredBlock<ConclavePillarBlock> CONCLAVE_PILLAR;
   public static final DeferredItem<BlockItem> CONCLAVE_PILLAR_ITEM;
   public static final DeferredBlock<ConclaveThroneBlock> CONCLAVE_THRONE;
   public static final DeferredItem<BlockItem> CONCLAVE_THRONE_ITEM;
   public static final Map<Demon, DeferredItem<SigilItem>> SIGILS;
   public static final DeferredItem<Item> RITUAL_PATTERN;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RitualChamberBlockEntity>> RITUAL_CHAMBER_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SoulReliquaryBlockEntity>> SOUL_RELIQUARY_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SoulDistillerBlockEntity>> SOUL_DISTILLER_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpiritFurnaceBlockEntity>> SPIRIT_FURNACE_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpiritCrystallizerBlockEntity>> SPIRIT_CRYSTALLIZER_BE;
   public static final DeferredBlock<EtherealCableBlock> ETHEREAL_CABLE;
   public static final DeferredItem<BlockItem> ETHEREAL_CABLE_ITEM;
   public static final DeferredBlock<EtherealCableBlock> ETHEREAL_CABLE_DENSE;
   public static final DeferredItem<BlockItem> ETHEREAL_CABLE_DENSE_ITEM;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<EtherealCableBlockEntity>> ETHEREAL_CABLE_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpiritTraderBlockEntity>> SPIRIT_TRADER_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SpiritMillBlockEntity>> SPIRIT_MILL_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SummonerBlockEntity>> SUMMONER_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LampWardenBlockEntity>> LAMP_WARDEN_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SoulEmitterBlockEntity>> SOUL_EMITTER_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ConclaveThroneBlockEntity>> CONCLAVE_THRONE_BE;
   public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<RitualTerminalBlockEntity>> RITUAL_TERMINAL_BE;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<Map<ResourceLocation, Integer>>> CHAMBER_MATERIALS;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> REPAIR_TARGET;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<CompoundTag>> REPAIR_RESULT;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<CompoundTag>> EXPORTED_SETTINGS;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<CompoundTag>> SUMMON_REQUEST;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> PAIMON_RECIPE;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<Integer>> CHAIN_PATH;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<CapturedSpirit>> CAPTURED_SPIRIT;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<UUID>> BUNE_VAULT;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<RitualInfusion>> RITUAL_INFUSION;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<GlobalPos>> INFUSION_LINK;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<Long>> INFUSION_READY_AT;
   private static final DeferredRegister<RitualFactory> RITUAL_FACTORIES;
   public static final DeferredHolder<RitualFactory, RitualFactory> INFUSE_RITUAL;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<GlobalPos>> LINKED_RELIQUARY;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<GlobalPos>> LINKED_SUMMONER;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> RITUAL_RECIPE;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> SOUL_GEM_FILL;
   public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> SPIRIT_FIRE_RECIPE;
   public static final DeferredHolder<MenuType<?>, MenuType<RitualChamberMenu>> RITUAL_CHAMBER_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<SummonerMenu>> SUMMONER_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<SoulReliquaryMenu>> SOUL_RELIQUARY_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<MachineStatusMenu>> MACHINE_STATUS_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<SpiritMachineMenu>> SPIRIT_MACHINE_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<ConclaveMenu>> CONCLAVE_MENU;
   public static final DeferredHolder<MenuType<?>, MenuType<RitualTerminalMenu>> RITUAL_TERMINAL_MENU;

   private static Properties spiritMachineProperties() {
      return Properties.of()
         .strength(3.0F, 12.0F)
         .noOcclusion()
         .sound(SoundType.STONE)
         .requiresCorrectToolForDrops()
         .lightLevel(state -> state.getValue(SpiritMachineBlock.WORKING) ? 10 : 5);
   }

   private static DeferredBlock<AmethystClusterBlock> spiritQuartzBud(String name, float height, float width, int light, SoundType sound) {
      return BLOCKS.register(
         name,
         () -> new AmethystClusterBlock(
            height,
            width,
            Properties.of().strength(1.5F).sound(sound).noOcclusion().forceSolidOn().pushReaction(PushReaction.DESTROY).lightLevel(state -> light)
         )
      );
   }

   private static Properties etherealCableProperties() {
      return Properties.of().strength(1.0F, 6.0F).noOcclusion().noCollission().sound(SoundType.AMETHYST).pushReaction(PushReaction.BLOCK);
   }

   static void register(IEventBus modBus) {
      BLOCKS.register(modBus);
      ITEMS.register(modBus);
      BLOCK_ENTITIES.register(modBus);
      DATA_COMPONENTS.register(modBus);
      CONDITIONS.register(modBus);
      MENUS.register(modBus);
      RITUAL_FACTORIES.register(modBus);
   }

   private ModRegistry() {
   }

   static {
      Map<ChamberTier, DeferredBlock<RitualChamberBlock>> blocks = new EnumMap<>(ChamberTier.class);
      Map<ChamberTier, DeferredItem<BlockItem>> items = new EnumMap<>(ChamberTier.class);

      for (ChamberTier tier : ChamberTier.values()) {
         DeferredBlock<RitualChamberBlock> block = BLOCKS.register(
            tier.blockName(),
            () -> new RitualChamberBlock(
               Properties.of().strength(2.5F, 12.0F).sound(SoundType.STONE).requiresCorrectToolForDrops().lightLevel(state -> tier.ordinal() * 3), tier
            )
         );
         blocks.put(tier, block);
         items.put(tier, ITEMS.registerSimpleBlockItem(block));
      }

      RITUAL_CHAMBERS = Collections.unmodifiableMap(blocks);
      RITUAL_CHAMBER_ITEMS = Collections.unmodifiableMap(items);
      SOUL_RELIQUARY = BLOCKS.register(
         "soul_reliquary",
         () -> new SoulReliquaryBlock(
            Properties.of().strength(3.0F, 12.0F).sound(SoundType.SCULK_CATALYST).requiresCorrectToolForDrops().noOcclusion().lightLevel(state -> 6)
         )
      );
      SOUL_RELIQUARY_ITEM = ITEMS.registerSimpleBlockItem(SOUL_RELIQUARY);
      SUMMONER = BLOCKS.register(
         "summoner", () -> new SummonerBlock(Properties.of().strength(3.0F, 12.0F).sound(SoundType.STONE).requiresCorrectToolForDrops().lightLevel(state -> 7))
      );
      SUMMONER_ITEM = ITEMS.registerSimpleBlockItem(SUMMONER);
      SOUL_DISTILLER = BLOCKS.register(
         "soul_distiller",
         () -> new SoulDistillerBlock(Properties.of().strength(3.0F, 12.0F).sound(SoundType.STONE).requiresCorrectToolForDrops().lightLevel(state -> 5))
      );
      SOUL_DISTILLER_ITEM = ITEMS.registerSimpleBlockItem(SOUL_DISTILLER);
      SPIRIT_MILL = BLOCKS.register("spirit_mill", () -> new SpiritMillBlock(spiritMachineProperties()));
      SPIRIT_MILL_ITEM = ITEMS.register(
         "spirit_mill", () -> new SpiritMachineItem((SpiritMachineBlock)SPIRIT_MILL.get(), new net.minecraft.world.item.Item.Properties())
      );
      SPIRIT_FURNACE = BLOCKS.register("spirit_furnace", () -> new SpiritFurnaceBlock(spiritMachineProperties()));
      SPIRIT_FURNACE_ITEM = ITEMS.register(
         "spirit_furnace", () -> new SpiritMachineItem((SpiritMachineBlock)SPIRIT_FURNACE.get(), new net.minecraft.world.item.Item.Properties())
      );
      SPIRIT_CRYSTALLIZER = BLOCKS.register("spirit_crystallizer", () -> new SpiritCrystallizerBlock(spiritMachineProperties()));
      SPIRIT_CRYSTALLIZER_ITEM = ITEMS.register(
         "spirit_crystallizer", () -> new SpiritMachineItem((SpiritMachineBlock)SPIRIT_CRYSTALLIZER.get(), new net.minecraft.world.item.Item.Properties())
      );
      SPIRIT_TRADER = BLOCKS.register("spirit_trader", () -> new SpiritTraderBlock(spiritMachineProperties()));
      SPIRIT_TRADER_ITEM = ITEMS.register(
         "spirit_trader", () -> new SpiritMachineItem((SpiritMachineBlock)SPIRIT_TRADER.get(), new net.minecraft.world.item.Item.Properties())
      );
      RITUAL_TERMINAL = BLOCKS.register(
         "ritual_terminal",
         () -> new RitualTerminalBlock(
            Properties.of().strength(3.0F, 12.0F).noOcclusion().sound(SoundType.METAL).requiresCorrectToolForDrops().lightLevel(state -> 5)
         )
      );
      RITUAL_TERMINAL_ITEM = ITEMS.registerSimpleBlockItem(RITUAL_TERMINAL);
      SUMMON_ANCHOR = BLOCKS.register(
         "summon_anchor",
         () -> new SummonAnchorBlock(Properties.of().strength(3.0F, 12.0F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops().lightLevel(state -> 8))
      );
      SUMMON_ANCHOR_ITEM = ITEMS.registerSimpleBlockItem(SUMMON_ANCHOR);
      SOUL_DESIGNATOR = ITEMS.register("soul_designator", () -> new SoulDesignatorItem(new net.minecraft.world.item.Item.Properties().stacksTo(1)));
      LAMP_WARDEN = BLOCKS.register(
         "lamp_warden",
         () -> new LampWardenBlock(Properties.of().strength(2.5F, 12.0F).sound(SoundType.METAL).requiresCorrectToolForDrops().lightLevel(state -> 8))
      );
      LAMP_WARDEN_ITEM = ITEMS.registerSimpleBlockItem(LAMP_WARDEN);
      SOUL_EMITTER = BLOCKS.register(
         "soul_emitter",
         () -> new SoulEmitterBlock(
            Properties.of()
               .strength(2.5F, 12.0F)
               .sound(SoundType.METAL)
               .requiresCorrectToolForDrops()
               .lightLevel(state -> state.getValue(SoulEmitterBlock.POWERED) ? 7 : 2)
         )
      );
      SOUL_EMITTER_ITEM = ITEMS.registerSimpleBlockItem(SOUL_EMITTER);
      Map<Integer, DeferredItem<SoulCellItem>> cells = new LinkedHashMap<>();
      double drain = 0.5;

      for (int kb : new int[]{1, 4, 16, 64}) {
         double idle = drain;
         cells.put(kb, ITEMS.register("soul_storage_cell_" + kb + "k", () -> new SoulCellItem(new net.minecraft.world.item.Item.Properties(), kb, idle)));
         drain *= 2.0;
      }

      SOUL_CELLS = Collections.unmodifiableMap(cells);
      CELERITY_CARD = ITEMS.register(
         "thaumaturgic_card_celerity", () -> new ThaumaturgicCardItem(new net.minecraft.world.item.Item.Properties(), ThaumaturgicCardItem.Effect.CELERITY)
      );
      EPIPHANY_CARD = ITEMS.register(
         "thaumaturgic_card_epiphany", () -> new ThaumaturgicCardItem(new net.minecraft.world.item.Item.Properties(), ThaumaturgicCardItem.Effect.EPIPHANY)
      );
      RANGE_CARD = ITEMS.register(
         "reliquary_card_range", () -> new ReliquaryCardItem(new net.minecraft.world.item.Item.Properties(), ReliquaryCardItem.Effect.RANGE)
      );
      AMPLIFIER_CARD = ITEMS.register(
         "reliquary_card_amplifier", () -> new ReliquaryCardItem(new net.minecraft.world.item.Item.Properties(), ReliquaryCardItem.Effect.AMPLIFY)
      );
      SPIRIT_QUARTZ = ITEMS.registerSimpleItem("spirit_quartz");
      SPIRIT_GEODE = BLOCKS.register(
         "spirit_geode",
         () -> new SpiritGeodeBlock(Properties.of().strength(1.5F).sound(SoundType.AMETHYST).requiresCorrectToolForDrops().lightLevel(state -> 3))
      );
      SPIRIT_GEODE_ITEM = ITEMS.registerSimpleBlockItem(SPIRIT_GEODE);
      SPIRIT_QUARTZ_CLUSTER = spiritQuartzBud("spirit_quartz_cluster", 7.0F, 3.0F, 6, SoundType.AMETHYST_CLUSTER);
      LARGE_SPIRIT_QUARTZ_BUD = spiritQuartzBud("large_spirit_quartz_bud", 5.0F, 3.0F, 4, SoundType.LARGE_AMETHYST_BUD);
      MEDIUM_SPIRIT_QUARTZ_BUD = spiritQuartzBud("medium_spirit_quartz_bud", 4.0F, 3.0F, 2, SoundType.MEDIUM_AMETHYST_BUD);
      SMALL_SPIRIT_QUARTZ_BUD = spiritQuartzBud("small_spirit_quartz_bud", 3.0F, 4.0F, 1, SoundType.SMALL_AMETHYST_BUD);
      SPIRIT_QUARTZ_CLUSTER_ITEM = ITEMS.registerSimpleBlockItem(SPIRIT_QUARTZ_CLUSTER);
      LARGE_SPIRIT_QUARTZ_BUD_ITEM = ITEMS.registerSimpleBlockItem(LARGE_SPIRIT_QUARTZ_BUD);
      MEDIUM_SPIRIT_QUARTZ_BUD_ITEM = ITEMS.registerSimpleBlockItem(MEDIUM_SPIRIT_QUARTZ_BUD);
      SMALL_SPIRIT_QUARTZ_BUD_ITEM = ITEMS.registerSimpleBlockItem(SMALL_SPIRIT_QUARTZ_BUD);
      CHALK_GLYPH_ANIMA = BLOCKS.register(
         "chalk_glyph_anima",
         () -> new ChalkGlyphBlock(
            Properties.of().sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY).replaceable().noCollission().noLootTable().strength(5.0F, 30.0F),
            () -> -13121840,
            () -> (Item)ModRegistry.ANIMA_CHALK.get()
         )
      );
      ANIMA_CHALK = ITEMS.register(
         "chalk_anima",
         () -> new ChalkItem(
            new net.minecraft.world.item.Item.Properties().durability(256).rarity(Rarity.UNCOMMON).fireResistant(), (ChalkGlyphBlock)CHALK_GLYPH_ANIMA.get()
         )
      );
      ANIMA_CHALK_IMPURE = ITEMS.registerSimpleItem("chalk_anima_impure");
      ANIMA_ALLOY_INGOT = ITEMS.registerSimpleItem("anima_alloy_ingot");
      ANIMA_PRESS = ITEMS.registerSimpleItem("anima_press");
      PRINTED_ANIMA_CIRCUIT = ITEMS.registerSimpleItem("printed_anima_circuit");
      ANIMA_PROCESSOR = ITEMS.registerSimpleItem("anima_processor");
      IESNIUM_ALLOY_INGOT = ITEMS.registerSimpleItem("iesnium_alloy_ingot");
      Map<ChamberTier, DeferredItem<AscensionSealItem>> seals = new EnumMap<>(ChamberTier.class);

      for (ChamberTier tier : List.of(ChamberTier.DJINNI, ChamberTier.AFRIT, ChamberTier.MARID)) {
         seals.put(
            tier, ITEMS.register("ascension_seal_" + tier.id(), () -> new AscensionSealItem(new net.minecraft.world.item.Item.Properties().stacksTo(16), tier))
         );
      }

      ASCENSION_SEALS = Collections.unmodifiableMap(seals);
      CONCLAVE_STONE = BLOCKS.register(
         "conclave_stone", () -> new Block(Properties.of().strength(4.0F, 1200.0F).sound(SoundType.DEEPSLATE_BRICKS).requiresCorrectToolForDrops())
      );
      CONCLAVE_STONE_ITEM = ITEMS.registerSimpleBlockItem(CONCLAVE_STONE);
      CONCLAVE_PILLAR = BLOCKS.register(
         "conclave_pillar",
         () -> new ConclavePillarBlock(Properties.of().strength(4.0F, 1200.0F).sound(SoundType.DEEPSLATE_BRICKS).requiresCorrectToolForDrops().noOcclusion())
      );
      CONCLAVE_PILLAR_ITEM = ITEMS.registerSimpleBlockItem(CONCLAVE_PILLAR);
      CONCLAVE_THRONE = BLOCKS.register(
         "conclave_throne",
         () -> new ConclaveThroneBlock(
            Properties.of().strength(6.0F, 1200.0F).sound(SoundType.NETHERITE_BLOCK).requiresCorrectToolForDrops().noOcclusion().lightLevel(state -> 10)
         )
      );
      CONCLAVE_THRONE_ITEM = ITEMS.registerSimpleBlockItem(CONCLAVE_THRONE);
      Map<Demon, DeferredItem<SigilItem>> sigils = new EnumMap<>(Demon.class);

      for (Demon demon : Demon.values()) {
         sigils.put(demon, ITEMS.register("sigil_" + demon.id(), () -> new SigilItem(new net.minecraft.world.item.Item.Properties(), demon)));
      }

      SIGILS = Collections.unmodifiableMap(sigils);
      RITUAL_PATTERN = ITEMS.registerSimpleItem("ritual_pattern", new net.minecraft.world.item.Item.Properties().stacksTo(1));
      RITUAL_CHAMBER_BE = BLOCK_ENTITIES.register(
         "ritual_chamber",
         () -> Builder.of(RitualChamberBlockEntity::new, RITUAL_CHAMBERS.values().stream().map(DeferredHolder::get).toArray(Block[]::new)).build(null)
      );
      SOUL_RELIQUARY_BE = BLOCK_ENTITIES.register(
         "soul_reliquary", () -> Builder.of(SoulReliquaryBlockEntity::new, new Block[]{(Block)SOUL_RELIQUARY.get()}).build(null)
      );
      SOUL_DISTILLER_BE = BLOCK_ENTITIES.register(
         "soul_distiller", () -> Builder.of(SoulDistillerBlockEntity::new, new Block[]{(Block)SOUL_DISTILLER.get()}).build(null)
      );
      SPIRIT_FURNACE_BE = BLOCK_ENTITIES.register(
         "spirit_furnace", () -> Builder.of(SpiritFurnaceBlockEntity::new, new Block[]{(Block)SPIRIT_FURNACE.get()}).build(null)
      );
      SPIRIT_CRYSTALLIZER_BE = BLOCK_ENTITIES.register(
         "spirit_crystallizer", () -> Builder.of(SpiritCrystallizerBlockEntity::new, new Block[]{(Block)SPIRIT_CRYSTALLIZER.get()}).build(null)
      );
      ETHEREAL_CABLE = BLOCKS.register("ethereal_cable", () -> new EtherealCableBlock(etherealCableProperties(), false));
      ETHEREAL_CABLE_ITEM = ITEMS.registerSimpleBlockItem(ETHEREAL_CABLE);
      ETHEREAL_CABLE_DENSE = BLOCKS.register("ethereal_cable_dense", () -> new EtherealCableBlock(etherealCableProperties(), true));
      ETHEREAL_CABLE_DENSE_ITEM = ITEMS.registerSimpleBlockItem(ETHEREAL_CABLE_DENSE);
      ETHEREAL_CABLE_BE = BLOCK_ENTITIES.register(
         "ethereal_cable",
         () -> Builder.of(EtherealCableBlockEntity::new, new Block[]{(Block)ETHEREAL_CABLE.get(), (Block)ETHEREAL_CABLE_DENSE.get()}).build(null)
      );
      SPIRIT_TRADER_BE = BLOCK_ENTITIES.register(
         "spirit_trader", () -> Builder.of(SpiritTraderBlockEntity::new, new Block[]{(Block)SPIRIT_TRADER.get()}).build(null)
      );
      SPIRIT_MILL_BE = BLOCK_ENTITIES.register("spirit_mill", () -> Builder.of(SpiritMillBlockEntity::new, new Block[]{(Block)SPIRIT_MILL.get()}).build(null));
      SUMMONER_BE = BLOCK_ENTITIES.register("summoner", () -> Builder.of(SummonerBlockEntity::new, new Block[]{(Block)SUMMONER.get()}).build(null));
      LAMP_WARDEN_BE = BLOCK_ENTITIES.register("lamp_warden", () -> Builder.of(LampWardenBlockEntity::new, new Block[]{(Block)LAMP_WARDEN.get()}).build(null));
      SOUL_EMITTER_BE = BLOCK_ENTITIES.register(
         "soul_emitter", () -> Builder.of(SoulEmitterBlockEntity::new, new Block[]{(Block)SOUL_EMITTER.get()}).build(null)
      );
      CONCLAVE_THRONE_BE = BLOCK_ENTITIES.register(
         "conclave_throne", () -> Builder.of(ConclaveThroneBlockEntity::new, new Block[]{(Block)CONCLAVE_THRONE.get()}).build(null)
      );
      RITUAL_TERMINAL_BE = BLOCK_ENTITIES.register(
         "ritual_terminal", () -> Builder.of(RitualTerminalBlockEntity::new, new Block[]{(Block)RITUAL_TERMINAL.get()}).build(null)
      );
      CHAMBER_MATERIALS = DATA_COMPONENTS.register(
         "chamber_materials",
         () -> DataComponentType.<Map<ResourceLocation, Integer>>builder()
            .persistent(Codec.unboundedMap(ResourceLocation.CODEC, Codec.INT))
            .networkSynchronized(ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC, ByteBufCodecs.VAR_INT))
            .build()
      );
      REPAIR_TARGET = DATA_COMPONENTS.register(
         "repair_target", () -> DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build()
      );
      REPAIR_RESULT = DATA_COMPONENTS.register(
         "repair_result", () -> DataComponentType.<CompoundTag>builder().persistent(CompoundTag.CODEC).networkSynchronized(ByteBufCodecs.COMPOUND_TAG).build()
      );
      EXPORTED_SETTINGS = DATA_COMPONENTS.register(
         "occult_exported_settings", () -> DataComponentType.<CompoundTag>builder().persistent(CompoundTag.CODEC).networkSynchronized(ByteBufCodecs.COMPOUND_TAG).build()
      );
      SUMMON_REQUEST = DATA_COMPONENTS.register(
         "summon_request", () -> DataComponentType.<CompoundTag>builder().persistent(CompoundTag.CODEC).networkSynchronized(ByteBufCodecs.COMPOUND_TAG).build()
      );
      PAIMON_RECIPE = DATA_COMPONENTS.register(
         "paimon_recipe", () -> DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build()
      );
      CHAIN_PATH = DATA_COMPONENTS.register(
         "chain_path", () -> DataComponentType.<Integer>builder().persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT).build()
      );
      CAPTURED_SPIRIT = DATA_COMPONENTS.register(
         "captured_spirit", () -> DataComponentType.<CapturedSpirit>builder().persistent(CapturedSpirit.CODEC).networkSynchronized(CapturedSpirit.STREAM_CODEC).build()
      );
      BUNE_VAULT = DATA_COMPONENTS.register(
         "bune_vault", () -> DataComponentType.<UUID>builder().persistent(UUIDUtil.CODEC).networkSynchronized(UUIDUtil.STREAM_CODEC).build()
      );
      RITUAL_INFUSION = DATA_COMPONENTS.register(
         "ritual_infusion", () -> DataComponentType.<RitualInfusion>builder().persistent(RitualInfusion.CODEC).networkSynchronized(RitualInfusion.STREAM_CODEC).build()
      );
      INFUSION_LINK = DATA_COMPONENTS.register(
         "infusion_link", () -> DataComponentType.<GlobalPos>builder().persistent(GlobalPos.CODEC).networkSynchronized(GlobalPos.STREAM_CODEC).build()
      );
      INFUSION_READY_AT = DATA_COMPONENTS.register(
         "infusion_ready_at", () -> DataComponentType.<Long>builder().persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.VAR_LONG).build()
      );
      RITUAL_FACTORIES = DeferredRegister.create(OccultismRituals.RITUAL_FACTORIES_KEY, "ae2");
      INFUSE_RITUAL = RITUAL_FACTORIES.register("infuse", () -> new RitualFactory(InfusionRitual::new));
      LINKED_RELIQUARY = DATA_COMPONENTS.register(
         "linked_reliquary", () -> DataComponentType.<GlobalPos>builder().persistent(GlobalPos.CODEC).networkSynchronized(GlobalPos.STREAM_CODEC).build()
      );
      LINKED_SUMMONER = DATA_COMPONENTS.register(
         "linked_summoner", () -> DataComponentType.<GlobalPos>builder().persistent(GlobalPos.CODEC).networkSynchronized(GlobalPos.STREAM_CODEC).build()
      );
      RITUAL_RECIPE = DATA_COMPONENTS.register(
         "ritual_recipe", () -> DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build()
      );
      SOUL_GEM_FILL = DATA_COMPONENTS.register(
         "soul_gem_fill", () -> DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build()
      );
      SPIRIT_FIRE_RECIPE = DATA_COMPONENTS.register(
         "spirit_fire_recipe", () -> DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build()
      );
      RITUAL_CHAMBER_MENU = MENUS.register("ritual_chamber", () -> IMenuTypeExtension.create(RitualChamberMenu::new));
      SUMMONER_MENU = MENUS.register("summoner", () -> IMenuTypeExtension.create(SummonerMenu::new));
      SOUL_RELIQUARY_MENU = MENUS.register("soul_reliquary", () -> IMenuTypeExtension.create(SoulReliquaryMenu::new));
      MACHINE_STATUS_MENU = MENUS.register("machine_status", () -> IMenuTypeExtension.create(MachineStatusMenu::new));
      SPIRIT_MACHINE_MENU = MENUS.register("spirit_machine", () -> IMenuTypeExtension.create(SpiritMachineMenu::new));
      CONCLAVE_MENU = MENUS.register("conclave", () -> IMenuTypeExtension.create(ConclaveMenu::new));
      RITUAL_TERMINAL_MENU = MENUS.register("ritual_terminal", () -> IMenuTypeExtension.create(RitualTerminalMenu::new));
      appeng.core.MainCreativeTab.addContents((parameters, allItems) -> {
               Output output = new Output() {
                  public void accept(ItemStack stack, TabVisibility visibility) {
                     if (Feature.allows(stack.getItem())) {
                        allItems.accept(stack, visibility);
                     }
                  }
               };
               RITUAL_CHAMBER_ITEMS.values().forEach(output::accept);
               output.accept(SPIRIT_QUARTZ);
               output.accept(SPIRIT_GEODE_ITEM);
               output.accept(SMALL_SPIRIT_QUARTZ_BUD_ITEM);
               output.accept(MEDIUM_SPIRIT_QUARTZ_BUD_ITEM);
               output.accept(LARGE_SPIRIT_QUARTZ_BUD_ITEM);
               output.accept(SPIRIT_QUARTZ_CLUSTER_ITEM);
               output.accept(ANIMA_CHALK_IMPURE);
               output.accept(ANIMA_CHALK);
               output.accept(ANIMA_ALLOY_INGOT);
               output.accept(ANIMA_PRESS);
               output.accept(PRINTED_ANIMA_CIRCUIT);
               output.accept(ANIMA_PROCESSOR);
               output.accept(IESNIUM_ALLOY_INGOT);
               ASCENSION_SEALS.values().forEach(output::accept);
               output.accept(CONCLAVE_THRONE_ITEM);
               output.accept(CONCLAVE_STONE_ITEM);
               output.accept(CONCLAVE_PILLAR_ITEM);
               SIGILS.values().forEach(output::accept);
               output.accept(SOUL_RELIQUARY_ITEM);
               output.accept(SOUL_DESIGNATOR);
               output.accept(SUMMONER_ITEM);
               output.accept(SPIRIT_MILL_ITEM);
               output.accept(SPIRIT_FURNACE_ITEM);
               output.accept(SPIRIT_CRYSTALLIZER_ITEM);
               output.accept(SPIRIT_TRADER_ITEM);
               output.accept(ETHEREAL_CABLE_ITEM);
               output.accept(ETHEREAL_CABLE_DENSE_ITEM);
               output.accept(RITUAL_TERMINAL_ITEM);
               output.accept(SUMMON_ANCHOR_ITEM);
               SOUL_CELLS.values().forEach(output::accept);
               output.accept(LAMP_WARDEN_ITEM);
               output.accept(SOUL_EMITTER_ITEM);
               output.accept(CELERITY_CARD);
               output.accept(EPIPHANY_CARD);
               output.accept(RANGE_CARD);
               output.accept(AMPLIFIER_CARD);
         });
   }
}
