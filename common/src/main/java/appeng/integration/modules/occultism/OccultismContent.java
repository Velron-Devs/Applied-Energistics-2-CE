package appeng.integration.modules.occultism;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.klikli_dev.occultism.common.item.tool.ChalkItem;
import com.mojang.serialization.Codec;

import net.minecraft.core.GlobalPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import appeng.api.ids.AEComponents;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.integration.modules.occultism.ascension.AscensionSealItem;
import appeng.integration.modules.occultism.cable.EtherealCableBlock;
import appeng.integration.modules.occultism.cable.EtherealCableBlockEntity;
import appeng.integration.modules.occultism.chamber.ChamberTier;
import appeng.integration.modules.occultism.chamber.RitualChamberBlock;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;
import appeng.integration.modules.occultism.chamber.RitualChamberMenu;
import appeng.integration.modules.occultism.chamber.RitualPattern;
import appeng.integration.modules.occultism.conclave.ConclaveMenu;
import appeng.integration.modules.occultism.conclave.ConclavePillarBlock;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlock;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.conclave.Demon;
import appeng.integration.modules.occultism.conclave.SigilItem;
import appeng.integration.modules.occultism.infusion.RitualInfusion;
import appeng.integration.modules.occultism.machine.CapturedSpirit;
import appeng.integration.modules.occultism.machine.LampWardenBlock;
import appeng.integration.modules.occultism.machine.LampWardenBlockEntity;
import appeng.integration.modules.occultism.machine.LampWardenMenu;
import appeng.integration.modules.occultism.machine.SpiritMachineBlock;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;
import appeng.integration.modules.occultism.machine.SpiritMachineItem;
import appeng.integration.modules.occultism.machine.SpiritMachineKind;
import appeng.integration.modules.occultism.machine.SpiritMachineMenu;
import appeng.integration.modules.occultism.summoner.RitualTerminalBlock;
import appeng.integration.modules.occultism.summoner.RitualTerminalBlockEntity;
import appeng.integration.modules.occultism.summoner.RitualTerminalMenu;
import appeng.integration.modules.occultism.summoner.SoulEmitterBlock;
import appeng.integration.modules.occultism.summoner.SoulEmitterBlockEntity;
import appeng.integration.modules.occultism.summoner.SoulEmitterMenu;
import appeng.integration.modules.occultism.summoner.SummonAnchorBlock;
import appeng.integration.modules.occultism.summoner.SummonTarget;
import appeng.integration.modules.occultism.summoner.SummonerBlock;
import appeng.integration.modules.occultism.summoner.SummonerBlockEntity;
import appeng.integration.modules.occultism.summoner.SummonerMenu;
import appeng.items.materials.MaterialItem;
import appeng.items.storage.BasicStorageCell;
import appeng.items.storage.StorageTier;

/**
 * Data generation does not see any of this, so the models, recipes, tags and translations are written by hand.
 */
public final class OccultismContent {
    public static final int ANIMA_COLOR = 0xFF37C6D0;

    public static final BlockDefinition<SoulAltarBlock> SOUL_ALTAR = AEBlocks.block("Soul Altar",
            AppEng.makeId("soul_reliquary"), SoulAltarBlock::new);
    public static final DeferredBlockEntityType<SoulAltarBlockEntity> SOUL_ALTAR_ENTITY = AEBlockEntities.create(
            "soul_reliquary", SoulAltarBlockEntity.class, SoulAltarBlockEntity::new, SOUL_ALTAR);

    public static final ItemDefinition<AltarCardItem> RANGE_CARD = AEItems.item("Altar Range Card",
            AppEng.makeId("reliquary_card_range"),
            p -> new AltarCardItem(p, () -> OccultismText.RangeCardHint.text(SoulAltarBlockEntity.RADIUS_PER_CARD)));
    public static final ItemDefinition<AltarCardItem> AMPLIFIER_CARD = AEItems.item("Altar Amplifier Card",
            AppEng.makeId("reliquary_card_amplifier"),
            p -> new AltarCardItem(p, OccultismText.AmplifierCardHint::text));
    public static final ItemDefinition<SoulDesignatorItem> SOUL_DESIGNATOR = AEItems.item("Soul Designator",
            AppEng.makeId("soul_designator"), SoulDesignatorItem::new);

