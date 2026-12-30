package appeng.integration.modules.sophisticated;

import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BucketPickup;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;
import net.p3pp3rf1y.sophisticatedcore.util.InventoryHelper;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;

/**
 * What the remote upgrades need from the loader. NeoForge has its own class of the same name.
 */
final class SophisticatedPlatform {
    private SophisticatedPlatform() {
    }

    static int slots(SlottedStorage<ItemVariant> inventory) {
        return inventory.getSlotCount();
    }

    /** @return What did not fit. */
    static ItemStack insert(SlottedStorage<ItemVariant> inventory, ItemStack stack, boolean simulate) {
        return stack.isEmpty() ? stack : InventoryHelper.insertIntoInventory(stack, inventory, simulate);
    }

    /** @return The next fluid that can be drained, or null. */
    @Nullable
    static GenericStack peek(IStorageFluidHandler tank, long maxAmount) {
        for (var view : tank.nonEmptyViews()) {
            FluidVariant fluid = view.getResource();
            try (var transaction = Transaction.openOuter()) {
                long amount = tank.extract(fluid, maxAmount, transaction, false);
                if (amount > 0) {
                    return new GenericStack(AEFluidKey.of(fluid), amount);
                }
            }
        }
        return null;
    }

    static long drain(IStorageFluidHandler tank, AEFluidKey fluid, long amount) {
        try (var transaction = Transaction.openOuter()) {
            long drained = tank.extract(fluid.toVariant(), amount, transaction, false);
            transaction.commit();
            return drained;
        }
    }

    static long fill(IStorageFluidHandler tank, AEFluidKey fluid, long amount, Actionable mode) {
        try (var transaction = Transaction.openOuter()) {
            long filled = tank.insert(fluid.toVariant(), amount, transaction, false);
            if (mode == Actionable.MODULATE) {
                transaction.commit();
            }
            return filled;
        }
    }

    static boolean placeBucket(ServerLevel level, Player player, BlockPos pos, AEFluidKey fluid) {
        return fluid.getFluid().getBucket() instanceof BucketItem bucket
                && bucket.emptyContents(player, level, pos, null);
    }

    static boolean pickUpBucket(ServerLevel level, Player player, BlockPos pos, BucketPickup block) {
        if (block.pickupBlock(player, level, pos, level.getBlockState(pos)).isEmpty()) {
            return false;
        }
        block.getPickupSound().ifPresent(sound -> player.playSound(sound, 1, 1));
        return true;
    }

    /** Whether another mod asks magnets to leave the item alone. There is no convention for it on Fabric. */
    static boolean isMagnetProof(ItemEntity entity) {
        return false;
    }

    /** The only player who may pick the item up, or null. */
    @Nullable
    static UUID target(ItemEntity entity) {
        return entity.target;
    }

    @Nullable
    static FoodProperties food(ItemStack stack, Player player) {
        return stack.get(DataComponents.FOOD);
    }

    static ItemStack finishUsing(ItemStack stack, ServerPlayer player) {
        return stack.finishUsingItem(player.level(), player);
    }

    /** How much experience is worth when repairing the item. */
    static int repairPoints(ItemStack stack, int experience) {
        return experience;
    }

    static ServerPlayer fakePlayer(ServerLevel level) {
        return FakePlayer.get(level);
    }

    static <M extends AbstractContainerMenu> MenuType<M> createMenuType(RemoteMenus.FromNetwork<M> factory) {
        return new ExtendedScreenHandlerType<>(factory::create, ItemStack.STREAM_CODEC);
    }

    static void openMenu(ServerPlayer player, ItemStack upgrade, boolean closeCurrent, MenuConstructor factory) {
        player.openMenu(new ExtendedScreenHandlerFactory<ItemStack>() {
            @Override
            public Component getDisplayName() {
                return upgrade.getHoverName();
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player p) {
                return factory.createMenu(id, inventory, p);
            }

            @Override
            public ItemStack getScreenOpeningData(ServerPlayer p) {
                return upgrade;
            }

            @Override
            public boolean shouldCloseCurrentScreen() {
                return closeCurrent;
            }
        });
    }
}
