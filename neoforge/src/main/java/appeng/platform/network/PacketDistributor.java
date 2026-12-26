package appeng.platform.network;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * Sends packets the same way on every loader. On NeoForge, it only passes them on to NeoForge's own class of that name.
 */
public final class PacketDistributor {
    private PacketDistributor() {
    }

    /**
     * Client only.
     */
    public static void sendToServer(CustomPacketPayload payload) {
        net.neoforged.neoforge.network.PacketDistributor.sendToServer(payload);
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(player, payload);
    }

    public static void sendToPlayersNear(ServerLevel level, @Nullable ServerPlayer excluded, double x, double y,
            double z, double radius, CustomPacketPayload payload) {
        net.neoforged.neoforge.network.PacketDistributor.sendToPlayersNear(level, excluded, x, y, z, radius, payload);
    }
}
