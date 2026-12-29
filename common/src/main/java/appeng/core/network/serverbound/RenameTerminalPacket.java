package appeng.core.network.serverbound;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;

import appeng.core.network.CustomAppEngPayload;
import appeng.core.network.ServerboundPacket;
import appeng.wireless.TerminalColor;
import appeng.wireless.WirelessActions;

/**
 * Renames the wireless terminal the player has open. An empty name gives it its own name back.
 */
public record RenameTerminalPacket(String name) implements ServerboundPacket {
    public static final StreamCodec<RegistryFriendlyByteBuf, RenameTerminalPacket> STREAM_CODEC = StreamCodec
            .ofMember(
                    RenameTerminalPacket::write,
                    RenameTerminalPacket::decode);

    public static final Type<RenameTerminalPacket> TYPE = CustomAppEngPayload.createType("rename_terminal");

    @Override
    public Type<RenameTerminalPacket> type() {
        return TYPE;
    }

    public static RenameTerminalPacket decode(RegistryFriendlyByteBuf data) {
        return new RenameTerminalPacket(data.readUtf(TerminalColor.MAX_NAME_LENGTH));
    }

    public void write(RegistryFriendlyByteBuf data) {
        data.writeUtf(name, TerminalColor.MAX_NAME_LENGTH);
    }

    @Override
    public void handleOnServer(ServerPlayer player) {
        var host = WirelessActions.getOpenTerminal(player);
        if (host != null) {
            TerminalColor.rename(host.getItemStack(), name);
        }
    }
}
