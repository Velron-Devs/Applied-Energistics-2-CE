package appeng.compattest;

import java.util.OptionalInt;
import java.util.UUID;
import java.util.function.Consumer;

import com.mojang.authlib.GameProfile;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

import appeng.api.stacks.AEFluidKey;

/**
 * What the tests of the remote upgrades need from the loader. Fabric has its own class of the same name.
 */
final class RemoteUpgradeAccess {
    private RemoteUpgradeAccess() {
    }

    static int slots(IItemHandler inventory) {
        return inventory.getSlots();
    }

    static ItemStack insert(IItemHandler inventory, ItemStack stack, boolean simulate) {
        return ItemHandlerHelper.insertItem(inventory, stack, simulate);
    }

    static long fill(IStorageFluidHandler tank, AEFluidKey fluid, long amount) {
        return tank.fill(fluid.toStack((int) amount), FluidAction.EXECUTE, true);
    }

    static long stored(IStorageFluidHandler tank) {
        return tank.getFluidInTank(0).getAmount();
    }

    static ServerPlayer player(ServerLevel level) {
        return new FakePlayer(level, new GameProfile(UUID.randomUUID(), "compattest")) {
            /** Fake players ignore this. */
            @Override
            public OptionalInt openMenu(MenuProvider provider, Consumer<RegistryFriendlyByteBuf> extraData) {
                containerMenu = provider.createMenu(2, getInventory(), this);
                return OptionalInt.of(2);
            }
        };
    }
}
