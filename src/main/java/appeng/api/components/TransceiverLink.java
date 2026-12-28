package appeng.api.components;

import java.util.UUID;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import io.netty.buffer.ByteBuf;

/**
 * The frequency of a wireless transceiver. Frequencies are private to their owner.
 */
public record TransceiverLink(UUID owner, String frequency) {
    public static final Codec<TransceiverLink> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            UUIDUtil.CODEC.fieldOf("owner").forGetter(TransceiverLink::owner),
            Codec.STRING.fieldOf("frequency").forGetter(TransceiverLink::frequency))
            .apply(instance, TransceiverLink::new));

    public static final StreamCodec<ByteBuf, TransceiverLink> STREAM_CODEC = StreamCodec.composite(
            UUIDUtil.STREAM_CODEC, TransceiverLink::owner,
            ByteBufCodecs.STRING_UTF8, TransceiverLink::frequency,
            TransceiverLink::new);
}
