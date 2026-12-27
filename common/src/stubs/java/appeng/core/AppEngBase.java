package appeng.core;

import java.util.Collection;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import appeng.api.parts.CableRenderMode;
import appeng.core.network.ClientboundPacket;

public abstract class AppEngBase implements AppEng {
    static AppEngBase INSTANCE;

    public Collection<ServerPlayer> getPlayers() {
        throw new AssertionError();
    }

    public void sendToAllNearExcept(Player p, double x, double y, double z, double dist, Level level,
            ClientboundPacket packet) {
    }

    public void setPartInteractionPlayer(Player player) {
    }

    public CableRenderMode getCableRenderMode() {
        throw new AssertionError();
    }

    @Nullable
    public MinecraftServer getCurrentServer() {
        throw new AssertionError();
    }

}
