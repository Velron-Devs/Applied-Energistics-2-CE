package appeng.me.cells.bulk;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetailsDecoder;
import appeng.api.ids.AEComponents;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;

/**
 * Turns one variant of a {@link CompressionChain} into the next, which the {@link DecompressionService} does itself.
 */
public final class DecompressionPattern implements IPatternDetails {
    private final AEItemKey definition;
    private final GenericStack from;
    private final GenericStack to;

    DecompressionPattern(GenericStack from, GenericStack to) {
        this.from = from;
        this.to = to;
        var stack = AEItems.COMPRESSION_CARD.stack();
        stack.set(AEComponents.ENCODED_DECOMPRESSION_PATTERN, new Encoded(from, to));
        this.definition = AEItemKey.of(stack);
    }

    @Override
    public AEItemKey getDefinition() {
        return definition;
    }

    @Override
    public IInput[] getInputs() {
        return new IInput[] { new Input(from) };
    }

    @Override
    public List<GenericStack> getOutputs() {
        return List.of(to);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DecompressionPattern pattern && pattern.definition.equals(definition);
    }

    @Override
    public int hashCode() {
        return definition.hashCode();
    }

    private record Input(GenericStack stack) implements IInput {
        @Override
        public GenericStack[] getPossibleInputs() {
            return new GenericStack[] { new GenericStack(stack.what(), 1) };
        }

        @Override
        public long getMultiplier() {
            return stack.amount();
        }

        @Override
        public boolean isValid(AEKey input, Level level) {
            return input.equals(stack.what());
        }

        @Nullable
        @Override
        public AEKey getRemainingKey(AEKey template) {
            return null;
        }
    }

    /**
     * Lets a crafting job that uses these patterns go on after the world was loaded again.
     */
    public record Encoded(GenericStack from, GenericStack to) {
        public static final Codec<Encoded> CODEC = RecordCodecBuilder.create(builder -> builder.group(
                GenericStack.CODEC.fieldOf("from").forGetter(Encoded::from),
                GenericStack.CODEC.fieldOf("to").forGetter(Encoded::to))
                .apply(builder, Encoded::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Encoded> STREAM_CODEC = StreamCodec.composite(
                GenericStack.STREAM_CODEC, Encoded::from,
                GenericStack.STREAM_CODEC, Encoded::to,
                Encoded::new);
    }

    public static final class Decoder implements IPatternDetailsDecoder {
        @Override
        public boolean isEncodedPattern(ItemStack stack) {
            return stack.has(AEComponents.ENCODED_DECOMPRESSION_PATTERN);
        }

        @Nullable
        @Override
        public IPatternDetails decodePattern(AEItemKey what, Level level) {
            var encoded = what == null ? null : what.get(AEComponents.ENCODED_DECOMPRESSION_PATTERN);
            return encoded == null ? null : new DecompressionPattern(encoded.from(), encoded.to());
        }
    }
}
