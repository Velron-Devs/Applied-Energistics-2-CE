package appeng.client;

import net.minecraft.client.KeyMapping;

import appeng.core.network.ServerboundPacket;
import appeng.core.network.serverbound.HotkeyPacket;
import appeng.platform.network.PacketDistributor;

public record Hotkey(String name, KeyMapping mapping) {
    public void check() {
        while (mapping().consumeClick()) {
            ServerboundPacket message = new HotkeyPacket(this);
            PacketDistributor.sendToServer(message);
        }
    }
}
