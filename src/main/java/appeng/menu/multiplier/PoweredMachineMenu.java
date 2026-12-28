/*
 * Ported from Crystal Multiplier (https://github.com/furina1013-love/crystal_multiplier).
 * MIT License, see META-INF/licenses/CrystalMultiplier.txt.
 */

package appeng.menu.multiplier;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.config.Settings;
import appeng.api.util.IConfigManager;
import appeng.blockentity.multiplier.PoweredMachineBlockEntity;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.UpgradeableMenu;

public abstract class PoweredMachineMenu<T extends PoweredMachineBlockEntity> extends UpgradeableMenu<T> {
    private static final String TOGGLE_MODE = "toggleStorageMode";

    @GuiSync(20)
    public int status;
    @GuiSync(21)
    public boolean pushesToSides;
    @GuiSync(22)
    public int powerDraw;

    protected PoweredMachineMenu(MenuType<?> type, int id, Inventory playerInventory, T host) {
        super(type, id, playerInventory, host);
        registerClientAction(TOGGLE_MODE, this::toggleStorageMode);
    }

    @Override
    protected void loadSettingsFromHost(IConfigManager cm) {
        pushesToSides = getHost().pushesToSides();
        setRedStoneMode(cm.getSetting(Settings.REDSTONE_CONTROLLED));
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            status = getHost().status();
            powerDraw = (int) Math.ceil(getHost().powerDraw());
        }
        super.broadcastChanges();
    }

    public void toggleStorageMode() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_MODE);
        } else {
            getHost().togglePushToSides();
        }
    }
}
