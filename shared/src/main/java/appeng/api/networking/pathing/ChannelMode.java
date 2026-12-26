package appeng.api.networking.pathing;

/**
 * Defines how AE2's channel capacities work.
 */
public enum ChannelMode {
    /**
     * Cables carry infinite channels, effectively disabling pathfinding and channel requirements.
     */
    INFINITE(Integer.MAX_VALUE, 0),
    /**
     * Default channel capacity per cable.
     */
    DEFAULT(8, 1),
    /**
     * Double capacity per cable.
     */
    X2(16, 2),
    /**
     * Triple capacity per cable.
     */
    X3(24, 3),
    /**
     * Quadruple capacity per cable.
     */
    X4(32, 4),
    X5(40, 5),
    X6(48, 6),
    X7(56, 7),
    X8(64, 8),
    X9(72, 9),
    X10(80, 10),
    X11(88, 11),
    X12(96, 12),
    X13(104, 13),
    X14(112, 14),
    X15(120, 15),
    X16(128, 16),
    X17(136, 17),
    X18(144, 18),
    X19(152, 19),
    X20(160, 20);

    private final int adHocNetworkChannels;

    private final int cableCapacityFactor;

    ChannelMode(int adHocNetworkChannels, int cableCapacityFactor) {
        this.adHocNetworkChannels = adHocNetworkChannels;
        this.cableCapacityFactor = cableCapacityFactor;
    }

    /**
     * @return The maximum number of channels supported by ad-hoc networks.
     */
    public int getAdHocNetworkChannels() {
        return adHocNetworkChannels;
    }

    /**
     * @return Multiplier for the default capacity of cables.
     */
    public int getCableCapacityFactor() {
        return cableCapacityFactor;
    }
}
