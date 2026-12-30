package appeng.core.definitions.tiers;

import static appeng.block.AEBaseBlock.metalProps;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import appeng.api.upgrades.Upgrades;
import appeng.block.AEBaseEntityBlock;
import appeng.block.tiers.TieredAssemblerBlock;
import appeng.block.tiers.TieredCondenserBlock;
import appeng.block.tiers.TieredGrowthChamberBlock;
import appeng.block.tiers.TieredInterfaceBlock;
import appeng.block.tiers.TieredProviderBlock;
import appeng.blockentity.crafting.PatternProviderBlockEntity;
import appeng.blockentity.misc.CondenserBlockEntity;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity;
import appeng.blockentity.misc.InterfaceBlockEntity;
import appeng.blockentity.tiers.TieredAssemblerBlockEntity;
import appeng.blockentity.tiers.TieredCondenserBlockEntity;
import appeng.blockentity.tiers.TieredInterfaceBlockEntity;
import appeng.blockentity.tiers.TieredProviderBlockEntity;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlockEntities;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.DeferredBlockEntityType;
import appeng.core.definitions.ItemDefinition;
import appeng.core.localization.GuiText;
import appeng.items.parts.PartItem;
import appeng.items.tiers.PatternPackageItem;
import appeng.items.tiers.TieredCondenserItem;
import appeng.items.tiers.TieredInterfacePartItem;
import appeng.items.tiers.TieredProviderPartItem;
import appeng.parts.tiers.TieredInterfacePart;
import appeng.parts.tiers.TieredProviderPart;

/**
 * Tiered molecular assemblers, pattern providers, interfaces, crystal growth chambers and matter condensers.
 */
public final class ExtraTiers {
    public static final Map<CraftingTier, BlockDefinition<TieredAssemblerBlock>> ASSEMBLERS = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CraftingTier, BlockDefinition<TieredProviderBlock>> PROVIDERS = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CraftingTier, ItemDefinition<PartItem<TieredProviderPart>>> PROVIDER_PARTS = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CraftingTier, BlockDefinition<TieredInterfaceBlock>> INTERFACES = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CraftingTier, ItemDefinition<PartItem<TieredInterfacePart>>> INTERFACE_PARTS = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CraftingTier, BlockDefinition<TieredGrowthChamberBlock>> GROWTH_CHAMBERS = new EnumMap<>(
            CraftingTier.class);
    public static final Map<CondenserTier, BlockDefinition<TieredCondenserBlock>> CONDENSERS = new EnumMap<>(
            CondenserTier.class);
    public static final ItemDefinition<PatternPackageItem> PATTERN_PACKAGE;

    public static final DeferredBlockEntityType<TieredAssemblerBlockEntity> ASSEMBLER_ENTITY;
    public static final DeferredBlockEntityType<PatternProviderBlockEntity> PROVIDER_ENTITY;
    public static final DeferredBlockEntityType<InterfaceBlockEntity> INTERFACE_ENTITY;
    public static final DeferredBlockEntityType<CrystalGrowthChamberBlockEntity> GROWTH_CHAMBER_ENTITY;
    public static final DeferredBlockEntityType<CondenserBlockEntity> CONDENSER_ENTITY;

