package appeng.server.testworld;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInfo;
import net.minecraft.world.level.ItemLike;

import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.parts.AEBasePart;

public class PlotTestHelper extends GameTestHelper {
    public PlotTestHelper(BlockPos plotTranslation, GameTestInfo gameTestInfo) {
        super(gameTestInfo);
    }

    public BlockPos absolutePos(BlockPos pos) {
        throw new AssertionError();
    }

    public BlockPos relativePos(BlockPos pos) {
        throw new AssertionError();
    }

    public <T extends AEBasePart> T getPart(BlockPos pos, @Nullable Direction side, Class<T> partClass) {
        throw new AssertionError();
    }

    @NotNull
    public IGridNode getGridNode(BlockPos pos) {
        throw new AssertionError();
    }

    @NotNull
    public IGrid getGrid(BlockPos pos) {
        throw new AssertionError();
    }

    public void assertGridOnline(BlockPos pos) {
    }

    public void checkAllInitialized() {
    }

    public void assertContainsNot(MEStorage storage, AEKey key) {
    }

    public void assertNetworkContains(BlockPos gridPos, ItemLike item) {
    }

    public void assertEquals(BlockPos ref, Object expected, Object actual) {
    }

    public void check(boolean test, String errorMessage) throws GameTestAssertException {
    }

    public void check(boolean test, String errorMessage, BlockPos pos) throws GameTestAssertException {
    }

    public KeyCounter countContainerContentAt(BlockPos pos) {
        throw new AssertionError();
    }

}
