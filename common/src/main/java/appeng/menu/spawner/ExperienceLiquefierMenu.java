package appeng.menu.spawner;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;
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
    public long tankAmount;
    @GuiSync(24)
    public String targetFluid = "ae2:experience";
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
        // The overrides allow more than 64 items in the slot, and shorten how many there are
        addSlot(new AppEngSlot(getHost().getInputInventory(), 0) {
            @Override
            public int getMaxStackSize(ItemStack stack) {
                return getMaxStackSize();
            }

            @Override
            public ItemStack getDisplayStack() {
                var stack = getItem();
                return stack.getCount() > stack.getMaxStackSize()
                        ? GenericStack.wrapInItemStack(GenericStack.fromItemStack(stack))
                        : stack;
            }
        }, INPUT);

        var tank = new AppEngSlot(getHost().getStorage().createMenuWrapper(), ExperienceLiquefierBlockEntity.TANK_SLOT);
        tank.setEmptyTooltip(() -> List.of(SpawnerText.TankEmpty.text()));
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
