package appeng.core.network.color;

import io.netty.buffer.ByteBuf;

import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import appeng.core.AppEng;

/**
 * Turns the rainbow mode of the open wireless terminal on or off.
 */
public record ToggleRainbowPayload() implements CustomPacketPayload {
    public static final Type<ToggleRainbowPayload> TYPE = new Type<>(AppEng.makeId("toggle_terminal_rainbow"));
    public static final StreamCodec<ByteBuf, ToggleRainbowPayload> STREAM_CODEC = StreamCodec
            .unit(new ToggleRainbowPayload());

    @Override
    public Type<ToggleRainbowPayload> type() {
        return TYPE;
    }
}
