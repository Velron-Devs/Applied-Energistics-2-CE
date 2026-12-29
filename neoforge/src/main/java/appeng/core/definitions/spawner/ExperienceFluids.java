package appeng.core.definitions.spawner;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import appeng.block.spawner.ExperienceFluid;
import appeng.core.AppEng;
import appeng.core.localization.SpawnerText;

/**
 * Liquid experience. NeoForge needs a fluid type for it, Fabric does not.
 */
public final class ExperienceFluids {
    private static final DeferredRegister<FluidType> TYPES = DeferredRegister
            .create(NeoForgeRegistries.Keys.FLUID_TYPES, AppEng.MOD_ID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, AppEng.MOD_ID);

    private static final DeferredHolder<FluidType, FluidType> TYPE = TYPES.register("experience",
            () -> new FluidType(FluidType.Properties.create()
                    .descriptionId(SpawnerText.ExperienceFluidBlock.getTranslationKey())
                    .canHydrate(false)));

    public static final DeferredHolder<Fluid, FlowingFluid> SOURCE = FLUIDS.register("experience",
            () -> new ExperienceFluid.Source() {
                @Override
                public FluidType getFluidType() {
                    return TYPE.get();
                }
            });
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING = FLUIDS.register("experience_flowing",
            () -> new ExperienceFluid.Flowing() {
                @Override
                public FluidType getFluidType() {
                    return TYPE.get();
                }
            });

    private ExperienceFluids() {
    }

    public static void register(IEventBus modEventBus) {
        TYPES.register(modEventBus);
        FLUIDS.register(modEventBus);
    }

    /**
     * Client code, in its own class to keep it away from dedicated servers.
     */
    public static final class Client {
        private Client() {
        }

        /** The vanilla water textures, tinted green. */
        public static void register(RegisterClientExtensionsEvent event) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return ResourceLocation.withDefaultNamespace("block/water_still");
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return ResourceLocation.withDefaultNamespace("block/water_flow");
                }

                @Override
                public int getTintColor() {
                    return 0xFF000000 | ExperienceFluid.COLOR;
                }
            }, TYPE);
        }
    }
}
