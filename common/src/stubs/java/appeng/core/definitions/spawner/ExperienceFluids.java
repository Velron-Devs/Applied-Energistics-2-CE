package appeng.core.definitions.spawner;

import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

import appeng.platform.registries.DeferredHolder;

public final class ExperienceFluids {
    public static DeferredHolder<Fluid, FlowingFluid> SOURCE;
    public static DeferredHolder<Fluid, FlowingFluid> FLOWING;
}
