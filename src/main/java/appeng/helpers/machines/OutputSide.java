package appeng.helpers.machines;

import net.minecraft.core.Direction;

/** Stable relative-side bits shared by saved settings, menu data and buttons. */
public enum OutputSide {
    FRONT, BACK, LEFT, RIGHT, TOP, BOTTOM;

    public static final int ALL_SIDES = 0x3f;

    public int mask() {
        return 1 << ordinal();
    }

    public int buttonId() {
        return ordinal() + 1;
    }

    /** Left and right as seen by a player looking at the front face. */
    public Direction worldDirection(Direction front) {
        return switch (this) {
            case FRONT -> front;
            case BACK -> front.getOpposite();
            case LEFT -> front.getClockWise();
            case RIGHT -> front.getCounterClockWise();
            case TOP -> Direction.UP;
            case BOTTOM -> Direction.DOWN;
        };
    }

    public static OutputSide fromButtonId(int buttonId) {
        for (OutputSide side : values()) {
            if (side.buttonId() == buttonId) {
                return side;
            }
        }
        return null;
    }
}
