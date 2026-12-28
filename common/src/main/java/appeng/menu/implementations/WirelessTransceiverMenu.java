package appeng.menu.implementations;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.networking.WirelessTransceiverBlockEntity;
import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.GuiSync;

/**
 * @see appeng.client.gui.implementations.WirelessTransceiverScreen
 */
public class WirelessTransceiverMenu extends AEBaseMenu {

    private static final String ACTION_SET_FREQUENCY = "setFrequency";
    private static final String ACTION_TOGGLE_MODE = "toggleMode";

    public static final MenuType<WirelessTransceiverMenu> TYPE = MenuTypeBuilder
            .create(WirelessTransceiverMenu::new, WirelessTransceiverBlockEntity.class)
            .build("wireless_transceiver");

    private final WirelessTransceiverBlockEntity transceiver;

    @GuiSync(1)
    public String frequency = "";
    @GuiSync(2)
    public boolean sender;
    @GuiSync(3)
    public WirelessTransceiverBlockEntity.Status status = WirelessTransceiverBlockEntity.Status.NO_FREQUENCY;
    @GuiSync(4)
    public int linkedReceivers;
    @GuiSync(5)
    public int usedChannels;

    public WirelessTransceiverMenu(int id, Inventory ip, WirelessTransceiverBlockEntity host) {
        super(TYPE, id, ip, host);
        this.transceiver = host;

        registerClientAction(ACTION_SET_FREQUENCY, String.class, this::setFrequency);
        registerClientAction(ACTION_TOGGLE_MODE, this::toggleMode);
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            this.frequency = transceiver.getFrequency();
            this.sender = transceiver.isSender();
            this.status = transceiver.getStatus();
            this.linkedReceivers = transceiver.getLinkedReceivers();
            this.usedChannels = transceiver.getUsedChannels();
        }
        super.broadcastChanges();
    }

    public void setFrequency(String value) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_FREQUENCY, value);
        } else if (transceiver.canConfigure(getPlayer())) {
            transceiver.configure(transceiver.isSender(), value == null ? "" : value);
        }
    }

    public void toggleMode() {
        if (isClientSide()) {
            sendClientAction(ACTION_TOGGLE_MODE);
        } else if (transceiver.canConfigure(getPlayer())) {
            transceiver.configure(!transceiver.isSender(), transceiver.getFrequency());
        }
    }
}
