package appeng.integration.modules.sophisticated;

import java.util.UUID;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuConstructor;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BucketPickup;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.fluids.capability.wrappers.BucketPickupHandlerWrapper;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.p3pp3rf1y.sophisticatedcore.api.IStorageFluidHandler;

import appeng.api.config.Actionable;
import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.GenericStack;

/**
 * What the remote upgrades need from the loader. Fabric has its own class of the same name.
 */
final class SophisticatedPlatform {
    private SophisticatedPlatform() {
    }

    static int slots(IItemHandler inventory) {
        return inventory.getSlots();
    }

    /** @return What did not fit. */
    static ItemStack insert(IItemHandler inventory, ItemStack stack, boolean simulate) {
        return ItemHandlerHelper.insertItem(inventory, stack, simulate);
    }

    /** @return The next fluid that can be drained, or null. */
    @Nullable
    static GenericStack peek(IStorageFluidHandler tank, long maxAmount) {
        var fluid = tank.drain((int) maxAmount, FluidAction.SIMULATE, false);
        return fluid.isEmpty() ? null : new GenericStack(AEFluidKey.of(fluid), fluid.getAmount());
    }

    static long drain(IStorageFluidHandler tank, AEFluidKey fluid, long amount) {
        return tank.drain(fluid.toStack((int) amount), FluidAction.EXECUTE, false).getAmount();
    }

    static long fill(IStorageFluidHandler tank, AEFluidKey fluid, long amount, Actionable mode) {
        return tank.fill(fluid.toStack((int) amount), mode.getFluidAction(), false);
    }

    static boolean placeBucket(ServerLevel level, Player player, BlockPos pos, AEFluidKey fluid) {
        var resource = fluid.toStack(FluidType.BUCKET_VOLUME);
        var bucket = new FluidTank(FluidType.BUCKET_VOLUME);
        bucket.fill(resource, FluidAction.EXECUTE);
        return FluidUtil.tryPlaceFluid(player, level, InteractionHand.MAIN_HAND, pos, bucket, resource);
    }

    static boolean pickUpBucket(ServerLevel level, Player player, BlockPos pos, BucketPickup block) {
        return !new BucketPickupHandlerWrapper(player, block, level, pos)
                .drain(FluidType.BUCKET_VOLUME, FluidAction.EXECUTE).isEmpty();
    }

    /** Whether another mod asks magnets to leave the item alone. */
    static boolean isMagnetProof(ItemEntity entity) {
        return entity.getPersistentData().contains("PreventRemoteMovement");
    }

    /** The only player who may pick the item up, or null. */
    @Nullable
    static UUID target(ItemEntity entity) {
        return entity.getTarget();
    }

    @Nullable
    static FoodProperties food(ItemStack stack, Player player) {
        return stack.getFoodProperties(player);
    }

    static ItemStack finishUsing(ItemStack stack, ServerPlayer player) {
        return EventHooks.onItemUseFinish(player, stack.copy(), 0, stack.finishUsingItem(player.level(), player));
    }

    /** How much experience is worth when repairing the item. */
    static int repairPoints(ItemStack stack, int experience) {
        return (int) (experience * stack.getXpRepairRatio());
    }

    static ServerPlayer fakePlayer(ServerLevel level) {
        return FakePlayerFactory.getMinecraft(level);
    }

    static <M extends AbstractContainerMenu> MenuType<M> createMenuType(RemoteMenus.FromNetwork<M> factory) {
        return IMenuTypeExtension.create((id, inventory, data) -> factory.create(id, inventory,
                ItemStack.STREAM_CODEC.decode(data)));
    }

    static void openMenu(ServerPlayer player, ItemStack upgrade, boolean closeCurrent, MenuConstructor factory) {
        player.openMenu(new MenuProvider() {
            @Override
            public Component getDisplayName() {
                return upgrade.getHoverName();
            }

            @Override
            public AbstractContainerMenu createMenu(int id, Inventory inventory, Player p) {
                return factory.createMenu(id, inventory, p);
            }

            @Override
            public boolean shouldTriggerClientSideContainerClosingOnOpen() {
                return closeCurrent;
            }
        }, (RegistryFriendlyByteBuf buffer) -> ItemStack.STREAM_CODEC.encode(buffer, upgrade));
    }
}
