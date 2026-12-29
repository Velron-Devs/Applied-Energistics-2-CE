package appeng.menu.interfaces;

import net.minecraft.core.Direction;

/**
 * A menu of a machine whose output sides can be chosen.
 */
public interface IOutputSidesMenu {
    boolean isSideEnabled(Direction side);

    /**
     * @param side {@link Direction#get3DDataValue()}
     */
    void toggleSide(int side);

    void clearSides();
}
