package appeng.helpers;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

import net.minecraft.core.Direction;

/**
 * The sides that a machine outputs to, all of them by default.
 */
public final class OutputSides implements Iterable<Direction> {
    private final Set<Direction> sides = EnumSet.allOf(Direction.class);
    private final Runnable onChange;

    public OutputSides(Runnable onChange) {
        this.onChange = onChange;
    }

    public void toggle(Direction side) {
        if (!sides.remove(side)) {
            sides.add(side);
        }
        onChange.run();
    }

    public void clear() {
        sides.clear();
        onChange.run();
    }

    @Override
    public Iterator<Direction> iterator() {
        return sides.iterator();
    }

    public boolean isEmpty() {
        return sides.isEmpty();
    }

    public int getMask() {
        var mask = 0;
        for (var side : sides) {
            mask |= 1 << side.ordinal();
        }
        return mask;
    }

    /** For loading, does not notify. */
    public void setMask(int mask) {
        sides.clear();
        for (var side : Direction.values()) {
            if (isEnabled(mask, side)) {
                sides.add(side);
            }
        }
    }

    public static boolean isEnabled(int mask, Direction side) {
        return (mask & 1 << side.ordinal()) != 0;
    }
}
