package appeng.helpers;

/** A provider or interface which can move the results of its machine back into the network. */
public interface AutoReturnHost {
    boolean isAutoReturn();

    void toggleAutoReturn();
}
