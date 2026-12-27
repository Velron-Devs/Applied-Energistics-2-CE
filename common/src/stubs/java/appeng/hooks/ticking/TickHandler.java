package appeng.hooks.ticking;

import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;

import appeng.crafting.CraftingCalculation;
import appeng.me.Grid;
import appeng.util.ILevelRunnable;

public class TickHandler {
    public static TickHandler instance() {
        throw new AssertionError();
    }

    public void addCallable(LevelAccessor level, Runnable c) {
    }

    public void addCallable(LevelAccessor level, ILevelRunnable c) {
    }

    public <T extends BlockEntity> void addInit(T blockEntity, Consumer<? super T> initFunction) {
    }

    public void addNetwork(Grid grid) {
    }

    public void removeNetwork(Grid grid) {
    }

    public Set<Grid> getGridList() {
        throw new AssertionError();
    }

    public void registerCraftingSimulation(Level level, CraftingCalculation craftingCalculation) {
    }

    public long getCurrentTick() {
        throw new AssertionError();
    }

    public List<Component> getBlockEntityReport() {
        throw new AssertionError();
    }
}
