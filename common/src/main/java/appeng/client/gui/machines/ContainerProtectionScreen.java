package appeng.client.gui.machines;

import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.AETextField;
import appeng.core.localization.MachinesText;
import appeng.helpers.machines.ContainerProtection;
import appeng.menu.machines.ContainerProtectionMenu;

public class ContainerProtectionScreen extends AEBaseScreen<ContainerProtectionMenu> {
    private static final int TEXT_COLOR = 0xffffff;
    private static final int ERROR_COLOR = 0xff5555;

    private final AETextField threshold;
    private final AE2Button protect;
    private final AE2Button collect;
    /** What the text field was last filled from, or what was sent from it. */
    private long shown = -1;

    public ContainerProtectionScreen(ContainerProtectionMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);

        threshold = widgets.addTextField("threshold");
        threshold.setMaxLength(24);
        threshold.setTooltip(Tooltip.create(MachinesText.ProtectionThresholdHint.text()));
        threshold.setResponder(this::onThresholdChanged);
        protect = widgets.addButton("protect", Component.empty(), menu::toggleProtect);
        protect.setTooltip(Tooltip.create(MachinesText.ProtectionProtectHint.text()));
        collect = widgets.addButton("collect", Component.empty(), menu::toggleCollect);
        collect.setTooltip(Tooltip.create(MachinesText.ProtectionCollectHint.text()));
    }

    private void onThresholdChanged(String text) {
        var value = ContainerProtection.parse(text);
        threshold.setTextColor(value < 0 ? ERROR_COLOR : TEXT_COLOR);
        if (value >= 0 && value != shown && shown >= 0 && menu.owner) {
            shown = value;
            menu.setThreshold(value);
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        // Not while it is being edited: "1k" would turn into "1000"
        if (menu.threshold >= 0 && (shown < 0 || shown != menu.threshold && !threshold.isFocused())) {
            shown = menu.threshold;
            threshold.setValue(Long.toString(shown));
        }
        threshold.setEditable(menu.owner);
        protect.active = menu.owner;
        collect.active = menu.owner;
        protect.setMessage(MachinesText.ProtectionProtect.text(onOff(menu.protecting)));
        collect.setMessage(MachinesText.ProtectionCollect.text(onOff(menu.collecting)));

        MachinesText status;
        if (!menu.owner) {
            status = MachinesText.ProtectionNotOwner;
        } else if (!menu.powered) {
            status = MachinesText.Offline;
        } else {
            status = MachinesText.ProtectionActive;
        }
        setTextContent("status", status.text());
    }

    private static Component onOff(boolean on) {
        return (on ? MachinesText.ProtectionOn : MachinesText.ProtectionOff).text();
    }
}
