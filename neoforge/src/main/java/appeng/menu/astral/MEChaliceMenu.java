package appeng.menu.astral;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import javax.annotation.ParametersAreNonnullByDefault;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.api.stacks.AEFluidKey;
import appeng.blockentity.astral.MEChaliceBlockEntity;
import appeng.core.definitions.astral.AstralContent;
import appeng.core.network.astral.ChaliceFluidSelection;
import appeng.helpers.astral.ChaliceFluidMarker;

public final class MEChaliceMenu extends UpgradableMenu {
    public static final int TARGET_BUTTON_BASE = 100_000;
    public static final int MARKER_LEFT = 4, MARKER_RIGHT = 5;
    private AEFluidKey clientSelection, lastSentSelection;
    private boolean selectionSent;
    private final MEChaliceBlockEntity chalice;
    private final Player owner;
    private final ContainerData data;
    private final List<Fluid> types = BuiltInRegistries.FLUID.stream()
            .filter(fluid -> fluid != Fluids.EMPTY && fluid.isSource(fluid.defaultFluidState()))
            .sorted(Comparator.comparing(fluid -> BuiltInRegistries.FLUID.getKey(fluid).toString())).toList();

    public MEChaliceMenu(int id, Inventory inventory) {
        this(id, inventory, null);
    }

    public MEChaliceMenu(int id, Inventory inventory, MEChaliceBlockEntity chalice) {
        super(AstralContent.CHALICE_MENU.get(), id);
        this.chalice = chalice;
        owner = inventory.player;
        data = chalice == null ? new SimpleContainerData(8) : new ContainerData() {
            @Override
            public int get(int index) {
                return switch (index) {
                    case 0 -> types.indexOf(chalice.getSelectedFluid()) + 1;
                    case 1 -> chalice.getPullTarget();
                    case 2 -> chalice.getStoredAmount();
                    case 3 -> BuiltInRegistries.FLUID.getId(chalice.getContainedFluid().getFluid());
                    case 4 -> chalice.isExportEnabled() ? 1 : 0;
                    case 5 -> chalice.isPullEnabled() ? 1 : 0;
                    case 6 -> chalice.getMainNode().isOnline() ? 1 : 0;
                    case 7 -> chalice.isSwitchPending() ? 1 : 0;
                    default -> 0;
                };
            }

            @Override
            public void set(int index, int value) {
            }

            @Override
            public int getCount() {
                return 8;
            }
        };
        addDataSlots(data);
        addInventory(inventory, 18, 157, 0, chalice == null ? null : chalice.upgrades(), 211, 9);
    }

    // Container data packets use signed shorts. 64 buckets must survive the full unsigned range.
    public int value(int index) {
        return data.get(index) & 0xFFFF;
    }

    public int getPullTarget() {
        return value(1);
    }

    public int getStoredAmount() {
        return value(2);
    }

    public List<Fluid> getTypes() {
        return types;
    }

    public Fluid getSelectedFluid() {
        var key = getSelectedKey();
        return key == null ? null : key.getFluid();
    }

    public AEFluidKey getSelectedKey() {
        return chalice == null ? clientSelection : chalice.getSelectedKey();
    }

    public void setClientSelection(AEFluidKey key) {
        if (chalice == null) {
            clientSelection = key;
            data.set(0, key == null ? 0 : types.indexOf(key.getFluid()) + 1);
        }
    }

    @SuppressWarnings("resource")
    public boolean setFluidMarker(Player player, AEFluidKey key) {
        if (chalice == null || player.level().isClientSide() || !stillValid(player)
                || key != null && !types.contains(key.getFluid()))
            return false;
        chalice.setSelectedKey(key);
        selectionSent = false;
        broadcastChanges();
        return true;
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();
        if (chalice != null && owner instanceof ServerPlayer player) {
            var key = chalice.getSelectedKey();
            if (!selectionSent || !Objects.equals(key, lastSentSelection)) {
                PacketDistributor.sendToPlayer(player, new ChaliceFluidSelection(containerId,
                        key == null ? FluidStack.EMPTY : key.toStack(1)));
                selectionSent = true;
                lastSentSelection = key;
            }
        }
    }

    public FluidStack getStoredFluid() {
        var fluid = BuiltInRegistries.FLUID.byId(value(3));
        return fluid == Fluids.EMPTY || value(2) == 0 ? FluidStack.EMPTY : new FluidStack(fluid, value(2));
    }

    @ParametersAreNonnullByDefault
    @SuppressWarnings("resource")
    @Override
    public boolean clickMenuButton(Player player, int button) {
        if (chalice == null || player.level().isClientSide() || !stillValid(player))
            return false;
        if (button >= TARGET_BUTTON_BASE && button <= TARGET_BUTTON_BASE + MEChaliceBlockEntity.CAPACITY)
            chalice.setPullTarget(button - TARGET_BUTTON_BASE);
        else if (button == 1)
            chalice.setExportEnabled(!chalice.isExportEnabled());
        else if (button == 2)
            chalice.setPullEnabled(!chalice.isPullEnabled());
        else if (button == 3)
            chalice.setSelectedFluid(null);
        else if (button == MARKER_LEFT || button == MARKER_RIGHT) {
            var carried = getCarried();
            var key = ChaliceFluidMarker.carried(carried, button == MARKER_RIGHT ? 1 : 0);
            if (!carried.isEmpty() && key == null)
                return false;
            return setFluidMarker(player, key);
        } else if (button >= 100 && button < 100 + types.size())
            chalice.setSelectedFluid(types.get(button - 100));
        else
            return false;
        broadcastChanges();
        return true;
    }

    @ParametersAreNonnullByDefault
    @SuppressWarnings("resource")
    @Override
    public boolean stillValid(Player player) {
        if (player != owner || player.isSpectator())
            return false;
        return chalice == null ? player.level().isClientSide()
                : !chalice.isRemoved()
                        && chalice.getLevel() == player.level()
                        && player.level().getBlockEntity(chalice.getBlockPos()) == chalice
                        && player.distanceToSqr(chalice.getBlockPos().getCenter()) <= 64;
    }
}
