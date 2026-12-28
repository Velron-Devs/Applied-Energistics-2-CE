package appeng.core.definitions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import net.minecraft.resources.ResourceLocation;

import appeng.core.AppEng;
import appeng.items.materials.MaterialItem;
import appeng.items.storage.BasicStorageCell;
import appeng.items.storage.StorageTier;
import appeng.items.tools.powered.PortableCellItem;
import appeng.menu.me.common.MEStorageMenu;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.XpStorageCell;

/**
 * Items for the single-resource storage cells. A resource whose mod is missing has no items.
 */
public final class ResourceCells {
    /**
     * Add larger tiers here; items, models, recipes and upgrades follow from this list.
     */
    public static final List<StorageTier> TIERS = Stream.concat(Stream.of(StorageTier.SIZE_1K, StorageTier.SIZE_4K,
            StorageTier.SIZE_16K, StorageTier.SIZE_64K, StorageTier.SIZE_256K), StorageTier.HIGH_TIERS.stream())
            .toList();

    public record Cell(ResourceType resource, StorageTier tier, ItemDefinition<BasicStorageCell> cell) {
    }

    public record Portable(ResourceType resource, StorageTier tier, ItemDefinition<PortableCellItem> cell) {
    }

    /** By resource and unit. */
    private static final Map<ResourceType, Map<String, ItemDefinition<MaterialItem>>> HOUSINGS = new EnumMap<>(
            ResourceType.class);

    public static final List<Cell> CELLS = register();

    /** Only for the resources that have textures for them. */
    public static final List<Portable> PORTABLES = registerPortables();

    private ResourceCells() {
    }

    /**
     * Forces the items to be registered.
     */
    public static void init() {
    }

    /**
     * @return The housing for cells of the given size.
     */
    public static ItemDefinition<MaterialItem> housing(ResourceType resource, StorageTier tier) {
        return HOUSINGS.get(resource).get(tier.unit());
    }

    /**
     * @return All housings from small to large, or none if the mod of the resource is missing.
     */
    public static Collection<ItemDefinition<MaterialItem>> housings(ResourceType resource) {
        return HOUSINGS.getOrDefault(resource, Map.of()).values();
    }

    /**
     * @return The model shown in drives.
     */
    public static ResourceLocation driveModel(ResourceType resource, StorageTier tier) {
        return AppEng.makeId("block/drive/cells/" + tier.idSuffix() + "_" + resource.id() + "_cell");
    }

    private static List<Cell> register() {
        var cells = new ArrayList<Cell>();
        for (var resource : ResourceType.values()) {
            if (!resource.isAvailable()) {
                continue;
            }

            HOUSINGS.put(resource, AEItems.cellHousings("ME " + resource.englishName() + " Cell Housing",
                    AppEng.makeId(resource.id() + "_cell_housing")));

            for (var tier : TIERS) {
                var kb = tier.kilobytes();
                var bytesPerType = tier.bytes() / 128;
                var drain = tier.idleDrain();
                ItemDefinition<BasicStorageCell> cell = AEItems.item(
                        tier.namePrefix() + " ME " + resource.englishName() + " Storage Cell",
                        AppEng.makeId(resource.id() + "_storage_cell_" + tier.idSuffix()),
                        p -> resource == ResourceType.XP
                                ? new XpStorageCell(p.stacksTo(1), drain, kb, bytesPerType)
                                : new BasicStorageCell(p.stacksTo(1), drain, kb, bytesPerType, 1,
                                        resource.keyType()));
                cells.add(new Cell(resource, tier, cell));
            }
        }
        return List.copyOf(cells);
    }

    private static List<Portable> registerPortables() {
        var portables = new ArrayList<Portable>();
        for (var resource : List.of(ResourceType.SOURCE, ResourceType.MANA)) {
            if (!resource.isAvailable()) {
                continue;
            }
            for (var tier : TIERS) {
                portables.add(new Portable(resource, tier, AEItems.item(
                        tier.namePrefix() + " Portable " + resource.englishName() + " Cell",
                        AppEng.makeId("portable_" + resource.id() + "_cell_" + tier.idSuffix()),
                        p -> new PortableCellItem(resource.keyType(), 1, MEStorageMenu.PORTABLE_FLUID_CELL_TYPE, tier,
                                p.stacksTo(1), 0x80caff))));
            }
        }
        return List.copyOf(portables);
    }
}
