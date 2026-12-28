package appeng.menu.spawner;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.spawner.SpawnerMachineBlockEntity;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.UpgradeableMenu;

public abstract class SpawnerMachineMenu<T extends SpawnerMachineBlockEntity> extends UpgradeableMenu<T> {
    private static final String TOGGLE_EXPORT = "spawnerToggleExport";
    private static final String TOGGLE_SIDE = "spawnerToggleSide";
    private static final String CLEAR_SIDES = "spawnerClearSides";

    @GuiSync(20)
    public int status;
    @GuiSync(21)
    public boolean exportToNetwork = true;
    @GuiSync(22)
    public int outputSideMask;

    protected SpawnerMachineMenu(MenuType<?> type, int id, Inventory playerInventory, T host) {
        super(type, id, playerInventory, host);
        registerClientAction(TOGGLE_EXPORT, this::toggleExport);
        registerClientAction(TOGGLE_SIDE, Integer.class, this::toggleSide);
        registerClientAction(CLEAR_SIDES, this::clearSides);
    }

    public void toggleExport() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_EXPORT);
        } else {
            getHost().toggleExportToNetwork();
        }
    }

    public void toggleSide(int side) {
        if (isClientSide()) {
            sendClientAction(TOGGLE_SIDE, side);
        } else {
            getHost().toggleOutputSide(Direction.from3DDataValue(side));
        }
    }

    public void clearSides() {
        if (isClientSide()) {
            sendClientAction(CLEAR_SIDES);
        } else {
            getHost().clearOutputSides();
        }
    }

    public boolean isSideEnabled(Direction side) {
        return (outputSideMask & 1 << side.ordinal()) != 0;
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            exportToNetwork = getHost().isExportToNetwork();
            var mask = 0;
            for (var side : getHost().getOutputSides()) {
                mask |= 1 << side.ordinal();
            }
            outputSideMask = mask;
        }
        super.broadcastChanges();
    }
}
