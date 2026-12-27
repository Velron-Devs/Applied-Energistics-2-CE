package appeng.platform.network;

import org.jetbrains.annotations.Nullable;

import io.netty.buffer.ByteBuf;

import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class PacketDistributor {
    public static void sendToServer(CustomPacketPayload payload) {
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
    }

    public static void sendToPlayersNear(ServerLevel level, @Nullable ServerPlayer excluded, double x, double y,
            double z, double radius, CustomPacketPayload payload) {
    }

    public static RegistryFriendlyByteBuf createBuffer(ByteBuf buffer, RegistryAccess registryAccess) {
        throw new AssertionError();
    }
}
