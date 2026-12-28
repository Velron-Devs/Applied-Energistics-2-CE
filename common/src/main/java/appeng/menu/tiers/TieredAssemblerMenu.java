package appeng.menu.tiers;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.InternalInventory;
import appeng.blockentity.tiers.TieredAssemblerBlockEntity;
import appeng.helpers.tiers.AssemblerJob;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.interfaces.IProgressProvider;
import appeng.menu.slot.AppEngSlot;
import appeng.util.inv.AppEngInternalInventory;

public class TieredAssemblerMenu extends UpgradeableMenu<TieredAssemblerBlockEntity> implements IProgressProvider {
    public static final MenuType<TieredAssemblerMenu> TYPE = MenuTypeBuilder
            .create(TieredAssemblerMenu::new, TieredAssemblerBlockEntity.class)
            .build("tiered_molecular_assembler");

    private static final String SELECT_JOB = "selectJob";
    private static final String NEXT_BUSY_JOB = "nextBusyJob";
    private static final int PATTERN_SLOT = 9;
    private static final int OUTPUT_SLOT = 10;

    @GuiSync(20)
    public int selectedJob;
    @GuiSync(21)
    public int busyJobs;
    @GuiSync(22)
    public int craftProgress;

    private AppEngInternalInventory view;

    public TieredAssemblerMenu(int id, Inventory playerInventory, TieredAssemblerBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        registerClientAction(SELECT_JOB, Integer.class, index -> {
            if (index != null) {
                selectJob(index);
            }
        });
        registerClientAction(NEXT_BUSY_JOB, this::nextBusyJob);
    }

    @Override
    protected void setupConfig() {
        view = new AppEngInternalInventory(11);
        for (int i = 0; i < 9; i++) {
            addSlot(new ViewSlot(view, i), SlotSemantics.MACHINE_CRAFTING_GRID);
        }
        addSlot(new ViewSlot(view, PATTERN_SLOT), SlotSemantics.ENCODED_PATTERN);
        addSlot(new ViewSlot(view, OUTPUT_SLOT), SlotSemantics.MACHINE_OUTPUT);
    }

    public int totalJobs() {
        return getHost().tier().jobs();
    }

    public void selectJob(int index) {
        if (isClientSide()) {
            sendClientAction(SELECT_JOB, index);
        } else {
            selectedJob = Math.floorMod(index, totalJobs());
        }
    }

    public void nextBusyJob() {
        if (isClientSide()) {
            sendClientAction(NEXT_BUSY_JOB);
            return;
        }
        for (int step = 1; step <= totalJobs(); step++) {
            int index = (selectedJob + step) % totalJobs();
            if (getHost().job(index) != null) {
                selectedJob = index;
                return;
            }
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            refreshView();
        }
        super.broadcastChanges();
    }

    private void refreshView() {
        AssemblerJob job = getHost().job(selectedJob);
        busyJobs = getHost().busyJobs();
        craftProgress = job == null ? 0 : (int) job.progress;
        for (int i = 0; i < 9; i++) {
            show(i, job == null ? ItemStack.EMPTY : job.grid.get(i));
        }
        show(PATTERN_SLOT, job == null ? ItemStack.EMPTY : job.patternStack());
        show(OUTPUT_SLOT, job == null || job.pending.isEmpty() ? ItemStack.EMPTY : job.pending.get(0));
    }

    private void show(int slot, ItemStack stack) {
        if (!ItemStack.matches(view.getStackInSlot(slot), stack)) {
            view.setItemDirect(slot, stack.copy());
        }
    }

    @Override
    public int getCurrentProgress() {
        return craftProgress;
    }

    @Override
    public int getMaxProgress() {
        return 100;
    }

    private static final class ViewSlot extends AppEngSlot {
        private ViewSlot(InternalInventory inventory, int slot) {
            super(inventory, slot);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }
    }
}
