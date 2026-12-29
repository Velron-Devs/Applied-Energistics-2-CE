package appeng.menu.machines;

import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.machines.ExportingMachineBlockEntity;
import appeng.helpers.OutputSides;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.interfaces.IOutputSidesMenu;

public abstract class ExportingMachineMenu<T extends ExportingMachineBlockEntity> extends UpgradeableMenu<T>
        implements IOutputSidesMenu {
    private static final String TOGGLE_EXPORT = "machineToggleExport";
    private static final String TOGGLE_SIDE = "machineToggleSide";
    private static final String CLEAR_SIDES = "machineClearSides";

    @GuiSync(20)
    public boolean autoExport;
    @GuiSync(21)
    public int outputSideMask;
    @GuiSync(22)
    public int progress;
    @GuiSync(23)
    public int duration = 1;
    @GuiSync(24)
    public long energy;
    @GuiSync(25)
    public boolean online;

    protected ExportingMachineMenu(MenuType<?> type, int id, Inventory playerInventory, T host) {
        super(type, id, playerInventory, host);
        registerClientAction(TOGGLE_EXPORT, this::toggleExport);
        registerClientAction(TOGGLE_SIDE, Integer.class, this::toggleSide);
        registerClientAction(CLEAR_SIDES, this::clearSides);
    }

    public void toggleExport() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_EXPORT);
        } else {
            getHost().setAutoExport(!getHost().isAutoExport());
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

    public long getMaxEnergy() {
        return (long) getHost().getInternalMaxPower();
    }

    protected abstract int getMachineProgress();

    protected abstract int getMachineDuration();

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            autoExport = getHost().isAutoExport();
            outputSideMask = getHost().getOutputSides().getMask();
            progress = getMachineProgress();
            duration = getMachineDuration();
            energy = (long) getHost().getInternalCurrentPower();
            online = getHost().isOnline();
        }
        super.broadcastChanges();
    }
}
