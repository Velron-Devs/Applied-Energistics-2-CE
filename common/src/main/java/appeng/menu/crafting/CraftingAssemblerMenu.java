package appeng.menu.crafting;

import java.util.List;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.blockentity.crafting.CraftingAssemblerBlockEntity;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.interfaces.IProgressProvider;
import appeng.menu.slot.AppEngSlot;
import appeng.util.inv.AppEngInternalInventory;

/** The first ingredients and the result are only shown; the catalyst can be placed. */
public class CraftingAssemblerMenu extends UpgradeableMenu<CraftingAssemblerBlockEntity> implements IProgressProvider {
    public static final MenuType<CraftingAssemblerMenu> TYPE = MenuTypeBuilder
            .create(CraftingAssemblerMenu::new, CraftingAssemblerBlockEntity.class)
            .withMenuTitle(CraftingAssemblerBlockEntity::getName)
            .build("crafting_assembler");

    private static final int OUTPUT_SLOT = 9;

    @GuiSync(20)
    public int craftProgress;

    // No initializer: created in setupConfig, which runs inside the superclass constructor.
    private AppEngInternalInventory view;

    public CraftingAssemblerMenu(int id, Inventory playerInventory, CraftingAssemblerBlockEntity host) {
        super(TYPE, id, playerInventory, host);
    }

    @Override
    protected void setupConfig() {
        view = new AppEngInternalInventory(10);
        for (int i = 0; i < 9; i++) {
            addSlot(new ViewSlot(view, i), SlotSemantics.MACHINE_CRAFTING_GRID);
        }
        addSlot(new ViewSlot(view, OUTPUT_SLOT), SlotSemantics.MACHINE_OUTPUT);
        if (getHost().machine().hasCatalyst()) {
            addSlot(new AppEngSlot(getHost().catalyst(), 0), SlotSemantics.STORAGE);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            CraftingAssemblerBlockEntity host = getHost();
            craftProgress = host.progressPercent();
            List<GenericStack> inputs = host.inputs();
            for (int i = 0; i < 9; i++) {
                show(i, i < inputs.size() ? inputs.get(i) : null);
            }
            show(OUTPUT_SLOT, host.busy() ? host.outputs().get(0) : null);
        }
        super.broadcastChanges();
    }

    /** The shown amount is capped to one stack. */
    private void show(int slot, GenericStack content) {
        ItemStack stack = content != null && content.what() instanceof AEItemKey key
                ? key.toStack((int) Math.min(content.amount(), key.getMaxStackSize()))
                : ItemStack.EMPTY;
        if (!ItemStack.matches(view.getStackInSlot(slot), stack)) {
            view.setItemDirect(slot, stack);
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
