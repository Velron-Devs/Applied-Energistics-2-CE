/*
 * Based on the terminal settings screen of AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import java.util.EnumMap;

import org.lwjgl.glfw.GLFW;

import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.core.component.DataComponents;

import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.TabButton;
import appeng.core.localization.GuiText;
import appeng.core.network.serverbound.RenameTerminalPacket;
import appeng.core.network.serverbound.WirelessTerminalActionPacket;
import appeng.helpers.WirelessTerminalMenuHost;
import appeng.menu.AEBaseMenu;
import appeng.platform.network.PacketDistributor;
import appeng.wireless.TerminalColor;
import appeng.wireless.WirelessFlag;

public class WirelessSettingsScreen<C extends AEBaseMenu> extends AESubScreen<C, AEBaseScreen<C>> {

    private final AETextField name;
    private final AECheckbox rainbow;

    public WirelessSettingsScreen(AEBaseScreen<C> parent, WirelessTerminalMenuHost<?> host) {
        super(parent, "/screens/wireless/settings.json");

        widgets.add("back",
                new TabButton(Icon.BACK, host.getMainMenuIcon().getHoverName(), btn -> returnToParent()));

        var checkboxes = new EnumMap<WirelessFlag, AECheckbox>(WirelessFlag.class);
        addFlag(checkboxes, WirelessFlag.PICK_BLOCK, GuiText.WirelessPickBlock);
        addFlag(checkboxes, WirelessFlag.CRAFT_IF_MISSING, GuiText.WirelessCraftIfMissing);
        addFlag(checkboxes, WirelessFlag.RESTOCK, GuiText.WirelessRestock);
        addFlag(checkboxes, WirelessFlag.MAGNET, GuiText.WirelessMagnet);
        addFlag(checkboxes, WirelessFlag.PICKUP_TO_ME, GuiText.WirelessPickupToNetwork);
        addFlag(checkboxes, WirelessFlag.IMPORT, GuiText.WirelessImportEnabled);
        addFlag(checkboxes, WirelessFlag.EXPORT, GuiText.WirelessExportEnabled);
        addFlag(checkboxes, WirelessFlag.FEEDING, GuiText.WirelessFeedingEnabled);
        var stack = host.getItemStack();
        checkboxes.forEach((flag, checkbox) -> checkbox.setSelected(flag.get(stack)));

        widgets.addButton("magnet_filter", GuiText.WirelessMagnetFilter.text(),
                () -> WirelessTerminalControls.send(WirelessTerminalActionPacket.Action.OPEN_MAGNET_FILTER, 0, 0));

        name = widgets.addTextField("name");
        name.setMaxLength(TerminalColor.MAX_NAME_LENGTH);
        name.setPlaceholder(GuiText.WirelessTerminalName.text());
        var customName = stack.get(DataComponents.CUSTOM_NAME);
        name.setValue(customName == null ? "" : customName.getString());
        widgets.addButton("rename", GuiText.WirelessTerminalRename.text(), this::rename);

        rainbow = widgets.addCheckbox("rainbow", GuiText.WirelessTerminalRainbow.text(), this::toggleRainbow);
        rainbow.setSelected(TerminalColor.isRainbow(stack));
        rainbow.active = TerminalColor.hasAllDyes(stack);
        rainbow.setTooltip(Tooltip.create(GuiText.WirelessTerminalRainbowHint.text()));

        setTextContent(TEXT_ID_DIALOG_TITLE, GuiText.WirelessSettings.text());
    }

    private void rename() {
        PacketDistributor.sendToServer(new RenameTerminalPacket(name.getValue()));
    }

    private void toggleRainbow() {
        WirelessTerminalControls.send(WirelessTerminalActionPacket.Action.SET_RAINBOW, 0,
                rainbow.isSelected() ? 1 : 0);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (name.isFocused() && (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER)) {
            rename();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void addFlag(EnumMap<WirelessFlag, AECheckbox> checkboxes, WirelessFlag flag, GuiText text) {
        checkboxes.put(flag, widgets.addCheckbox(flag.name(), text.text(), () -> WirelessTerminalControls.send(
                WirelessTerminalActionPacket.Action.SET_FLAG, flag.ordinal(),
                checkboxes.get(flag).isSelected() ? 1 : 0)));
    }
}
