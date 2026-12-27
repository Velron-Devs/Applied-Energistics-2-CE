package appeng.api.config;

public enum Actionable {
    MODULATE, SIMULATE;

    public boolean isSimulate() {
        throw new AssertionError();
    }
}
