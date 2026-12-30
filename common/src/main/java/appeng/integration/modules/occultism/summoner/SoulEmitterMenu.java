package appeng.integration.modules.occultism.summoner;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.api.stacks.GenericStack;
import appeng.helpers.externalstorage.GenericStackInv;
import appeng.integration.modules.occultism.MobSouls;
import appeng.menu.AEBaseMenu;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.slot.FakeSlot;
import appeng.util.ConfigMenuInventory;

public class SoulEmitterMenu extends AEBaseMenu {
    public static final MenuType<SoulEmitterMenu> TYPE = MenuTypeBuilder
            .create(SoulEmitterMenu::new, SoulEmitterBlockEntity.class)
            .withInitialData((host, buffer) -> buffer.writeVarLong(host.getThreshold()),
                    (host, menu, buffer) -> menu.threshold = buffer.readVarLong())
            .build("soul_emitter");

    private static final String ACTION_SET_THRESHOLD = "setThreshold";

    private final SoulEmitterBlockEntity host;
    // Only sent when the screen opens, as the text field has it from then on
    private long threshold;

    @GuiSync(20)
    public RedstoneMode redstoneMode = RedstoneMode.HIGH_SIGNAL;
    @GuiSync(21)
    public long amount;

    public SoulEmitterMenu(MenuType<SoulEmitterMenu> type, int id, Inventory playerInventory,
            SoulEmitterBlockEntity host) {
        super(type, id, playerInventory, host);
        this.host = host;
        registerClientAction(ACTION_SET_THRESHOLD, Long.class, this::setThreshold);
        addSlot(new FakeSlot(new SoulFilter(host.getConfig()), 0), SlotSemantics.CONFIG);
        createPlayerInventorySlots(playerInventory);
    }

    private static class SoulFilter extends ConfigMenuInventory {
        private SoulFilter(GenericStackInv filter) {
            super(filter);
        }

        @Nullable
        @Override
        public GenericStack convertToSuitableStack(ItemStack stack) {
            var soul = MobSouls.getFilter(stack);
            return soul != null ? new GenericStack(soul, 1) : super.convertToSuitableStack(stack);
        }
    }

    public boolean hasMob() {
        return host.getConfig().getKey(0) != null || !getSlots(SlotSemantics.CONFIG).getFirst().getItem().isEmpty();
    }

    public long getThreshold() {
        return threshold;
    }

    public void setThreshold(long threshold) {
        if (!isClientSide()) {
            host.setThreshold(threshold);
        } else if (threshold != this.threshold) {
            this.threshold = threshold;
            sendClientAction(ACTION_SET_THRESHOLD, threshold);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            redstoneMode = host.getConfigManager().getSetting(Settings.REDSTONE_EMITTER);
            amount = host.getAmount();
        }
        super.broadcastChanges();
    }
}
