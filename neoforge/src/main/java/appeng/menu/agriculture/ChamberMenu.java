package appeng.menu.agriculture;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.util.IConfigManager;
import appeng.blockentity.agriculture.ChamberBlockEntity;
import appeng.blockentity.agriculture.CropChamberBlockEntity;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.slot.AppEngSlot;

public abstract class ChamberMenu<T extends ChamberBlockEntity> extends UpgradeableMenu<T> {
    private static final String TOGGLE_MODE = "toggleStorageMode";
    private static final String SET_SIDES = "setOutputSides";

    @GuiSync(20)
    public int status;
    @GuiSync(21)
    public int water;
    @GuiSync(22)
    public boolean pushesToSides;
    @GuiSync(23)
    public int outputSides;

    private int statusDelay;

    protected ChamberMenu(MenuType<?> type, int id, Inventory playerInventory, T host) {
        super(type, id, playerInventory, host);
        registerClientAction(TOGGLE_MODE, this::toggleStorageMode);
        registerClientAction(SET_SIDES, Integer.class, this::setOutputSides);
    }

    @Override
    protected void setupInventorySlots() {
        addSlot(new AppEngSlot(getHost().template(), 0), SlotSemantics.STORAGE);
    }

    @Override
    protected void loadSettingsFromHost(IConfigManager cm) {
        pushesToSides = getHost().pushesToSides();
        outputSides = getHost().outputSideMask();
    }

    @Override
    public void broadcastChanges() {
        // Finding the products can mean creating entities, so not on every tick
        if (isServerSide() && statusDelay-- <= 0) {
            statusDelay = 10;
            status = getHost().status();
            if (getHost() instanceof CropChamberBlockEntity crop) {
                water = crop.storedWater();
            }
        }
        super.broadcastChanges();
    }

    public void toggleStorageMode() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_MODE);
        } else {
            getHost().setPushesToSides(!getHost().pushesToSides());
        }
    }

    /** One bit per direction, by its 3D data value. */
    public void setOutputSides(int mask) {
        if (isClientSide()) {
            outputSides = mask;
            sendClientAction(SET_SIDES, mask);
        } else {
            getHost().setOutputSideMask(mask);
        }
    }
}
