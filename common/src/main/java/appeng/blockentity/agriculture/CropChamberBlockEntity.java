package appeng.blockentity.agriculture;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluids;

import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.MEStorage;
import appeng.core.definitions.agriculture.AgricultureModule;
import appeng.helpers.agriculture.Templates;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.menu.agriculture.CropChamberMenu;

/**
 * Harvests a fully grown crop without ever placing it in the world.
 */
public class CropChamberBlockEntity extends ChamberBlockEntity {
    private static final int WATER_COST = AEFluidKey.AMOUNT_BUCKET;

    /** Input only, used before the water of the network. */
    private final GenericStackInv water = new WaterTank();

    public CropChamberBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public GenericStackInv waterTank() {
        return water;
    }

    public int storedWater() {
        return (int) water.getAmount(0);
    }

    @Override
    public MenuType<?> menuType() {
        return CropChamberMenu.TYPE;
    }

    @Override
    public boolean isValidTemplate(ItemStack stack) {
        return Templates.isSeedLike(stack);
    }

    @Override
    protected ItemStack amplifierCard() {
        return AgricultureModule.amplificationCard().stack();
    }

    @Override
    protected boolean hasIngredients(@Nullable MEStorage network, IActionSource source) {
        long missing = WATER_COST - storedWater();
        return missing <= 0 || network != null
                && network.extract(AEFluidKey.of(Fluids.WATER), missing, Actionable.SIMULATE, source) >= missing;
    }

    @Override
    protected void consumeIngredients(@Nullable MEStorage network, IActionSource source) {
        int fromTank = Math.min(storedWater(), WATER_COST);
        if (fromTank < WATER_COST && network != null) {
            network.extract(AEFluidKey.of(Fluids.WATER), WATER_COST - fromTank, Actionable.MODULATE, source);
        }
        if (fromTank > 0) {
            setWater(storedWater() - fromTank);
        }
    }

    @Override
    protected List<GenericStack> products(ServerLevel level, ItemStack seed) {
        var result = new ArrayList<GenericStack>();
        if (seed.is(Items.CHORUS_FLOWER)) {
            add(result, new ItemStack(Items.CHORUS_FLOWER));
            add(result, new ItemStack(Items.CHORUS_FRUIT));
        } else if (Templates.isFlower(seed)) {
            add(result, seed.copyWithCount(3));
        } else if (Templates.cropBlock(seed) instanceof Block crop) {
            var grown = crop.defaultBlockState();
            for (var property : grown.getProperties()) {
                if (property instanceof IntegerProperty age && property.getName().equals("age")) {
                    grown = grown.setValue(age, Collections.max(age.getPossibleValues()));
                }
            }
            // Only a context for the drops. Mystical Agriculture reads the block below this position to decide the
            // chance of a second essence
            Block.getDrops(grown, level, worldPosition, null).forEach(drop -> add(result, drop));
        }
        return result;
    }

    private static void add(List<GenericStack> result, ItemStack stack) {
        var generic = GenericStack.fromItemStack(stack);
        if (generic != null) {
            result.add(generic);
        }
    }

    @Override
    public void saveAdditional(CompoundTag data, HolderLookup.Provider registries) {
        super.saveAdditional(data, registries);
        water.writeToChildTag(data, "water", registries);
    }

    @Override
    public void loadTag(CompoundTag data, HolderLookup.Provider registries) {
        super.loadTag(data, registries);
        if (data.contains("Fluid")) {
            // Saved by 21.1.0, in millibuckets
            setWater(data.getCompound("Fluid").getLong("amount") * AEFluidKey.AMOUNT_BUCKET / 1000);
        } else {
            water.readFromChildTag(data, "water", registries);
        }
    }

    private void setWater(long amount) {
        water.setStack(0, amount <= 0 ? null : new GenericStack(AEFluidKey.of(Fluids.WATER), amount));
    }

    private class WaterTank extends GenericStackInv {
        WaterTank() {
            super(Set.of(AEKeyType.fluids()), CropChamberBlockEntity.this::saveChanges, Mode.STORAGE, 1);
            setFilter((slot, what) -> what instanceof AEFluidKey fluid && fluid.getFluid() == Fluids.WATER);
        }

        public boolean canExtract() {
            return false;
        }
    }
}
