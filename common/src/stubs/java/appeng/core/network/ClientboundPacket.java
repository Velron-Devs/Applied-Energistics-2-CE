package appeng.core.network;

import net.minecraft.world.entity.player.Player;

public interface ClientboundPacket extends CustomAppEngPayload {
    default void handleOnClient(Player player) {
    }
}
