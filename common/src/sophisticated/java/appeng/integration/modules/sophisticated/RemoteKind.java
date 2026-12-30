package appeng.integration.modules.sophisticated;

import java.util.Locale;

/**
 * The remote upgrades for Sophisticated Backpacks and Sophisticated Storage.
 */
public enum RemoteKind {
    TERMINAL(false, 0),
    CRAFTING(false, 0),
    DEPOSIT(false, 9),
    RESTOCK(false, 9),
    PICKUP(true, 9),
    MAGNET(false, 9),
    REFILL(true, 10),
    FEEDING(true, 9),
    ALCHEMY(true, 9),
    PUMP(false, 9),
    XP_PUMP(false, 0),
    SMELTING(false, 9);

    private final boolean backpackOnly;
    private final int filterSlots;

    RemoteKind(boolean backpackOnly, int filterSlots) {
        this.backpackOnly = backpackOnly;
        this.filterSlots = filterSlots;
    }

    public boolean backpackOnly() {
        return backpackOnly;
    }

    public int filterSlots() {
        return filterSlots;
    }

    /**
     * Whether the filter can be switched between allow and block list. Otherwise it lists what is wanted.
     */
    public boolean hasAllowToggle() {
        return this == DEPOSIT || this == PICKUP || this == MAGNET || this == FEEDING;
    }

    public boolean hasAutoOption() {
        return this == DEPOSIT || this == RESTOCK;
    }

    /**
     * Whether items are matched through the filter of Sophisticated, which offers matching by item, mod or tags.
     */
    public boolean hasMatchOptions() {
        return this == DEPOSIT || this == PICKUP || this == MAGNET || this == FEEDING || this == SMELTING;
    }

    /** Whether shift clicking a slot of the storage sends it to the network while the tab of the upgrade is open. */
    public boolean acceptsSentSlots() {
        return this == TERMINAL || this == CRAFTING || this == DEPOSIT;
    }

    public boolean hasSourceOption() {
        return this == PICKUP || this == MAGNET || this == REFILL || this == FEEDING || this == SMELTING
                || this == PUMP;
    }

    public int modes() {
        return switch (this) {
            case FEEDING -> 3;
            case SMELTING -> 4;
            default -> 0;
        };
    }

    public String itemId() {
        return "remote_" + name().toLowerCase(Locale.ROOT) + "_upgrade";
    }
}
