package appeng.menu.astral;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

import appeng.blockentity.astral.MECelestialGatewayBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.helpers.astral.SpatialCellAccess;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class MECelestialGatewayMenu extends UpgradableMenu {
    private final MECelestialGatewayBlockEntity gate;
    private final ContainerData data;

    public MECelestialGatewayMenu(int id, Inventory inventory) {
        this(id, inventory, null);
    }

    public MECelestialGatewayMenu(int id, Inventory inventory, @Nullable MECelestialGatewayBlockEntity gate) {
        super(AstralContent.GATEWAY_MENU.get(), id);
        this.gate = gate;
        var handler = gate == null ? new ItemStackHandler(1) : gate.getInventory();
        addSlot(new SlotItemHandler(handler, 0, 26, 40) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return SpatialCellAccess.accepts(stack);
            }

            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });
        data = gate == null ? new SimpleContainerData(2) : new ContainerData() {
            public int get(int index) {
                return index == 0 ? (gate.hasStructure() && gate.doesSeeSky() ? 1 : 0)
                        : SpatialCellAccess.progress(handler.getStackInSlot(0));
            }

            public void set(int index, int value) {
            }

            public int getCount() {
                return 2;
            }
        };
        addDataSlots(data);
        addInventory(inventory, 28, 102, 1, gate == null ? null : gate.upgrades(), 164, 11);
    }

    public boolean active() {
        return data.get(0) != 0;
    }

    public int progress() {
        return data.get(1);
    }

    @SuppressWarnings("resource")
    @Override
    public boolean stillValid(Player player) {
        return gate == null || !gate.isRemoved() && player.level() == gate.getLevel() && gate.canUse(player)
                && player.distanceToSqr(gate.getBlockPos().getCenter()) <= 64;
    }
}
