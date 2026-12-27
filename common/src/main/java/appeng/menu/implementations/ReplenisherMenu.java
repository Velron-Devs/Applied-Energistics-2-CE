package appeng.menu.implementations;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;

import appeng.api.config.Settings;
import appeng.api.stacks.GenericStack;
import appeng.api.util.IConfigManager;
import appeng.blockentity.misc.ReplenisherBlockEntity;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.FakeSlot;

/**
 * @see appeng.client.gui.implementations.ReplenisherScreen
 */
public class ReplenisherMenu extends UpgradeableMenu<ReplenisherBlockEntity> {

    private static final String ACTION_SET_AMOUNT = "setAmount";
    private static final String ACTION_TOGGLE_KEEP_EXCESS = "toggleKeepExcess";

    public static final MenuType<ReplenisherMenu> TYPE = MenuTypeBuilder
            .create(ReplenisherMenu::new, ReplenisherBlockEntity.class)
            .build("replenisher");

    @GuiSync(10)
    public boolean keepExcess;

    public ReplenisherMenu(int id, Inventory ip, ReplenisherBlockEntity host) {
        super(TYPE, id, ip, host);

        registerClientAction(ACTION_SET_AMOUNT, SlotAmount.class, this::setAmount);
        registerClientAction(ACTION_TOGGLE_KEEP_EXCESS, this::toggleKeepExcess);

        var logic = host.getInterfaceLogic();

        var config = logic.getConfig().createMenuWrapper();
        for (int x = 0; x < config.size(); x++) {
            this.addSlot(new FakeSlot(config, x), SlotSemantics.CONFIG);
        }

        var storage = logic.getStorage().createMenuWrapper();
        for (int x = 0; x < storage.size(); x++) {
            this.addSlot(new AppEngSlot(storage, x), SlotSemantics.STORAGE);
        }
    }

    @Override
    protected void loadSettingsFromHost(IConfigManager cm) {
        this.setFuzzyMode(cm.getSetting(Settings.FUZZY_MODE));
        this.keepExcess = getHost().getInterfaceLogic().isKeepExcess();
    }

    /**
     * Changes the amount to be stocked for a config slot. An amount of 0 clears the slot.
     */
    public void setAmount(int configSlot, long amount) {
        setAmount(new SlotAmount(configSlot, amount));
    }

    private void setAmount(SlotAmount change) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_AMOUNT, change);
            return;
        }

        var config = getHost().getInterfaceLogic().getConfig();
        if (change.slot() < 0 || change.slot() >= config.size()) {
            return;
        }

        var what = config.getKey(change.slot());
        if (what != null) {
            config.setStack(change.slot(),
                    change.amount() <= 0 ? null : new GenericStack(what, change.amount()));
        }
    }

    public void toggleKeepExcess() {
        if (isClientSide()) {
            sendClientAction(ACTION_TOGGLE_KEEP_EXCESS);
            return;
        }

        var logic = getHost().getInterfaceLogic();
        logic.setKeepExcess(!logic.isKeepExcess());
    }

    private record SlotAmount(int slot, long amount) {
    }
}
