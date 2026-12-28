package appeng.parts.networking;

/**
 * Upgraded versions of the dense and smart cables. The capacities are the ones of {@code ChannelMode.DEFAULT}.
 */
public enum CableTier {
    NONE("", 0, 0),
    SUPER("super", 100, 16),
    HYPER("hyper", 180, 32),
    ULTRA("ultra", 400, 64);

    private final String id;
    private final int denseChannels;
    private final int smartChannels;

    CableTier(String id, int denseChannels, int smartChannels) {
        this.id = id;
        this.denseChannels = denseChannels;
        this.smartChannels = smartChannels;
    }

    /**
     * @return Prefix used in registry ids and texture folders.
     */
    public String id() {
        return id;
    }

    public int denseChannels() {
        return denseChannels;
    }

    public int smartChannels() {
        return smartChannels;
    }
}
