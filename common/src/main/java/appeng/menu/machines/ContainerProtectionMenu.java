package appeng.menu.machines;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.blockentity.machines.ContainerProtectionBlockEntity;
import appeng.menu.AEBaseMenu;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;

public class ContainerProtectionMenu extends AEBaseMenu {
    private static final String SET_THRESHOLD = "protectionSetThreshold";
    private static final String TOGGLE_PROTECT = "protectionToggleProtect";
    private static final String TOGGLE_COLLECT = "protectionToggleCollect";

    public static final MenuType<ContainerProtectionMenu> TYPE = MenuTypeBuilder
            .create(ContainerProtectionMenu::new, ContainerProtectionBlockEntity.class)
            .build("ae_container_protection");

    private final ContainerProtectionBlockEntity host;

    /** Negative until it is known. */
    @GuiSync(20)
    public long threshold = -1;
    @GuiSync(21)
    public boolean protecting;
    @GuiSync(22)
    public boolean collecting;
    @GuiSync(23)
    public boolean owner;
    @GuiSync(24)
    public boolean powered;

    public ContainerProtectionMenu(int id, Inventory playerInventory, ContainerProtectionBlockEntity host) {
        super(TYPE, id, playerInventory, host);
        this.host = host;
        createPlayerInventorySlots(playerInventory);
        registerClientAction(SET_THRESHOLD, Long.class, this::setThreshold);
        registerClientAction(TOGGLE_PROTECT, this::toggleProtect);
        registerClientAction(TOGGLE_COLLECT, this::toggleCollect);
    }

    public void setThreshold(long threshold) {
        if (isClientSide()) {
            sendClientAction(SET_THRESHOLD, threshold);
        } else if (host.isOwner(getPlayer())) {
            host.setThreshold(threshold);
        }
    }

    public void toggleProtect() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_PROTECT);
        } else if (host.isOwner(getPlayer())) {
            host.setProtecting(!host.isProtecting());
        }
    }

    public void toggleCollect() {
        if (isClientSide()) {
            sendClientAction(TOGGLE_COLLECT);
        } else if (host.isOwner(getPlayer())) {
            host.setCollecting(!host.isCollecting());
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            threshold = host.getThreshold();
            protecting = host.isProtecting();
            collecting = host.isCollecting();
            owner = host.isOwner(getPlayer());
            powered = host.isPowered();
        }
        super.broadcastChanges();
    }
}
