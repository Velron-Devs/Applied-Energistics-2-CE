package appeng.block.crafting;

import net.minecraft.resources.ResourceLocation;

/**
 * A crafting table or compressor of another mod that has a molecular assembler version.
 */
public enum CraftingAssemblerType {
    SCULK_TABLE("avaritia", "sculk_crafting_table", "sculk_table", 1, "Sculk Table"),
    NETHER_TABLE("avaritia", "nether_crafting_table", "nether_table", 2, "Nether Table"),
    END_TABLE("avaritia", "end_crafting_table", "end_table", 3, "End Table"),
    EXTREME_TABLE("avaritia", "extreme_crafting_table", "extreme_table", 4, "Extreme Table"),
    NEUTRON_COMPRESSOR("avaritia", "neutron_compressor", "neutron_compressor", 0, "Neutron Compressor"),
    BASIC_TABLE("extendedcrafting", "basic_table", "basic_table", 1, "Basic Table"),
    ADVANCED_TABLE("extendedcrafting", "advanced_table", "advanced_table", 2, "Advanced Table"),
    ELITE_TABLE("extendedcrafting", "elite_table", "elite_table", 3, "Elite Table"),
    ULTIMATE_TABLE("extendedcrafting", "ultimate_table", "ultimate_table", 4, "Ultimate Table"),
    ENDER_CRAFTER("extendedcrafting", "ender_crafter", "ender_crafter", 0, "Ender Crafter"),
    FLUX_CRAFTER("extendedcrafting", "flux_crafter", "flux_crafter", 0, "Flux Crafter"),
    COMPRESSOR("extendedcrafting", "compressor", "quantum_compressor", 0, "Quantum Compressor"),
    COMBINATION("extendedcrafting", "crafting_core", "combination_crafter", 0, "Combination Crafter");

    private final String modId;
    private final String original;
    private final String path;
    private final int tableTier;
    private final String english;

    CraftingAssemblerType(String modId, String original, String path, int tableTier, String english) {
        this.modId = modId;
        this.original = original;
        this.path = path;
        this.tableTier = tableTier;
        this.english = english;
    }

    public String modId() {
        return modId;
    }

    /** The block of the other mod this one stands in for. */
    public ResourceLocation original() {
        return ResourceLocation.fromNamespaceAndPath(modId, original);
    }

    public String id() {
        return "assembler_" + path;
    }

    /** 1 to 4 for the tables (grid of 3, 5, 7 or 9); 0 otherwise. */
    public int tableTier() {
        return tableTier;
    }

    /** Side length of the grid of a table. */
    public int gridSize() {
        return tableTier * 2 + 1;
    }

    /** The compressor of Extended Crafting needs a catalyst that is not consumed. */
    public boolean hasCatalyst() {
        return this == COMPRESSOR;
    }

    public String englishName() {
        return english + " Molecular Assembler";
    }
}
