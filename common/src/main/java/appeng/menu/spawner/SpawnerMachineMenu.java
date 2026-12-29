package appeng.menu.spawner;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.spawner.SpawnerMachineBlockEntity;
import appeng.helpers.OutputSides;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.interfaces.IOutputSidesMenu;

public abstract class SpawnerMachineMenu<T extends SpawnerMachineBlockEntity> extends UpgradeableMenu<T>
        implements IOutputSidesMenu {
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

    @Override
    public void toggleSide(int side) {
        if (isClientSide()) {
            sendClientAction(TOGGLE_SIDE, side);
        } else {
            getHost().getOutputSides().toggle(Direction.from3DDataValue(side));
        }
    }

    @Override
    public void clearSides() {
        if (isClientSide()) {
            sendClientAction(CLEAR_SIDES);
        } else {
            getHost().getOutputSides().clear();
        }
    }

    @Override
    public boolean isSideEnabled(Direction side) {
        return OutputSides.isEnabled(outputSideMask, side);
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            exportToNetwork = getHost().isExportToNetwork();
            outputSideMask = getHost().getOutputSides().getMask();
        }
        super.broadcastChanges();
    }
}
