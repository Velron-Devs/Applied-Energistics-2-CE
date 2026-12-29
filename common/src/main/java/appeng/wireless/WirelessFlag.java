package appeng.wireless;

import net.minecraft.world.item.ItemStack;

import appeng.api.ids.AEComponents;

/**
 * Boolean settings of a wireless terminal. The item component only stores which flags differ from their default.
 */
public enum WirelessFlag {
    PICK_BLOCK(true),
    CRAFT_IF_MISSING(false),
    RESTOCK(false),
    MAGNET(false),
    PICKUP_TO_ME(false),
    /** Whitelist (true) or blacklist (false). */
    MAGNET_PICKUP_ALLOW(false),
    MAGNET_INSERT_ALLOW(false),
    IMPORT(true),
    EXPORT(true),
    FEEDING(true);

    private final boolean defaultValue;

    WirelessFlag(boolean defaultValue) {
        this.defaultValue = defaultValue;
    }

    public boolean get(ItemStack stack) {
        int toggled = stack.getOrDefault(AEComponents.WIRELESS_FLAGS, 0);
        return defaultValue ^ ((toggled & (1 << ordinal())) != 0);
    }

    public void set(ItemStack stack, boolean value) {
        int toggled = stack.getOrDefault(AEComponents.WIRELESS_FLAGS, 0);
        if (value != defaultValue) {
            toggled |= 1 << ordinal();
        } else {
            toggled &= ~(1 << ordinal());
        }
        stack.set(AEComponents.WIRELESS_FLAGS, toggled);
    }
}
