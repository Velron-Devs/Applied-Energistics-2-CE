package appeng.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.function.Function;

import org.junit.jupiter.api.Test;

class CreativeTabOrderTest {
    private static List<String> sort(String... ids) {
        return CreativeTabOrder.sort(List.of(ids), Function.identity());
    }

    @Test
    void groupsCellsByKindVariantAndSize() {
        assertEquals(
                List.of("creative_storage_cell", "cell_component_1k", "cell_component_1m", "item_cell_housing",
                        "item_storage_cell_4k", "item_storage_cell_256k", "item_storage_cell_1m",
                        "typeless_item_storage_cell_1k", "portable_item_cell_1k", "fluid_cell_housing",
                        "fluid_storage_cell_1k", "mana_cell_housing", "mana_cell_housing_m", "mana_cell_housing_q",
                        "mana_storage_cell_1q", "portable_mana_cell_1k", "bulk_cell_component",
                        "bulk_item_cell", "infinity_water_cell", "infinity_red_sand_cell", "spatial_cell_component_2",
                        "spatial_storage_cell_2",
                        "spatial_storage_cell_16"),
                sort("portable_mana_cell_1k", "infinity_water_cell", "spatial_storage_cell_16",
                        "infinity_red_sand_cell", "bulk_item_cell", "item_storage_cell_1m",
                        "fluid_storage_cell_1k", "portable_item_cell_1k", "cell_component_1m",
                        "typeless_item_storage_cell_1k", "item_storage_cell_256k", "mana_storage_cell_1q",
                        "fluid_cell_housing", "spatial_storage_cell_2", "cell_component_1k", "item_storage_cell_4k",
                        "mana_cell_housing_q", "mana_cell_housing", "item_cell_housing", "creative_storage_cell",
                        "bulk_cell_component", "mana_cell_housing_m",
                        "spatial_cell_component_2"));
    }

    @Test
    void leavesOtherItemsWhereTheyWere() {
        assertEquals(
                List.of("controller", "item_storage_cell_1k", "item_storage_cell_4k", "energy_cell", "view_cell",
                        "cell_workbench", "dense_energy_cell"),
                sort("controller", "item_storage_cell_4k", "energy_cell", "view_cell", "item_storage_cell_1k",
                        "cell_workbench", "dense_energy_cell"));
    }
}
