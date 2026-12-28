package appeng.client.gui.implementations;

import org.lwjgl.glfw.GLFW;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.blockentity.networking.WirelessTransceiverBlockEntity;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.AE2Button;
import appeng.client.gui.widgets.AETextField;
import appeng.core.localization.GuiText;
import appeng.menu.implementations.WirelessTransceiverMenu;

public class WirelessTransceiverScreen extends AEBaseScreen<WirelessTransceiverMenu> {

    private final AETextField frequency;
    private final AE2Button mode;
    private String syncedFrequency = "";

    public WirelessTransceiverScreen(WirelessTransceiverMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);

        this.frequency = widgets.addTextField("frequency");
        this.frequency.setMaxLength(WirelessTransceiverBlockEntity.MAX_FREQUENCY_LENGTH);
        widgets.addButton("apply", GuiText.TransceiverApply.text(), this::apply);
        this.mode = widgets.addButton("mode", Component.empty(), menu::toggleMode);
    }

    @Override
    protected void init() {
        super.init();
        setInitialFocus(this.frequency);
    }

    private void apply() {
        menu.setFrequency(frequency.getValue());
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (frequency.isFocused() && (keyCode == GLFW.GLFW_KEY_ENTER || keyCode == GLFW.GLFW_KEY_KP_ENTER)) {
            apply();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        // Only overwrite what the player typed when the value on the server changes
        if (!syncedFrequency.equals(menu.frequency)) {
            syncedFrequency = menu.frequency;
            frequency.setValue(syncedFrequency);
        }

        mode.setMessage((menu.sender ? GuiText.TransceiverSender : GuiText.TransceiverReceiver).text());

        var status = switch (menu.status) {
            case NO_FREQUENCY -> GuiText.TransceiverNoFrequency.text();
            case NO_SENDER -> GuiText.TransceiverNoSender.text();
            case DUPLICATE_SENDER -> GuiText.TransceiverDuplicateSender.text();
            case OTHER_DIMENSION -> GuiText.TransceiverOtherDimension.text();
            case NO_RECEIVERS -> GuiText.TransceiverNoReceivers.text();
            case LINKED -> menu.sender ? GuiText.TransceiverReceivers.text(menu.linkedReceivers)
                    : GuiText.TransceiverLinked.text();
        };
        setTextContent("status", status);
        setTextContent("channels", GuiText.TransceiverChannels.text(menu.usedChannels));
    }
}
