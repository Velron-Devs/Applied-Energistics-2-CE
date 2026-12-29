package appeng.integration.modules.occultism;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.klikli_dev.occultism.common.block.ChalkGlyphBlock;
import com.klikli_dev.occultism.common.item.tool.ChalkItem;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;

import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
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

    /** By size. */
    public static final Map<String, ItemDefinition<BasicStorageCell>> CELLS = cells();

    public static final ItemDefinition<MaterialItem> SPIRIT_QUARTZ = material("Spirit Quartz", "spirit_quartz");
    public static final ItemDefinition<MaterialItem> ANIMA_ALLOY = material("Anima Alloy", "anima_alloy_ingot");
    public static final ItemDefinition<MaterialItem> ANIMA_PRESS = material("Inscriber Anima Press", "anima_press");
    public static final ItemDefinition<MaterialItem> PRINTED_ANIMA_CIRCUIT = material("Printed Anima Circuit",
            "printed_anima_circuit");
    public static final ItemDefinition<MaterialItem> ANIMA_PROCESSOR = material("Anima Processor", "anima_processor");

    // Drawn with the chalk, so it has no item of its own
    public static final DeferredBlock<ChalkGlyphBlock> ANIMA_GLYPH = AEBlocks.DR.register("chalk_glyph_anima",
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

    static void init() {
        // Registers the menu
        Objects.requireNonNull(SoulAltarMenu.TYPE);
    }

    private static Item chalk() {
        return ANIMA_CHALK.asItem();
    }

    private static ItemDefinition<MaterialItem> material(String name, String id) {
        return AEItems.item(name, AppEng.makeId(id), MaterialItem::new);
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
