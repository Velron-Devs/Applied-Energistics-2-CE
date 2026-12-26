package appeng.util;

/**
 * Math on longs that clamps instead of overflowing. Used for storage byte math, since the largest storage tiers exceed
 * the range of a long.
 */
public final class SaturatingMath {
    private SaturatingMath() {
    }

    public static long add(long a, long b) {
        long r = a + b;
        // Overflow only if both operands have the same sign and the result does not
        if (((a ^ r) & (b ^ r)) < 0) {
            return a < 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        return r;
    }

    /**
     * Both operands have to be non-negative.
     */
    public static long multiply(long a, long b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        return a > Long.MAX_VALUE / b ? Long.MAX_VALUE : a * b;
    }

    public static int toInt(long a) {
        return (int) Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, a));
    }
}
