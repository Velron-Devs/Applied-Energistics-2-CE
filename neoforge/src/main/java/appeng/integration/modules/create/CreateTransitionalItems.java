package appeng.integration.modules.create;

import net.minecraft.world.item.Item;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.data.loading.DatagenModLoader;

import appeng.core.AppEng;
import appeng.core.definitions.AEItems;

/**
 * The unfinished items of the Create sequenced assembly recipes, ported from Create: AE2 recipes by kousuke1902 (MIT).
 * They only exist while Create is installed and are not listed in the creative tabs.
 */
public final class CreateTransitionalItems {
    private CreateTransitionalItems() {
    }

    public static void init() {
        // Data generation needs them to write their names
        if (!DatagenModLoader.isRunningDataGen() && !ModList.get().isLoaded("create")) {
            return;
        }

        item("Incomplete Calculation Processor", "incomplete_calculation_processor");
        item("Incomplete Engineering Processor", "incomplete_engineering_processor");
        item("Incomplete Logic Processor", "incomplete_logic_processor");
        item("Incomplete Basic Card", "incomplete_basic_card");
        item("Incomplete Advanced Card", "incomplete_advanced_card");
        item("Incomplete 1k ME Storage Component", "incomplete_cell_component_1k");
        item("Incomplete 4k ME Storage Component", "incomplete_cell_component_4k");
        item("Incomplete 16k ME Storage Component", "incomplete_cell_component_16k");
        item("Incomplete 64k ME Storage Component", "incomplete_cell_component_64k");
        item("Incomplete 256k ME Storage Component", "incomplete_cell_component_256k");
        item("Incomplete 2³ Spatial Component", "incomplete_spatial_cell_component_2");
        item("Incomplete 16³ Spatial Component", "incomplete_spatial_cell_component_16");
        item("Incomplete 128³ Spatial Component", "incomplete_spatial_cell_component_128");
        item("Incomplete ME Item Cell Housing", "incomplete_item_cell_housing");
        item("Incomplete ME Fluid Cell Housing", "incomplete_fluid_cell_housing");
        item("Incomplete Blank Pattern", "incomplete_blank_pattern");
    }

    private static void item(String englishName, String id) {
        AEItems.item(englishName, AppEng.makeId(id), Item::new, null);
    }
}