    /** By tier. Each keeps the block entity of the last. */
    public static final Map<ChamberTier, BlockDefinition<RitualChamberBlock>> RITUAL_CHAMBERS = ritualChambers();
    @SuppressWarnings("unchecked")
    public static final DeferredBlockEntityType<RitualChamberBlockEntity> RITUAL_CHAMBER_ENTITY = AEBlockEntities
            .create("ritual_chamber", RitualChamberBlockEntity.class, RitualChamberBlockEntity::new,
                    RITUAL_CHAMBERS.values().toArray(BlockDefinition[]::new));
    public static final ItemDefinition<AltarCardItem> CELERITY_CARD = AEItems.item("Thaumaturgic Card: Celerity",
            AppEng.makeId("thaumaturgic_card_celerity"),
            p -> new AltarCardItem(p, OccultismText.CelerityCardHint::text));
    public static final ItemDefinition<AltarCardItem> EPIPHANY_CARD = AEItems.item("Thaumaturgic Card: Epiphany",
            AppEng.makeId("thaumaturgic_card_epiphany"),
            p -> new AltarCardItem(p, OccultismText.EpiphanyCardHint::text));

    public static final BlockDefinition<SummonerBlock> SUMMONER = AEBlocks.block("Summoner",
            AppEng.makeId("summoner"), SummonerBlock::new);
    public static final DeferredBlockEntityType<SummonerBlockEntity> SUMMONER_ENTITY = AEBlockEntities.create(
            "summoner", SummonerBlockEntity.class, SummonerBlockEntity::new, SUMMONER);
    public static final BlockDefinition<SummonAnchorBlock> SUMMON_ANCHOR = AEBlocks.block("Summoning Anchor",
            AppEng.makeId("summon_anchor"), SummonAnchorBlock::new);
    public static final BlockDefinition<SoulEmitterBlock> SOUL_EMITTER = AEBlocks.block("Soul Emitter",
            AppEng.makeId("soul_emitter"), SoulEmitterBlock::new);
    public static final DeferredBlockEntityType<SoulEmitterBlockEntity> SOUL_EMITTER_ENTITY = AEBlockEntities.create(
            "soul_emitter", SoulEmitterBlockEntity.class, SoulEmitterBlockEntity::new, SOUL_EMITTER);
    public static final BlockDefinition<RitualTerminalBlock> RITUAL_TERMINAL = AEBlocks.block("Ritual Terminal",
            AppEng.makeId("ritual_terminal"), RitualTerminalBlock::new);
    public static final DeferredBlockEntityType<RitualTerminalBlockEntity> RITUAL_TERMINAL_ENTITY = AEBlockEntities
            .create("ritual_terminal", RitualTerminalBlockEntity.class, RitualTerminalBlockEntity::new,
                    RITUAL_TERMINAL);

    public static final Map<SpiritMachineKind, BlockDefinition<SpiritMachineBlock>> SPIRIT_MACHINES = spiritMachines();
    @SuppressWarnings("unchecked")
    public static final DeferredBlockEntityType<SpiritMachineBlockEntity> SPIRIT_MACHINE_ENTITY = AEBlockEntities
            .create("spirit_machine", SpiritMachineBlockEntity.class, SpiritMachineBlockEntity::new,
                    SPIRIT_MACHINES.values().toArray(BlockDefinition[]::new));
    public static final BlockDefinition<LampWardenBlock> LAMP_WARDEN = AEBlocks.block("Lamp Warden",
            AppEng.makeId("lamp_warden"), LampWardenBlock::new);
    public static final DeferredBlockEntityType<LampWardenBlockEntity> LAMP_WARDEN_ENTITY = AEBlockEntities.create(
            "lamp_warden", LampWardenBlockEntity.class, LampWardenBlockEntity::new, LAMP_WARDEN);

    /** By the spirit that they bind. */
    public static final Map<ChamberTier, ItemDefinition<AscensionSealItem>> ASCENSION_SEALS = ascensionSeals();

