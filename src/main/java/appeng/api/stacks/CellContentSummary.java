package appeng.api.stacks;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * What a client needs to know about a cell whose content is stored in the world save.
 *
 * @param count Total amount stored.
 * @param types Number of distinct types stored.
 * @param top   The stacks with the highest amounts, for the tooltip.
 */
public record CellContentSummary(long count, int types, List<GenericStack> top) {

    public static final Codec<CellContentSummary> CODEC = RecordCodecBuilder.create(builder -> builder.group(
            Codec.LONG.fieldOf("count").forGetter(CellContentSummary::count),
            Codec.INT.fieldOf("types").forGetter(CellContentSummary::types),
            GenericStack.FAULT_TOLERANT_LIST_CODEC.fieldOf("top").forGetter(CellContentSummary::top))
            .apply(builder, CellContentSummary::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, CellContentSummary> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_LONG, CellContentSummary::count,
            ByteBufCodecs.VAR_INT, CellContentSummary::types,
            GenericStack.STREAM_CODEC.apply(ByteBufCodecs.list()), CellContentSummary::top,
            CellContentSummary::new);
}
