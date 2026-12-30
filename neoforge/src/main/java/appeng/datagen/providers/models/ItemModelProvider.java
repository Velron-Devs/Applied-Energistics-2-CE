package appeng.datagen.providers.models;

import java.util.List;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import appeng.api.ids.AEItemIds;
import appeng.api.util.AEColor;
import appeng.client.render.model.MemoryCardModel;
import appeng.core.AppEng;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.ItemDefinition;
import appeng.core.definitions.ResourceCells;
import appeng.datagen.providers.IAE2DataProvider;
import appeng.integration.modules.mekanism.ChemicalCells;
import appeng.items.storage.StorageTier;
import appeng.resourcecells.ResourceType;

public class ItemModelProvider extends net.neoforged.neoforge.client.model.generators.ItemModelProvider
        implements IAE2DataProvider {
    public ItemModelProvider(PackOutput packOutput, ExistingFileHelper existingFileHelper) {
        super(packOutput, AppEng.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        registerPaintballs();

        flatSingleLayer(AEItems.MISSING_CONTENT, "minecraft:item/barrier");

        flatSingleLayer(MemoryCardModel.MODEL_BASE, "item/memory_card_base")
                .texture("layer1", "item/memory_card_led");
        builtInItemModel("memory_card");

        builtInItemModel("facade");
        builtInItemModel("meteorite_compass");

        flatSingleLayer(AEItems.ADVANCED_CARD, "item/advanced_card");
        flatSingleLayer(AEItems.VOID_CARD, "item/card_void");
        flatSingleLayer(AEItems.ANNIHILATION_CORE, "item/annihilation_core");
        flatSingleLayer(AEItems.BASIC_CARD, "item/basic_card");
        flatSingleLayer(AEItems.BLANK_PATTERN, "item/blank_pattern");
        flatSingleLayer(AEItems.CALCULATION_PROCESSOR, "item/calculation_processor");
        flatSingleLayer(AEItems.CALCULATION_PROCESSOR_PRESS, "item/calculation_processor_press");
        flatSingleLayer(AEItems.CALCULATION_PROCESSOR_PRINT, "item/printed_calculation_processor");
        flatSingleLayer(AEItems.CAPACITY_CARD, "item/card_capacity");
        storageCell(AEItems.ITEM_CELL_1K, "item/item_storage_cell_1k");
        storageCell(AEItems.ITEM_CELL_4K, "item/item_storage_cell_4k");
        storageCell(AEItems.ITEM_CELL_16K, "item/item_storage_cell_16k");
        storageCell(AEItems.ITEM_CELL_64K, "item/item_storage_cell_64k");
        storageCell(AEItems.ITEM_CELL_256K, "item/item_storage_cell_256k");
        flatSingleLayer(AEItems.CERTUS_QUARTZ_CRYSTAL, "item/certus_quartz_crystal");
        flatSingleLayer(AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED, "item/certus_quartz_crystal_charged");
        flatSingleLayer(AEItems.CERTUS_QUARTZ_DUST, "item/certus_quartz_dust");
        flatSingleLayer(AEItems.CERTUS_QUARTZ_KNIFE, "item/certus_quartz_cutting_knife");
        flatSingleLayer(AEItems.CERTUS_QUARTZ_WRENCH, "item/certus_quartz_wrench");
        flatSingleLayer(AEItems.CRAFTING_CARD, "item/card_crafting");
        flatSingleLayer(AEItems.CRAFTING_PATTERN, "item/crafting_pattern");
        flatSingleLayer(AEItems.DEBUG_CARD, "item/debug_card");
        flatSingleLayer(AEItems.DEBUG_ERASER, "item/debug/eraser");
        flatSingleLayer(AEItems.DEBUG_METEORITE_PLACER, "item/debug/meteorite_placer");
        flatSingleLayer(AEItems.DEBUG_REPLICATOR_CARD, "item/debug/replicator_card");
        flatSingleLayer(AEItems.ENDER_DUST, "item/ender_dust");
        flatSingleLayer(AEItems.ENERGY_CARD, "item/card_energy");
        flatSingleLayer(AEItems.GREATER_ENERGY_CARD, "item/greater_energy_card");
        flatSingleLayer(AEItems.DENSE_UPGRADE, "item/dense_upgrade");
        flatSingleLayer(AEItems.PORTABLE_CELL_WORKBENCH, "item/portable_cell_workbench");
        flatSingleLayer(AEItems.COMPRESSION_CARD, "item/compression_card");
        flatSingleLayer(AEItems.BULK_CELL_COMPONENT, "item/bulk_cell_component");
        storageCell(AEItems.BULK_ITEM_CELL, "item/bulk_item_cell");
        flatSingleLayer(AEItems.UNIVERSAL_PRESS, "item/universal_press");
        flatSingleLayer(AEItems.ENGINEERING_PROCESSOR, "item/engineering_processor");
        flatSingleLayer(AEItems.ENGINEERING_PROCESSOR_PRESS, "item/engineering_processor_press");
        flatSingleLayer(AEItems.ENGINEERING_PROCESSOR_PRINT, "item/printed_engineering_processor");
        flatSingleLayer(AEItems.EQUAL_DISTRIBUTION_CARD, "item/card_equal_distribution");
        storageCell(AEItems.FLUID_CELL_1K, "item/fluid_storage_cell_1k");
        storageCell(AEItems.FLUID_CELL_4K, "item/fluid_storage_cell_4k");
        storageCell(AEItems.FLUID_CELL_16K, "item/fluid_storage_cell_16k");
        storageCell(AEItems.FLUID_CELL_64K, "item/fluid_storage_cell_64k");
        storageCell(AEItems.FLUID_CELL_256K, "item/fluid_storage_cell_256k");
        storageCell(AEItems.TYPELESS_ITEM_CELL_1K, "item/typeless_item_storage_cell_1k");
        storageCell(AEItems.TYPELESS_ITEM_CELL_4K, "item/typeless_item_storage_cell_4k");
        storageCell(AEItems.TYPELESS_ITEM_CELL_16K, "item/typeless_item_storage_cell_16k");
        storageCell(AEItems.TYPELESS_ITEM_CELL_64K, "item/typeless_item_storage_cell_64k");
        storageCell(AEItems.TYPELESS_ITEM_CELL_256K, "item/typeless_item_storage_cell_256k");
        storageCell(AEItems.TYPELESS_FLUID_CELL_1K, "item/typeless_fluid_storage_cell_1k");
        storageCell(AEItems.TYPELESS_FLUID_CELL_4K, "item/typeless_fluid_storage_cell_4k");
        storageCell(AEItems.TYPELESS_FLUID_CELL_16K, "item/typeless_fluid_storage_cell_16k");
        storageCell(AEItems.TYPELESS_FLUID_CELL_64K, "item/typeless_fluid_storage_cell_64k");
        storageCell(AEItems.TYPELESS_FLUID_CELL_256K, "item/typeless_fluid_storage_cell_256k");
        flatSingleLayer(AEItems.FLUIX_CRYSTAL, "item/fluix_crystal");
        flatSingleLayer(AEItems.FLUIX_DUST, "item/fluix_dust");
        flatSingleLayer(AEItems.FLUIX_PEARL, "item/fluix_pearl");
        flatSingleLayer(AEItems.FLUIX_UPGRADE_SMITHING_TEMPLATE, "item/fluix_upgrade_smithing_template");
        flatSingleLayer(AEItems.FORMATION_CORE, "item/formation_core");
        flatSingleLayer(AEItems.FUZZY_CARD, "item/card_fuzzy");
        flatSingleLayer(AEItems.INVERTER_CARD, "item/card_inverter");
        flatSingleLayer(AEItems.CELL_COMPONENT_16K, "item/cell_component_16k");
        flatSingleLayer(AEItems.CELL_COMPONENT_1K, "item/cell_component_1k");
        flatSingleLayer(AEItems.CELL_COMPONENT_4K, "item/cell_component_4k");
        flatSingleLayer(AEItems.CELL_COMPONENT_64K, "item/cell_component_64k");
        flatSingleLayer(AEItems.CELL_COMPONENT_256K, "item/cell_component_256k");
        flatSingleLayer(AEItems.CREATIVE_CELL, "item/creative_storage_cell");
        flatSingleLayer(AEItems.LOGIC_PROCESSOR, "item/logic_processor");
        flatSingleLayer(AEItems.LOGIC_PROCESSOR_PRESS, "item/logic_processor_press");
        flatSingleLayer(AEItems.LOGIC_PROCESSOR_PRINT, "item/printed_logic_processor");
        flatSingleLayer(AEItems.MATTER_BALL, "item/matter_ball");
        flatSingleLayer(AEItems.NAME_PRESS, "item/name_press");
        flatSingleLayer(AEItems.NETHER_QUARTZ_KNIFE, "item/nether_quartz_cutting_knife");
        flatSingleLayer(AEItems.NETHER_QUARTZ_WRENCH, "item/nether_quartz_wrench");
        portableCell(AEItems.PORTABLE_ITEM_CELL1K, "item", "1k");
        portableCell(AEItems.PORTABLE_ITEM_CELL4K, "item", "4k");
        portableCell(AEItems.PORTABLE_ITEM_CELL16K, "item", "16k");
        portableCell(AEItems.PORTABLE_ITEM_CELL64K, "item", "64k");
        portableCell(AEItems.PORTABLE_ITEM_CELL256K, "item", "256k");
        portableCell(AEItems.PORTABLE_FLUID_CELL1K, "fluid", "1k");
        portableCell(AEItems.PORTABLE_FLUID_CELL4K, "fluid", "4k");
        portableCell(AEItems.PORTABLE_FLUID_CELL16K, "fluid", "16k");
        portableCell(AEItems.PORTABLE_FLUID_CELL64K, "fluid", "64k");
        portableCell(AEItems.PORTABLE_FLUID_CELL256K, "fluid", "256k");
        flatSingleLayer(AEItems.PROCESSING_PATTERN, "item/processing_pattern");
        flatSingleLayer(AEItems.QUANTUM_ENTANGLED_SINGULARITY, "item/quantum_entangled_singularity");
        flatSingleLayer(AEItems.REDSTONE_CARD, "item/card_redstone");
        flatSingleLayer(AEItems.SILICON, "item/silicon");
        flatSingleLayer(AEItems.SILICON_PRESS, "item/silicon_press");
        flatSingleLayer(AEItems.SILICON_PRINT, "item/printed_silicon");
        flatSingleLayer(AEItems.SINGULARITY, "item/singularity");
        flatSingleLayer(AEItems.SKY_DUST, "item/sky_dust");
        flatSingleLayer(AEItems.SPATIAL_2_CELL_COMPONENT, "item/spatial_cell_component_2");
        flatSingleLayer(AEItems.SPATIAL_16_CELL_COMPONENT, "item/spatial_cell_component_16");
        flatSingleLayer(AEItems.SPATIAL_128_CELL_COMPONENT, "item/spatial_cell_component_128");
        flatSingleLayer(AEItems.SPATIAL_CELL2, "item/spatial_storage_cell_2");
        flatSingleLayer(AEItems.SPATIAL_CELL16, "item/spatial_storage_cell_16");
        flatSingleLayer(AEItems.SPATIAL_CELL128, "item/spatial_storage_cell_128");
        flatSingleLayer(AEItems.SPEED_CARD, "item/card_speed");
        flatSingleLayer(AEItems.SMITHING_TABLE_PATTERN, "item/smithing_table_pattern");
        flatSingleLayer(AEItems.STONECUTTING_PATTERN, "item/stonecutting_pattern");
        flatSingleLayer(AEItemIds.GUIDE, "item/guide");
        flatSingleLayer(AEItems.VIEW_CELL, "item/view_cell");
        flatSingleLayer(AEItems.WIRELESS_BOOSTER, "item/wireless_booster");
        dyeableTerminal(AEItems.WIRELESS_CRAFTING_TERMINAL, "wireless_crafting_terminal");
        flatSingleLayer(AEItems.WIRELESS_RECEIVER, "item/wireless_receiver");
        dyeableTerminal(AEItems.WIRELESS_TERMINAL, "wireless_terminal");
        dyeableTerminal(AEItems.WIRELESS_PATTERN_ENCODING_TERMINAL, "wireless_pattern_encoding_terminal");
        dyeableTerminal(AEItems.WIRELESS_PATTERN_ACCESS_TERMINAL, "wireless_pattern_access_terminal");
        // Placeholders until these terminals get their own textures
        dyeableTerminal(AEItems.WIRELESS_FILTER_TERMINAL, "wireless_filter_terminal");
        dyeableTerminal(AEItems.WIRELESS_DRIVE_TERMINAL, "wireless_drive_terminal");
        dyeableTerminal(AEItems.WIRELESS_UNIVERSAL_TERMINAL, "wireless_universal_terminal");
        flatSingleLayer(AEItems.QUANTUM_BRIDGE_CARD, "item/quantum_bridge_card");
        flatSingleLayer(AEItems.MAGNET_CARD, "item/magnet_card");
        // Placeholders until the range cards get their own textures
        flatSingleLayer(AEItems.INFINITE_RANGE_CARD, "item/infinite_range_card");
        flatSingleLayer(AEItems.DIMENSIONAL_CARD, "item/dimensional_card");
        // Placeholders until the import and export cards get their own textures
        flatSingleLayer(AEItems.IMPORT_CARD, "item/import_card");
        flatSingleLayer(AEItems.EXPORT_CARD, "item/export_card");
        flatSingleLayer(AEItems.FEEDING_CARD, "item/feeding_card");
        registerHighTiers();
        registerResourceCells();
        registerChemicalCells();
        registerEmptyModel(AEItems.WRAPPED_GENERIC_STACK);
        registerEmptyModel(AEBlocks.CABLE_BUS.item());
        registerHandheld();
    }

    private void registerResourceCells() {
        for (var resource : ResourceType.values()) {
            for (var housing : ResourceCells.housings(resource)) {
                flatSingleLayer(housing, "item/" + housing.id().getPath());
            }
        }
        for (var cell : ResourceCells.CELLS) {
            var tier = cell.tier();
            if (!isHighTier(tier)) {
                storageCell(cell.cell(),
                        "item/%s_storage_cell_%s".formatted(cell.resource().id(), tier.idSuffix()));
            } else {
                highStorageCell(cell.cell(), ResourceCells.housing(cell.resource(), tier), tier);
            }
        }
        for (var portable : ResourceCells.PORTABLES) {
            portableCell(portable.cell(), portable.resource().id(), portable.tier());
        }
    }

    private void registerChemicalCells() {
        for (var housing : ChemicalCells.housings()) {
            flatSingleLayer(housing, "item/" + housing.id().getPath());
        }
        for (var entry : ChemicalCells.cells()) {
            var tier = entry.tier();
            for (var cell : List.of(entry.cell(), entry.typelessCell())) {
                if (!isHighTier(tier)) {
                    storageCell(cell, "item/chemical_storage_cell_" + tier.idSuffix());
                } else {
                    highStorageCell(cell, ChemicalCells.housing(tier), tier);
                }
            }
            portableCell(entry.portableCell(), "chemical", tier);
        }
    }

    private static boolean isHighTier(StorageTier tier) {
        return tier.index() > StorageTier.SIZE_256K.index();
    }

    private void highStorageCell(ItemDefinition<?> item, ItemDefinition<?> housing, StorageTier tier) {
        storageCell(item, "item/" + housing.id().getPath())
                .texture("layer2", "item/storage_cell_side_" + tier.idSuffix());
    }

    private void portableCell(ItemDefinition<?> item, String housing, StorageTier tier) {
        portableCellModel(item, "portable_cell_" + housing + "_housing" + (isHighTier(tier) ? "_" + tier.unit() : ""),
                tier.idSuffix());
    }

    private void registerHighTiers() {
        for (var housings : List.of(AEItems.ITEM_CELL_HOUSINGS, AEItems.FLUID_CELL_HOUSINGS)) {
            for (var housing : housings.values()) {
                flatSingleLayer(housing, "item/" + housing.id().getPath());
            }
        }
        for (var high : AEItems.HIGH_TIERS) {
            var tier = high.tier();
            flatSingleLayer(high.component(), "item/cell_component_" + tier.idSuffix());
            highStorageCell(high.itemCell(), AEItems.ITEM_CELL_HOUSINGS.get(tier.unit()), tier);
            typelessCell(high.typelessItemCell());
            highStorageCell(high.fluidCell(), AEItems.FLUID_CELL_HOUSINGS.get(tier.unit()), tier);
            typelessCell(high.typelessFluidCell());
            portableCell(high.portableItemCell(), "item", tier);
            portableCell(high.portableFluidCell(), "fluid", tier);
        }
        for (var item : List.of(AEItems.MILLION_PROCESSOR_PRESS, AEItems.BILLION_PROCESSOR_PRESS,
                AEItems.TRILLION_PROCESSOR_PRESS, AEItems.QUINTILLION_PROCESSOR_PRESS,
                AEItems.MILLION_PROCESSOR_PRINT, AEItems.BILLION_PROCESSOR_PRINT,
                AEItems.TRILLION_PROCESSOR_PRINT, AEItems.QUINTILLION_PROCESSOR_PRINT,
                AEItems.MILLION_PROCESSOR, AEItems.BILLION_PROCESSOR,
                AEItems.TRILLION_PROCESSOR, AEItems.QUINTILLION_PROCESSOR)) {
            flatSingleLayer(item, "item/" + item.id().getPath());
        }
    }

    private void typelessCell(ItemDefinition<?> item) {
        storageCell(item, "item/" + item.id().getPath());
    }

    private ItemModelBuilder storageCell(ItemDefinition<?> item, String background) {
        String id = item.id().getPath();
        return singleTexture(
                id,
                mcLoc("item/generated"),
                "layer0",
                makeId(background))
                .texture("layer1", "item/storage_cell_led");
    }

    private void portableCell(ItemDefinition<?> item, String housingType, String tier) {
        portableCellModel(item, "portable_cell_%s_housing".formatted(housingType), tier);
    }

    private void portableCellModel(ItemDefinition<?> item, String housing, String side) {
        String id = item.id().getPath();
        singleTexture(
                id,
                mcLoc("item/generated"),
                "layer0",
                makeId("item/" + housing))
                .texture("layer1", "item/portable_cell_led")
                .texture("layer2", "item/portable_cell_screen")
                .texture("layer3", "item/portable_cell_side_" + side);
    }

    private void registerHandheld() {
        handheld(AEItems.CERTUS_QUARTZ_AXE);
        handheld(AEItems.CERTUS_QUARTZ_HOE);
        handheld(AEItems.CERTUS_QUARTZ_SHOVEL);
        handheld(AEItems.CERTUS_QUARTZ_PICK);
        handheld(AEItems.CERTUS_QUARTZ_SWORD);
        handheld(AEItems.CERTUS_QUARTZ_WRENCH);
        handheld(AEItems.CERTUS_QUARTZ_KNIFE);
        handheld(AEItems.NETHER_QUARTZ_AXE);
        handheld(AEItems.NETHER_QUARTZ_HOE);
        handheld(AEItems.NETHER_QUARTZ_SHOVEL);
        handheld(AEItems.NETHER_QUARTZ_PICK);
        handheld(AEItems.NETHER_QUARTZ_SWORD);
        handheld(AEItems.NETHER_QUARTZ_WRENCH);
        handheld(AEItems.NETHER_QUARTZ_KNIFE);
        handheld(AEItems.FLUIX_AXE);
        handheld(AEItems.FLUIX_HOE);
        handheld(AEItems.FLUIX_SHOVEL);
        handheld(AEItems.FLUIX_PICK);
        handheld(AEItems.FLUIX_SWORD);
        handheld(AEItems.ENTROPY_MANIPULATOR);
        handheld(AEItems.CHARGED_STAFF);
    }

    private void handheld(ItemDefinition<?> item) {
        singleTexture(
                item.id().getPath(),
                ResourceLocation.parse("item/handheld"),
                "layer0",
                makeId("item/" + item.id().getPath()));
    }

    private void registerEmptyModel(ItemDefinition<?> item) {
        this.getBuilder(item.id().getPath());
    }

    /**
     * Note that color is applied to the textures in {@link appeng.init.client.InitItemColors}.
     */
    private void registerPaintballs() {
        for (AEColor value : AEColor.values()) {
            var id = AEItems.COLORED_PAINT_BALL.id(value);
            if (id != null) {
                flatSingleLayer(id, "item/paint_ball");
            }
        }

        for (AEColor value : AEColor.values()) {
            var id = AEItems.COLORED_LUMEN_PAINT_BALL.id(value);
            if (id != null) {
                flatSingleLayer(id, "item/paint_ball_shimmer");
            }
        }
    }

    /**
     * The second layer is only visible when the terminal is dyed, see {@link appeng.wireless.TerminalColor}.
     */
    private void dyeableTerminal(ItemDefinition<?> item, String texture) {
        flatSingleLayer(item, "item/" + texture).texture("layer1", makeId("item/terminal_dye/" + texture));
    }

    private ItemModelBuilder flatSingleLayer(ItemDefinition<?> item, String texture) {
        String id = item.id().getPath();
        return singleTexture(
                id,
                mcLoc("item/generated"),
                "layer0",
                makeId(texture));
    }

    private ItemModelBuilder flatSingleLayer(ResourceLocation id, String texture) {
        return singleTexture(
                id.getPath(),
                mcLoc("item/generated"),
                "layer0",
                makeId(texture));
    }

    private ItemModelBuilder builtInItemModel(String name) {
        var model = getBuilder("item/" + name);
        return model;
    }

    private static ResourceLocation makeId(String id) {
        return id.contains(":") ? ResourceLocation.parse(id) : AppEng.makeId(id);
    }
}