    public static final BlockDefinition<Block> CONCLAVE_STONE = AEBlocks.block("Conclave Stone",
            AppEng.makeId("conclave_stone"), () -> new Block(conclaveStone()));
    public static final BlockDefinition<ConclavePillarBlock> CONCLAVE_PILLAR = AEBlocks.block("Conclave Pillar",
            AppEng.makeId("conclave_pillar"), () -> new ConclavePillarBlock(conclaveStone().noOcclusion()));
    public static final BlockDefinition<ConclaveThroneBlock> CONCLAVE_THRONE = AEBlocks.block("Conclave Throne",
            AppEng.makeId("conclave_throne"), ConclaveThroneBlock::new);
    public static final DeferredBlockEntityType<ConclaveThroneBlockEntity> CONCLAVE_THRONE_ENTITY = AEBlockEntities
            .create("conclave_throne", ConclaveThroneBlockEntity.class, ConclaveThroneBlockEntity::new,
                    CONCLAVE_THRONE);
    public static final Map<Demon, ItemDefinition<SigilItem>> SIGILS = sigils();

    public static final BlockDefinition<EtherealCableBlock> ETHEREAL_CABLE = AEBlocks.block("Ethereal ME Cable",
            AppEng.makeId("ethereal_cable"), () -> new EtherealCableBlock(false));
    public static final BlockDefinition<EtherealCableBlock> DENSE_ETHEREAL_CABLE = AEBlocks.block(
            "Dense Ethereal ME Cable", AppEng.makeId("ethereal_cable_dense"), () -> new EtherealCableBlock(true));
    public static final DeferredBlockEntityType<EtherealCableBlockEntity> ETHEREAL_CABLE_ENTITY = AEBlockEntities
            .create("ethereal_cable", EtherealCableBlockEntity.class, EtherealCableBlockEntity::new, ETHEREAL_CABLE,
                    DENSE_ETHEREAL_CABLE);

