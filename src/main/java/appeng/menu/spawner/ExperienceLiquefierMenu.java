package appeng.menu.spawner;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import appeng.blockentity.spawner.ExperienceLiquefierBlockEntity;
import appeng.core.localization.SpawnerText;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.AppEngSlot;

public class ExperienceLiquefierMenu extends SpawnerMachineMenu<ExperienceLiquefierBlockEntity> {
    private static final String CYCLE_FLUID = "spawnerCycleFluid";

    public static final SlotSemantic INPUT = SlotSemantics.register("EXPERIENCE_INPUT", false);
    public static final SlotSemantic TANK = SlotSemantics.register("EXPERIENCE_TANK", false);

    public static final MenuType<ExperienceLiquefierMenu> TYPE = MenuTypeBuilder
            .create(ExperienceLiquefierMenu::new, ExperienceLiquefierBlockEntity.class)
            .build("experience_liquefier");

    @GuiSync(23)
    public int tankAmount;
    @GuiSync(24)
    public String targetFluid = "";
    @GuiSync(25)
    public boolean hasDifferentiationCard;

    private Slot tankSlot;

    public ExperienceLiquefierMenu(int id, Inventory playerInventory, ExperienceLiquefierBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        registerClientAction(CYCLE_FLUID, this::cycleFluid);
    }

    @Override
    protected void setupInventorySlots() {
        // The overrides are what allow more than 64 items in the slot
        addSlot(new AppEngSlot(getHost().getInputSlot(), 0) {
            @Override
            public int getMaxStackSize() {
                return ExperienceLiquefierBlockEntity.CAPACITY;
            }

            @Override
            public int getMaxStackSize(ItemStack stack) {
                return ExperienceLiquefierBlockEntity.CAPACITY;
            }
        }, INPUT);

        var tank = new AppEngSlot(getHost().getDisplayTank(), 0) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }

            @Override
            public boolean mayPickup(net.minecraft.world.entity.player.Player player) {
                return false;
            }
        };
        tank.setEmptyTooltip(() -> List.of(
                SpawnerText.TankEmpty.text(),
                SpawnerText.TankAmount.text(0, ExperienceLiquefierBlockEntity.CAPACITY)));
        this.tankSlot = addSlot(tank, TANK);
    }

    public boolean isTank(Slot slot) {
        return slot == tankSlot;
    }

    public void cycleFluid() {
        if (isClientSide()) {
            sendClientAction(CYCLE_FLUID);
        } else {
            getHost().cycleTargetFluid();
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            status = getHost().getStatus();
            tankAmount = getHost().getTankAmount();
            targetFluid = BuiltInRegistries.FLUID.getKey(getHost().getTargetFluid()).toString();
            hasDifferentiationCard = getHost().hasDifferentiationCard();
        }
        super.broadcastChanges();
    }
}
