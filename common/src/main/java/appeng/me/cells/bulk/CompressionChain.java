package appeng.me.cells.bulk;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;

/**
 * The forms that an item can be compressed into, from the smallest to the largest, such as nugget, ingot and block.
 */
public final class CompressionChain {
    static final CompressionChain EMPTY = new CompressionChain(List.of());

    /**
     * More than this is not shown to the network, to keep sums over many cells from overflowing.
     */
    static final long STACK_LIMIT = 1L << 42;

    private final List<Variant> variants;
    /**
     * The step from each variant to the next one, up and down.
     */
    private final List<DecompressionPattern> compressing = new ArrayList<>();
    private final List<DecompressionPattern> decompressing = new ArrayList<>();

    /**
     * @param count How many of the previous variant make one of this one, 1 for the smallest.
     */
    public record Variant(AEItemKey item, int count) {
    }

    CompressionChain(List<Variant> variants) {
        this.variants = List.copyOf(variants);
        for (int i = 0; i < variants.size() - 1; i++) {
            var larger = variants.get(i + 1);
            var smallerStack = new GenericStack(variants.get(i).item(), larger.count());
            var largerStack = new GenericStack(larger.item(), 1);
            compressing.add(new DecompressionPattern(smallerStack, largerStack));
            decompressing.add(new DecompressionPattern(largerStack, smallerStack));
        }
    }

    static long clamp(BigInteger value, long limit) {
        return value.min(BigInteger.valueOf(limit)).longValue();
    }

    public boolean isEmpty() {
        return variants.isEmpty();
    }

    public int size() {
        return variants.size();
    }

    public AEItemKey getItem(int index) {
        return variants.get(index).item();
    }

    public boolean contains(AEItemKey item) {
        for (var variant : variants) {
            if (variant.item().equals(item)) {
                return true;
            }
        }
        return false;
    }

    /**
     * @return How many of the smallest variant one of the given item is worth.
     */
    BigInteger getUnitFactor(@Nullable AEItemKey item) {
        var factor = BigInteger.ONE;
        for (var variant : variants) {
            factor = factor.multiply(BigInteger.valueOf(variant.count()));
            if (variant.item().equals(item)) {
                return factor;
            }
        }
        return BigInteger.ONE;
    }

    /**
     * The patterns that make any variant out of the one that the cell keeps its content in.
     */
    List<IPatternDetails> getPatterns(int cutoff) {
        var result = new ArrayList<IPatternDetails>();
        if (!isEmpty()) {
            result.addAll(decompressing.subList(0, cutoff));
            result.addAll(compressing.subList(cutoff, compressing.size()));
        }
        return result;
    }

    /**
     * Splits the units into as many of the cutoff variant as possible, with the rest in the smaller ones.
     */
    Map<AEItemKey, Long> split(BigInteger units, int cutoff) {
        var stacks = new LinkedHashMap<AEItemKey, Long>();
        for (int i = 0; i < cutoff; i++) {
            var parts = units.divideAndRemainder(BigInteger.valueOf(variants.get(i + 1).count()));
            stacks.put(variants.get(i).item(), parts[1].longValue());
            units = parts[0];
        }
        stacks.put(variants.get(cutoff).item(), clamp(units, STACK_LIMIT));
        return stacks;
    }

    @Override
    public String toString() {
        return variants.toString();
    }
}