    static {
        AEItems.DR.addAlias(AppEng.makeId("cable_mega_interface"), AppEng.makeId("cable_dense_interface"));
        AEItems.DR.addAlias(AppEng.makeId("cable_mega_pattern_provider"),
                AppEng.makeId("cable_dense_pattern_provider"));
        AEItems.DR.addAlias(AppEng.makeId("mega_upgrade"), AppEng.makeId("dense_upgrade"));

        for (var tier : CraftingTier.values()) {
            ASSEMBLERS.put(tier, AEBlocks.block(tier.englishName() + " Molecular Assembler",
                    AppEng.makeId(tier.id() + "_molecular_assembler"),
                    () -> new TieredAssemblerBlock(metalProps().noOcclusion(), tier)));
        }

        for (var tier : CraftingTier.values()) {
            PROVIDERS.put(tier, AEBlocks.block("ME " + tier.englishName() + " Pattern Provider",
                    AppEng.makeId(tier.id() + "_pattern_provider"), () -> new TieredProviderBlock(tier)));
            TieredProviderPart.registerModels(tier);
            PROVIDER_PARTS.put(tier, AEItems.item("ME " + tier.englishName() + " Pattern Provider Panel",
                    AppEng.makeId("cable_" + tier.id() + "_pattern_provider"),
                    p -> new TieredProviderPartItem(p, tier)));
        }

        for (var tier : CraftingTier.values()) {
            INTERFACES.put(tier, AEBlocks.block("ME " + tier.englishName() + " Interface",
                    AppEng.makeId(tier.id() + "_interface"), () -> new TieredInterfaceBlock(tier)));
            TieredInterfacePart.registerModels(tier);
            INTERFACE_PARTS.put(tier, AEItems.item("ME " + tier.englishName() + " Interface Panel",
                    AppEng.makeId("cable_" + tier.id() + "_interface"), p -> new TieredInterfacePartItem(p, tier)));
        }

        for (var tier : CraftingTier.values()) {
            GROWTH_CHAMBERS.put(tier, AEBlocks.block(tier.englishName() + " Crystal Growth Chamber",
                    AppEng.makeId(tier.id() + "_crystal_growth_chamber"), () -> new TieredGrowthChamberBlock(tier)));
        }

        PATTERN_PACKAGE = AEItems.item("Pattern Package", AppEng.makeId("pattern_package"),
                p -> new PatternPackageItem(p.stacksTo(1)));

        for (var tier : CondenserTier.values()) {
            CONDENSERS.put(tier, AEBlocks.block("Matter Condenser Mk" + tier.level(),
                    AppEng.makeId("condenser_" + tier.suffix()), () -> new TieredCondenserBlock(tier),
                    (block, properties) -> new TieredCondenserItem(block, properties, tier)));
        }

        ASSEMBLER_ENTITY = AEBlockEntities.create("tiered_molecular_assembler", TieredAssemblerBlockEntity.class,
                TieredAssemblerBlockEntity::new, blocks(ASSEMBLERS.values()));
        PROVIDER_ENTITY = AEBlockEntities.create("tiered_pattern_provider", PatternProviderBlockEntity.class,
                TieredProviderBlockEntity::new, blocks(PROVIDERS.values()));
        INTERFACE_ENTITY = AEBlockEntities.create("tiered_interface", InterfaceBlockEntity.class,
                TieredInterfaceBlockEntity::new, blocks(INTERFACES.values()));
        GROWTH_CHAMBER_ENTITY = AEBlockEntities.create("tiered_crystal_growth_chamber",
                CrystalGrowthChamberBlockEntity.class,
                (type, pos, state) -> new CrystalGrowthChamberBlockEntity(type, pos, state,
                        ((TieredGrowthChamberBlock) state.getBlock()).tier().growthRows()),
                blocks(GROWTH_CHAMBERS.values()));
        CONDENSER_ENTITY = AEBlockEntities.create("tiered_condenser", CondenserBlockEntity.class,
                TieredCondenserBlockEntity::new, blocks(CONDENSERS.values()));
    }

    private ExtraTiers() {
    }

    @SuppressWarnings("unchecked")
    private static <T extends AEBaseEntityBlock<?>> BlockDefinition<T>[] blocks(
            Iterable<? extends BlockDefinition<? extends T>> definitions) {
        List<BlockDefinition<?>> result = new ArrayList<>();
        definitions.forEach(result::add);
        return result.toArray(BlockDefinition[]::new);
    }

    /**
     * Forces the registration.
     */
    public static void init() {
    }

    public static void initUpgrades() {
        for (var assembler : ASSEMBLERS.values()) {
            Upgrades.add(AEItems.SPEED_CARD, assembler, 5);
        }
        for (var tier : CraftingTier.values()) {
            for (ItemLike host : new ItemLike[] { PROVIDERS.get(tier), PROVIDER_PARTS.get(tier),
                    INTERFACES.get(tier), INTERFACE_PARTS.get(tier) }) {
                Upgrades.add(AEItems.FUZZY_CARD, host, 1, GuiText.Interface.getTranslationKey());
                Upgrades.add(AEItems.CRAFTING_CARD, host, 1, GuiText.Interface.getTranslationKey());
            }
            Upgrades.add(AEItems.SPEED_CARD, GROWTH_CHAMBERS.get(tier), CrystalGrowthChamberBlockEntity.SPEED_CARDS);
            Upgrades.add(AEItems.REDSTONE_CARD, GROWTH_CHAMBERS.get(tier), 1);
        }
    }

    /**
     * @return Whether the item is one of the tiered molecular assemblers.
     */
    public static boolean isAssembler(Item item) {
        return ASSEMBLERS.values().stream().anyMatch(definition -> definition.asItem() == item);
    }
}
