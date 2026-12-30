package appeng.integration.modules.sophisticated.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeSettingsTab;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Position;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicControl;

import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;

abstract class RemoteTabBase extends UpgradeSettingsTab<RemoteUpgradeContainer> {
    /** The version for Fabric cannot draw a tab wider than 128 pixels, and 26 of them are the icon and the border. */
    private static final int MAX_LABEL_WIDTH = 102;

    protected RemoteTabBase(RemoteUpgradeContainer container, Position position, StorageScreenBase<?> screen,
            Component label, Component tooltip) {
        super(container, position, screen, shorten(label), tooltip);
    }

    private static Component shorten(Component label) {
        var font = Minecraft.getInstance().font;
        if (font.width(label) <= MAX_LABEL_WIDTH) {
            return label;
        }
        int width = MAX_LABEL_WIDTH - font.width(CommonComponents.ELLIPSIS);
        return Component.literal(font.substrByWidth(label, width).getString().stripTrailing())
                .append(CommonComponents.ELLIPSIS);
    }

    /** In the version for Fabric the control always has the same size. */
    protected void followSize(FilterLogicControl<?, ?> control) {
    }
}