    /** What a Ritual Chamber was given, on the item of one that was broken. */
    public static final DataComponentType<Map<ResourceLocation, Integer>> CHAMBER_MATERIALS = component(
            "chamber_materials", DataComponentType.<Map<ResourceLocation, Integer>>builder()
                    .persistent(Codec.unboundedMap(ResourceLocation.CODEC, Codec.INT))
                    .networkSynchronized(ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC,
                            ByteBufCodecs.VAR_INT)));
    public static final DataComponentType<RitualPattern.Encoded> ENCODED_RITUAL = component("encoded_ritual",
            DataComponentType.<RitualPattern.Encoded>builder().persistent(RitualPattern.Encoded.CODEC)
                    .networkSynchronized(RitualPattern.Encoded.STREAM_CODEC));

    public static final DataComponentType<SummonTarget> ENCODED_SUMMON = component("encoded_summon",
            DataComponentType.<SummonTarget>builder().persistent(SummonTarget.MAP_CODEC.codec())
                    .networkSynchronized(SummonTarget.STREAM_CODEC));
    /** The Summoner that a Soul Designator links anchors to. */
    public static final DataComponentType<GlobalPos> LINKED_SUMMONER = component("linked_summoner",
            DataComponentType.<GlobalPos>builder().persistent(GlobalPos.CODEC)
                    .networkSynchronized(GlobalPos.STREAM_CODEC));

    public static final DataComponentType<CapturedSpirit> CAPTURED_SPIRIT = component("captured_spirit",
            DataComponentType.<CapturedSpirit>builder().persistent(CapturedSpirit.CODEC)
                    .networkSynchronized(CapturedSpirit.STREAM_CODEC));
    public static final DataComponentType<SpiritMachineBlockEntity.Output> SPIRIT_MACHINE_OUTPUT = component(
            "spirit_machine_output", DataComponentType.<SpiritMachineBlockEntity.Output>builder()
                    .persistent(SpiritMachineBlockEntity.Output.CODEC)
                    .networkSynchronized(ByteBufCodecs.fromCodec(SpiritMachineBlockEntity.Output.CODEC)));
    public static final DataComponentType<Boolean> LAMP_WARDEN_BEST = component("lamp_warden_best",
            DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL));

    /** The recipe that Paimon crafts, on the item that stands for its pattern. */
    public static final DataComponentType<ResourceLocation> PAIMON_RECIPE = component("paimon_recipe",
            DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC)
                    .networkSynchronized(ResourceLocation.STREAM_CODEC));
    /** On the item of a throne that Bune served. */
    public static final DataComponentType<UUID> BUNE_VAULT = component("bune_vault",
            DataComponentType.<UUID>builder().persistent(UUIDUtil.CODEC).networkSynchronized(UUIDUtil.STREAM_CODEC));

    static {
        component("ritual_infusion", RitualInfusion.COMPONENT);
        component("infusion_link", RitualInfusion.LINK);
        component("infusion_ready_at", RitualInfusion.READY_AT);
    }

    /** By size. */
    public static final Map<String, ItemDefinition<BasicStorageCell>> CELLS = cells();

    public static final ItemDefinition<MaterialItem> SPIRIT_QUARTZ = material("Spirit Quartz", "spirit_quartz");
    public static final BlockDefinition<SpiritGeodeBlock> SPIRIT_GEODE = AEBlocks.block("Spirit Geode",
            AppEng.makeId("spirit_geode"), () -> new SpiritGeodeBlock());
    /** From the smallest bud to the cluster. */
    public static final List<BlockDefinition<AmethystClusterBlock>> SPIRIT_QUARTZ_STAGES = List.of(
            spiritQuartz("Small Spirit Quartz Bud", "small_spirit_quartz_bud", 3, 4, 1, SoundType.SMALL_AMETHYST_BUD),
            spiritQuartz("Medium Spirit Quartz Bud", "medium_spirit_quartz_bud", 4, 3, 2,
                    SoundType.MEDIUM_AMETHYST_BUD),
            spiritQuartz("Large Spirit Quartz Bud", "large_spirit_quartz_bud", 5, 3, 4, SoundType.LARGE_AMETHYST_BUD),
            spiritQuartz("Spirit Quartz Cluster", "spirit_quartz_cluster", 7, 3, 6, SoundType.AMETHYST_CLUSTER));
    public static final ItemDefinition<MaterialItem> ANIMA_ALLOY = material("Anima Alloy", "anima_alloy_ingot");
    public static final ItemDefinition<MaterialItem> SOLOMONIC_BRASS = material("Solomonic Brass",
            "iesnium_alloy_ingot");
    public static final ItemDefinition<MaterialItem> ANIMA_PRESS = material("Inscriber Anima Press", "anima_press");
    public static final ItemDefinition<MaterialItem> PRINTED_ANIMA_CIRCUIT = material("Printed Anima Circuit",
            "printed_anima_circuit");
    public static final ItemDefinition<MaterialItem> ANIMA_PROCESSOR = material("Anima Processor", "anima_processor");

    // Drawn with the chalk, so it has no item of its own
    public static final Supplier<ChalkGlyphBlock> ANIMA_GLYPH = AEBlocks.DR.register("chalk_glyph_anima",
            () -> new ChalkGlyphBlock(BlockBehaviour.Properties.of().sound(SoundType.WOOL)
                    .pushReaction(PushReaction.DESTROY).replaceable().noCollission().noLootTable()
                    .strength(5.0F, 30.0F), () -> ANIMA_COLOR, () -> chalk()));
    public static final ItemDefinition<ChalkItem> ANIMA_CHALK = AEItems.item("Anima Chalk",
            AppEng.makeId("chalk_anima"), p -> new ChalkItem(
                    p.durability(256).rarity(Rarity.UNCOMMON).fireResistant(), ANIMA_GLYPH.get()));
    public static final ItemDefinition<MaterialItem> IMPURE_ANIMA_CHALK = material("Impure Anima Chalk",
            "chalk_anima_impure");

    private OccultismContent() {
    }

    public static void init() {
        // Registers the menus
        Objects.requireNonNull(SoulAltarMenu.TYPE);
        Objects.requireNonNull(RitualChamberMenu.TYPE);
        Objects.requireNonNull(SummonerMenu.TYPE);
        Objects.requireNonNull(SoulEmitterMenu.TYPE);
        Objects.requireNonNull(RitualTerminalMenu.TYPE);
        Objects.requireNonNull(SpiritMachineMenu.TYPE);
        Objects.requireNonNull(LampWardenMenu.TYPE);
        Objects.requireNonNull(ConclaveMenu.TYPE);
    }

    private static Item chalk() {
        return ANIMA_CHALK.asItem();
    }

    private static ItemDefinition<MaterialItem> material(String name, String id) {
        return AEItems.item(name, AppEng.makeId(id), MaterialItem::new);
    }

    private static BlockDefinition<AmethystClusterBlock> spiritQuartz(String name, String id, float height, float width,
            int light, SoundType sound) {
        return AEBlocks.block(name, AppEng.makeId(id), () -> new AmethystClusterBlock(height, width,
                BlockBehaviour.Properties.of().strength(1.5F).sound(sound).noOcclusion().forceSolidOn()
                        .pushReaction(PushReaction.DESTROY).lightLevel(state -> light)));
    }

    private static <T> DataComponentType<T> component(String id, DataComponentType.Builder<T> builder) {
        return component(id, builder.build());
    }

    private static <T> DataComponentType<T> component(String id, DataComponentType<T> type) {
        AEComponents.DR.register(id, () -> type);
        return type;
    }

    private static Map<ChamberTier, BlockDefinition<RitualChamberBlock>> ritualChambers() {
        var chambers = new EnumMap<ChamberTier, BlockDefinition<RitualChamberBlock>>(ChamberTier.class);
        for (var tier : ChamberTier.values()) {
            var name = tier == ChamberTier.EMPTY ? "Ritual Chamber"
                    : "Ritual Chamber: " + tier.getDisplayName().getString();
            chambers.put(tier, AEBlocks.block(name, AppEng.makeId(tier.getBlockId()),
                    () -> new RitualChamberBlock(tier)));
        }
        return chambers;
    }

    private static Map<ChamberTier, ItemDefinition<AscensionSealItem>> ascensionSeals() {
        var seals = new EnumMap<ChamberTier, ItemDefinition<AscensionSealItem>>(ChamberTier.class);
        for (var tier : List.of(ChamberTier.DJINNI, ChamberTier.AFRIT, ChamberTier.MARID)) {
            seals.put(tier, AEItems.item("Ascension Seal: " + tier.getDisplayName().getString(),
                    AppEng.makeId("ascension_seal_" + tier.getSerializedName()),
                    p -> new AscensionSealItem(p, tier)));
        }
        return seals;
    }

    private static Map<Demon, ItemDefinition<SigilItem>> sigils() {
        var sigils = new EnumMap<Demon, ItemDefinition<SigilItem>>(Demon.class);
        for (var demon : Demon.values()) {
            sigils.put(demon, AEItems.item("Sigil of " + demon.getDisplayName().getString(),
                    AppEng.makeId("sigil_" + demon.getId()), p -> new SigilItem(p, demon)));
        }
        return sigils;
    }

    private static BlockBehaviour.Properties conclaveStone() {
        return BlockBehaviour.Properties.of().strength(4.0F, 1200.0F).requiresCorrectToolForDrops()
                .sound(SoundType.DEEPSLATE_BRICKS);
    }

    private static Map<SpiritMachineKind, BlockDefinition<SpiritMachineBlock>> spiritMachines() {
        var machines = new EnumMap<SpiritMachineKind, BlockDefinition<SpiritMachineBlock>>(SpiritMachineKind.class);
        machines.put(SpiritMachineKind.MILL, spiritMachine("Spirit Mill", SpiritMachineKind.MILL));
        machines.put(SpiritMachineKind.FURNACE, spiritMachine("Spirit Furnace", SpiritMachineKind.FURNACE));
        machines.put(SpiritMachineKind.CRYSTALLIZER,
                spiritMachine("Spirit Crystallizer", SpiritMachineKind.CRYSTALLIZER));
        machines.put(SpiritMachineKind.TRADER, spiritMachine("Spirit Trader", SpiritMachineKind.TRADER));
        return machines;
    }

    private static BlockDefinition<SpiritMachineBlock> spiritMachine(String name, SpiritMachineKind kind) {
        return AEBlocks.block(name, AppEng.makeId(kind.getId()), () -> new SpiritMachineBlock(kind),
                SpiritMachineItem::new);
    }

    private static Map<String, ItemDefinition<BasicStorageCell>> cells() {
        var cells = new LinkedHashMap<String, ItemDefinition<BasicStorageCell>>();
        for (var tier : List.of(StorageTier.SIZE_1K, StorageTier.SIZE_4K, StorageTier.SIZE_16K,
                StorageTier.SIZE_64K)) {
            var kilobytes = tier.kilobytes();
            cells.put(tier.idSuffix(), AEItems.item(tier.namePrefix() + " ME Mob Soul Storage Cell",
                    AppEng.makeId("mob_soul_storage_cell_" + tier.idSuffix()),
                    p -> new BasicStorageCell(p.stacksTo(1), tier.idleDrain(), kilobytes, kilobytes * 8, 63,
                            MobSoulKeyType.INSTANCE)));
        }
        return cells;
    }
}
