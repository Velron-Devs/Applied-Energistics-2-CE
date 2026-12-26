package appeng.server.testplots;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public class KitOutPlayerEvent extends PlayerEvent {
    public KitOutPlayerEvent(ServerPlayer player) {
        super(player);
    }

    public static void fire(ServerPlayer player) {
        NeoForge.EVENT_BUS.post(new KitOutPlayerEvent(player));
    }

    public ServerPlayer getPlayer() {
        return (ServerPlayer) getEntity();
    }
}
