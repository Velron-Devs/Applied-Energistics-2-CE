package appeng.resourcecells.compat;

/**
 * Our own mana receivers, which can tell how much mana they really moved.
 */
public interface ExactManaReceiver {
    int insert(int amount, boolean simulate);

    int extract(int amount, boolean simulate);
}
