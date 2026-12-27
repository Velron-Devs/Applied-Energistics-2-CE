package appeng.server.testplots;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;

import appeng.server.testworld.Plot;

public final class TestPlots {
    public static List<ResourceLocation> getPlotIds() {
        throw new AssertionError();
    }

    public static List<Plot> createPlots() {
        throw new AssertionError();
    }

    @Nullable
    public static Plot getById(ResourceLocation name) {
        throw new AssertionError();
    }

}
