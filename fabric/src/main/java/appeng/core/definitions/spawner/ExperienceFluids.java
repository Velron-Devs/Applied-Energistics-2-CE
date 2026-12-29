package appeng.core.definitions.spawner;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

import appeng.block.spawner.ExperienceFluid;
import appeng.core.AppEng;
import appeng.platform.registries.DeferredHolder;
import appeng.platform.registries.DeferredRegister;

/**
 * Liquid experience. NeoForge needs a fluid type for it, Fabric does not.
 */
public final class ExperienceFluids {
    public static final DeferredRegister<Fluid> DR = DeferredRegister.create(Registries.FLUID, AppEng.MOD_ID);

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE = DR.register("experience",
            ExperienceFluid.Source::new);
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING = DR.register("experience_flowing",
            ExperienceFluid.Flowing::new);

    private ExperienceFluids() {
    }
}
