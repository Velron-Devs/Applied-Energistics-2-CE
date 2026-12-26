/*
 * Wireless terminal features based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.wireless;

/**
 * The terminal types that can be combined into a universal wireless terminal.
 */
public enum WirelessTerminalKind {
    CRAFTING,
    PATTERN_ENCODING,
    PATTERN_ACCESS,
    FILTER,
    DRIVE;

    public static final int ALL_MASK = (1 << values().length) - 1;

    public int bit() {
        return 1 << ordinal();
    }
}
