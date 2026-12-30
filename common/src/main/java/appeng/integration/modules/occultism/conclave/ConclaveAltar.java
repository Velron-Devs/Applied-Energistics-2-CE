package appeng.integration.modules.occultism.conclave;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;

import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.OccultismText;

/**
 * What has to be around the throne: a square floor below, and columns with a candle on top.
 */
public enum ConclaveAltar {
    LESSER(2, 2),
    GREATER(3, 3);

    private final int radius;
    private final int columnHeight;
    private final List<BlockPos> columns = new ArrayList<>();

    ConclaveAltar(int radius, int columnHeight) {
        this.radius = radius;
        this.columnHeight = columnHeight;
        // In the corners, and for kings also in the middle of each side
        var step = radius == 2 ? 2 * radius : radius;
        for (var x = -radius; x <= radius; x += step) {
            for (var z = -radius; z <= radius; z += step) {
                if (x != 0 || z != 0) {
                    columns.add(new BlockPos(x, 0, z));
                }
            }
        }
    }

    public static ConclaveAltar of(Demon demon) {
        return demon.getRank().isKing() ? GREATER : LESSER;
    }

    public int getRadius() {
        return radius;
    }

    public int getColumnHeight() {
        return columnHeight;
    }

    /** Relative to the throne. */
    public List<BlockPos> getColumns() {
        return columns;
    }

    /**
     * @return What is missing, or null. What is not loaded counts as there.
     */
    @Nullable
    public Component findProblem(Level level, BlockPos throne) {
        var missing = 0;
        for (var pos : BlockPos.betweenClosed(throne.offset(-radius, -1, -radius),
                throne.offset(radius, -1, radius))) {
            if (level.isLoaded(pos) && !level.getBlockState(pos).is(OccultismContent.CONCLAVE_STONE.block())) {
                missing++;
            }
        }
        if (missing > 0) {
            var side = 2 * radius + 1;
            return OccultismText.ConclaveProblemFloor.text(side, side, missing);
        }
        for (var column : columns) {
            var base = throne.offset(column);
            if (level.isLoaded(base) && !isColumn(level, base)) {
                missing++;
            }
        }
        return missing == 0 ? null
                : OccultismText.ConclaveProblemColumns.text(missing, columns.size(), columnHeight);
    }

    private boolean isColumn(Level level, BlockPos base) {
        for (var y = 0; y < columnHeight; y++) {
            if (!level.getBlockState(base.above(y)).is(OccultismContent.CONCLAVE_PILLAR.block())) {
                return false;
            }
        }
        return level.getBlockState(base.above(columnHeight)).is(BlockTags.CANDLES);
    }
}
