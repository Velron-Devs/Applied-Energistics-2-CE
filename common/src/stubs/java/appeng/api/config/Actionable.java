package appeng.api.config;

public enum Actionable {
    MODULATE, SIMULATE;

    public static Actionable ofSimulate(boolean simulate) {
        throw new AssertionError();
    }

    public boolean isSimulate() {
        throw new AssertionError();
    }
}
