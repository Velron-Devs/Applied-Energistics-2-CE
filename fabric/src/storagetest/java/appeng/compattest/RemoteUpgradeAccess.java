package appeng.compattest;

import java.util.OptionalInt;
import java.util.UUID;

import com.mojang.authlib.GameProfile;

import org.jetbrains.annotations.Nullable;

import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;
import net.p3pp3rf1y.sophisticatedcore.util.InventoryHelper;

import appeng.api.stacks.AEFluidKey;

/**
 * What the tests of the remote upgrades need from the loader. NeoForge has its own class of the same name.
 */
final class RemoteUpgradeAccess {
    private RemoteUpgradeAccess() {
    }

    static int slots(SlottedStorage<ItemVariant> inventory) {
        return inventory.getSlotCount();
    }

    static ItemStack insert(SlottedStorage<ItemVariant> inventory, ItemStack stack, boolean simulate) {
        return InventoryHelper.insertIntoInventory(stack, inventory, simulate);
    }

    static long fill(IStorageFluidHandler tank, AEFluidKey fluid, long amount) {
        try (var transaction = Transaction.openOuter()) {
            long filled = tank.insert(fluid.toVariant(), amount, transaction, true);
            transaction.commit();
            return filled;
        }
    }

    static long stored(IStorageFluidHandler tank) {
        long amount = 0;
        for (var view : tank) {
            amount += view.getAmount();
        }
        return amount;
    }

    static ServerPlayer player(ServerLevel level) {
        return new FakePlayer(level, new GameProfile(UUID.randomUUID(), "compattest")) {
            /** Fake players ignore this. */
            @Override
            public OptionalInt openMenu(@Nullable MenuProvider provider) {
                containerMenu = provider.createMenu(2, getInventory(), this);
                return OptionalInt.of(2);
            }
        };
    }
}
