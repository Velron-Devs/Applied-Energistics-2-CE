package appeng.resourcecells;

import java.util.Set;
import java.util.function.Predicate;

import com.google.common.primitives.Ints;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.me.storage.ExternalStorageFacade;
import appeng.parts.automation.HandlerStrategy;
import appeng.parts.automation.StackWorldBehaviors;
import appeng.parts.automation.StorageExportStrategy;
import appeng.parts.automation.StorageImportStrategy;

/**
 * Moves a resource that exists in the world as a fluid (experience, Neo Vitae's blood) in and out of tanks using the
 * import and export bus.
 * <p>
 * There is deliberately no storage bus support: the tank is already visible to the storage bus as fluid storage, and
 * reporting it a second time would count its content twice.
 */
public final class FluidResourceStrategy extends HandlerStrategy<IFluidHandler, FluidStack> {
    private static final TagKey<Fluid> EXPERIENCE = TagKey.create(Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("c", "experience"));
    private static final ResourceLocation ESSENTIA_VITAE = ResourceLocation.fromNamespaceAndPath("neovitae",
            "essentia_vitae_source");
    private static final ResourceLocation ESSENTIA_VITAE_ALT = ResourceLocation.fromNamespaceAndPath("neovitae",
            "essentia_vitae");

    private final SimpleKey key;
    private final Predicate<FluidStack> accepts;
    private final int millibucketsPerUnit;

    private FluidResourceStrategy(ResourceType resource, Predicate<FluidStack> accepts, int millibucketsPerUnit) {
        super(resource.keyType());
        this.key = resource.key();
        this.accepts = accepts;
        this.millibucketsPerUnit = millibucketsPerUnit;
    }

    static void registerExperience() {
        // 20mB of liquid experience per point is the common convention
        register(ResourceType.XP, new FluidResourceStrategy(ResourceType.XP, stack -> stack.is(EXPERIENCE), 20));
    }

    static void registerBlood() {
        register(ResourceType.BLOOD, new FluidResourceStrategy(ResourceType.BLOOD, stack -> {
            var id = BuiltInRegistries.FLUID.getKey(stack.getFluid());
            return id.equals(ESSENTIA_VITAE) || id.equals(ESSENTIA_VITAE_ALT);
        }, 1));
    }

    private static void register(ResourceType resource, FluidResourceStrategy strategy) {
        var type = resource.keyType();
        StackWorldBehaviors.registerImportStrategy(type, (level, pos, side) -> new StorageImportStrategy<>(
                Capabilities.FluidHandler.BLOCK, strategy, level, pos, side));
        StackWorldBehaviors.registerExportStrategy(type, (level, pos, side) -> new StorageExportStrategy<>(
                Capabilities.FluidHandler.BLOCK, strategy, level, pos, side));
    }

    @Override
    public ExternalStorageFacade getFacade(IFluidHandler handler) {
        return new Facade(handler);
    }

    @Nullable
    @Override
    public FluidStack getStack(AEKey what, long amount) {
        return null;
    }

    @Override
    public long insert(IFluidHandler handler, AEKey what, long amount, Actionable mode) {
        return new Facade(handler).insert(what, amount, mode, null);
    }

    private class Facade extends ExternalStorageFacade {
        private final IFluidHandler handler;

        Facade(IFluidHandler handler) {
            this.handler = handler;
        }

        @Override
        public int getSlots() {
            return handler.getTanks();
        }

        @Nullable
        @Override
        public GenericStack getStackInSlot(int slot) {
            var fluid = handler.getFluidInTank(slot);
            if (fluid.isEmpty() || !accepts.test(fluid) || fluid.getAmount() < millibucketsPerUnit) {
                return null;
            }
            return new GenericStack(key, fluid.getAmount() / millibucketsPerUnit);
        }

        @Override
        public AEKeyType getKeyType() {
            return key.getType();
        }

        @Override
        protected int insertExternal(AEKey what, int amount, Actionable mode) {
            if (what != key || amount <= 0) {
                return 0;
            }

            var millibuckets = toMillibuckets(amount);

            // Prefer the fluid that is already in the block, then try every fluid representing this resource
            for (int i = 0; i < handler.getTanks(); i++) {
                var present = handler.getFluidInTank(i);
                if (!present.isEmpty() && accepts.test(present)) {
                    var filled = fill(present.copyWithAmount(millibuckets), mode);
                    if (filled > 0) {
                        return filled;
                    }
                }
            }
            for (Holder<Fluid> holder : BuiltInRegistries.FLUID.holders().toList()) {
                var fluid = holder.value();
                if (!fluid.defaultFluidState().isSource()) {
                    continue;
                }
                var stack = new FluidStack(holder, millibuckets);
                if (accepts.test(stack)) {
                    var filled = fill(stack, mode);
                    if (filled > 0) {
                        return filled;
                    }
                }
            }
            return 0;
        }

        /**
         * Only fills whole units.
         */
        private int fill(FluidStack stack, Actionable mode) {
            var accepted = handler.fill(stack, IFluidHandler.FluidAction.SIMULATE);
            accepted -= accepted % millibucketsPerUnit;
            if (accepted <= 0) {
                return 0;
            }
            if (mode == Actionable.MODULATE) {
                accepted = handler.fill(stack.copyWithAmount(accepted), IFluidHandler.FluidAction.EXECUTE);
            }
            return accepted / millibucketsPerUnit;
        }

        @Override
        protected int extractExternal(AEKey what, int amount, Actionable mode) {
            if (what != key || amount <= 0) {
                return 0;
            }

            var remaining = toMillibuckets(amount);
            var total = 0;
            for (int i = 0; i < handler.getTanks() && remaining > 0; i++) {
                var present = handler.getFluidInTank(i);
                if (present.isEmpty() || !accepts.test(present)) {
                    continue;
                }

                var available = handler.drain(present.copyWithAmount(Math.min(remaining, present.getAmount())),
                        IFluidHandler.FluidAction.SIMULATE).getAmount();
                available -= available % millibucketsPerUnit;
                if (available <= 0) {
                    continue;
                }
                if (mode == Actionable.MODULATE) {
                    available = handler.drain(present.copyWithAmount(available), IFluidHandler.FluidAction.EXECUTE)
                            .getAmount();
                }
                total += available;
                remaining -= available;

                // Several tank indices may view the same content, don't count it twice while simulating
                if (mode == Actionable.SIMULATE) {
                    break;
                }
            }
            return total / millibucketsPerUnit;
        }

        private int toMillibuckets(int amount) {
            var max = Integer.MAX_VALUE - Integer.MAX_VALUE % millibucketsPerUnit;
            return Math.min(max, Ints.saturatedCast((long) amount * millibucketsPerUnit));
        }

        @Override
        public boolean containsAnyFuzzy(Set<AEKey> keys) {
            if (!keys.contains(key)) {
                return false;
            }
            for (int i = 0; i < handler.getTanks(); i++) {
                if (getStackInSlot(i) != null) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public void getAvailableStacks(KeyCounter out) {
            for (int i = 0; i < handler.getTanks(); i++) {
                var stack = getStackInSlot(i);
                if (stack != null) {
                    out.add(stack.what(), stack.amount());
                }
            }
        }
    }
}
