package appeng.resourcecells;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;

/**
 * FABRIC: Moves experience, which other mods keep as a fluid, in and out of tanks using the import and export bus.
 * <p>
 * There is deliberately no storage bus support: the tank is already visible to the storage bus as fluid storage, and
 * reporting it a second time would count its content twice.
 */
final class ExperienceConversion {
    private static final TagKey<Fluid> EXPERIENCE = TagKey.create(Registries.FLUID,
            ResourceLocation.fromNamespaceAndPath("c", "experience"));
    // 20mB of liquid experience per point is the common convention
    private static final long DROPLETS_PER_POINT = 20 * FluidConstants.BUCKET / 1000;

    private ExperienceConversion() {
    }

    static void register() {
        ResourcePortStrategy.register(ResourceType.XP, FluidStorage.SIDED, TankPort::new, false);
    }

    private record TankPort(Storage<FluidVariant> tank) implements ResourcePort {
        @Override
        public long getAmount() {
            long droplets = 0;
            for (var view : tank) {
                if (isExperience(view.getResource())) {
                    droplets += view.getAmount();
                }
            }
            return droplets / DROPLETS_PER_POINT;
        }

        @Override
        public boolean supportsExtraction() {
            return tank.supportsExtraction();
        }

        @Override
        public long insert(long amount, TransactionContext transaction) {
            // Prefer the fluid that is already in the block, then try every fluid representing experience
            for (var view : tank) {
                if (isExperience(view.getResource())) {
                    var inserted = move(view.getResource(), amount, true, transaction);
                    if (inserted > 0) {
                        return inserted;
                    }
                }
            }
            for (var fluid : BuiltInRegistries.FLUID.getTagOrEmpty(EXPERIENCE)) {
                if (fluid.value().defaultFluidState().isSource()) {
                    var inserted = move(FluidVariant.of(fluid.value()), amount, true, transaction);
                    if (inserted > 0) {
                        return inserted;
                    }
                }
            }
            return 0;
        }

        @Override
        public long extract(long amount, TransactionContext transaction) {
            for (var view : tank) {
                if (isExperience(view.getResource())) {
                    var extracted = move(view.getResource(), amount, false, transaction);
                    if (extracted > 0) {
                        return extracted;
                    }
                }
            }
            return 0;
        }

        /**
         * Only moves whole points.
         */
        private long move(FluidVariant fluid, long points, boolean insert, TransactionContext transaction) {
            long droplets = Math.min(points, Long.MAX_VALUE / DROPLETS_PER_POINT) * DROPLETS_PER_POINT;
            try (var simulation = Transaction.openNested(transaction)) {
                droplets = insert ? tank.insert(fluid, droplets, simulation)
                        : tank.extract(fluid, droplets, simulation);
            }
            droplets -= droplets % DROPLETS_PER_POINT;
            if (droplets <= 0) {
                return 0;
            }
            try (var nested = Transaction.openNested(transaction)) {
                var moved = insert ? tank.insert(fluid, droplets, nested) : tank.extract(fluid, droplets, nested);
                if (moved != droplets) {
                    return 0;
                }
                nested.commit();
            }
            return droplets / DROPLETS_PER_POINT;
        }

        private static boolean isExperience(FluidVariant fluid) {
            return !fluid.isBlank() && fluid.getFluid().is(EXPERIENCE);
        }
    }
}
