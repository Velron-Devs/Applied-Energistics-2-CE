package appeng.core.network.color;

import io.netty.buffer.ByteBuf;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import appeng.core.AppEng;

/**
 * New name for the open wireless terminal, an empty one removes it.
 */
public record RenameTerminalPayload(String name) implements CustomPacketPayload {
    public static final Type<RenameTerminalPayload> TYPE = new Type<>(AppEng.makeId("rename_terminal"));
    public static final StreamCodec<ByteBuf, RenameTerminalPayload> STREAM_CODEC = ByteBufCodecs.STRING_UTF8
            .map(RenameTerminalPayload::new, RenameTerminalPayload::name);

    @Override
    public Type<RenameTerminalPayload> type() {
        return TYPE;
    }
}
