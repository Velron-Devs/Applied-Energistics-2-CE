package appeng.block.connector;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The storage mods that have their own ME connector. A connector only exists while its mod is installed.
 */
public enum ConnectorType {
    /** Works like Tom's own inventory connector: any inventory, linked through other inventories and trims. */
    TOMS_STORAGE("toms_storage", "me_toms_storage_connector", "ME Tom's Storage Connector", "Tom's Storage",
            "inventory_connector", true),
    SOPHISTICATED_STORAGE("sophisticatedstorage", "me_sophisticated_storage_connector",
            "ME Sophisticated Storage Connector", "Sophisticated Storage", "controller", false),
    SOPHISTICATED_BACKPACKS("sophisticatedbackpacks", "me_sophisticated_backpack_connector",
            "ME Sophisticated Backpack Connector", "Sophisticated Backpacks", "backpack", false),
    FUNCTIONAL_STORAGE("functionalstorage", "me_functional_storage_connector", "ME Functional Storage Connector",
            "Functional Storage", "storage_controller", false);

    private final String modId;
    private final String id;
    private final String englishName;
    private final String modName;
    private final String ingredient;
    private final boolean anyInventory;

    ConnectorType(String modId, String id, String englishName, String modName, String ingredient,
            boolean anyInventory) {
        this.modId = modId;
        this.id = id;
        this.englishName = englishName;
        this.modName = modName;
        this.ingredient = ingredient;
        this.anyInventory = anyInventory;
    }

    public String modId() {
        return modId;
    }

    public String id() {
        return id;
    }

    public String englishName() {
        return englishName;
    }

    public String modName() {
        return modName;
    }

    /** Path of the item of {@link #modId()} used in the recipe. */
    public String ingredient() {
        return ingredient;
    }

    /** If this connector uses (or passes through) the given block on its own, without a trim tag. */
    public boolean accepts(BlockState state) {
        return anyInventory || isOwnBlock(state);
    }

    /** Blocks of the storage mod itself connect even without an inventory of their own. */
    public boolean passesThrough(BlockState state) {
        return !anyInventory && isOwnBlock(state);
    }

    private boolean isOwnBlock(BlockState state) {
        return BuiltInRegistries.BLOCK.getKey(state.getBlock()).getNamespace().equals(modId);
    }
}
