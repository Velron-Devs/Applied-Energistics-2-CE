package appeng.integration.modules.sophisticated.client;

import net.minecraft.network.chat.Component;
import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeSettingsTab;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Position;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicControl;

import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;

abstract class RemoteTabBase extends UpgradeSettingsTab<RemoteUpgradeContainer> {
    protected RemoteTabBase(RemoteUpgradeContainer container, Position position, StorageScreenBase<?> screen,
            Component label, Component tooltip) {
        super(container, position, screen, label, tooltip);
    }

    /** Tag matching makes the control grow and shrink. */
    protected void followSize(FilterLogicControl<?, ?> control) {
        control.setDimensionsChangedHandler(this::refreshOpenTabDimension);
    }
}
