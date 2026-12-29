package appeng.core.network.serverbound;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;

import appeng.core.network.CustomAppEngPayload;
import appeng.core.network.ServerboundPacket;
import appeng.wireless.WirelessActions;

/**
 * Player actions of the wireless terminals, see {@link WirelessActions}.
 */
public record WirelessTerminalActionPacket(Action action, int arg, int value) implements ServerboundPacket {
    public enum Action {
        /** arg is the flag, value is 0 or 1 */
        SET_FLAG,
        /** arg is the terminal to switch to, or -1 to cycle, value is 1 to cycle backwards */
        SWITCH_TERMINAL,
        OPEN_MAGNET_FILTER,
        OPEN_IMPORT_CARD,
        OPEN_EXPORT_CARD,
        OPEN_TRASH,
        /** value is 0 or 1 */
        SET_RAINBOW
    }

    public static final StreamCodec<RegistryFriendlyByteBuf, WirelessTerminalActionPacket> STREAM_CODEC = StreamCodec
            .ofMember(
                    WirelessTerminalActionPacket::write,
                    WirelessTerminalActionPacket::decode);

    public static final Type<WirelessTerminalActionPacket> TYPE = CustomAppEngPayload
            .createType("wireless_terminal_action");

    public WirelessTerminalActionPacket(Action action) {
        this(action, 0, 0);
    }

    @Override
    public Type<WirelessTerminalActionPacket> type() {
        return TYPE;
    }

    public static WirelessTerminalActionPacket decode(RegistryFriendlyByteBuf data) {
        return new WirelessTerminalActionPacket(data.readEnum(Action.class), data.readVarInt(), data.readInt());
    }

    public void write(RegistryFriendlyByteBuf data) {
        data.writeEnum(action);
        data.writeVarInt(arg);
        data.writeInt(value);
    }

    @Override
    public void handleOnServer(ServerPlayer player) {
        WirelessActions.handle(player, this);
    }
}
