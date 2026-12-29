package appeng.integration.modules.occultism;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

import appeng.api.stacks.GenericStack;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.implementations.MenuTypeBuilder;
import appeng.menu.implementations.UpgradeableMenu;
import appeng.menu.slot.FakeSlot;
import appeng.util.ConfigMenuInventory;

public class SoulAltarMenu extends UpgradeableMenu<SoulAltarBlockEntity> {
    public static final MenuType<SoulAltarMenu> TYPE = MenuTypeBuilder
            .create(SoulAltarMenu::new, SoulAltarBlockEntity.class)
            .build("soul_reliquary");

    private static final String ACTION_SET_BLACKLIST = "setBlacklist";
    private static final String ACTION_SET_TAG_FILTER = "setTagFilter";

    @GuiSync(20)
    public boolean blacklist;
    @GuiSync(21)
    public String tagFilter = "";
    @GuiSync(22)
    public int radius;
    @GuiSync(23)
    public long harvested;
    @GuiSync(24)
    public boolean online;

    public SoulAltarMenu(MenuType<SoulAltarMenu> type, int id, Inventory playerInventory, SoulAltarBlockEntity host) {
        super(type, id, playerInventory, host);
        registerClientAction(ACTION_SET_BLACKLIST, Boolean.class, this::setBlacklist);
        registerClientAction(ACTION_SET_TAG_FILTER, String.class, this::setTagFilter);
    }

    @Override
    protected void setupConfig() {
        var filter = new ConfigMenuInventory(getHost().getConfig()) {
            @Nullable
            @Override
            public GenericStack convertToSuitableStack(ItemStack stack) {
                var soul = MobSouls.getFilter(stack);
                return soul != null ? new GenericStack(soul, 1) : super.convertToSuitableStack(stack);
            }
        };
        for (int i = 0; i < filter.size(); i++) {
            addSlot(new FakeSlot(filter, i), SlotSemantics.CONFIG);
        }
    }

    @Override
    public void broadcastChanges() {
        if (isServerSide()) {
            var altar = getHost();
            blacklist = altar.isBlacklist();
            tagFilter = altar.getTagFilter();
            radius = altar.getRadius();
            harvested = altar.getHarvested();
            online = altar.getMainNode().isActive();
        }
        super.broadcastChanges();
    }

    public void setBlacklist(boolean blacklist) {
        if (isClientSide()) {
            sendClientAction(ACTION_SET_BLACKLIST, blacklist);
        } else {
            getHost().setBlacklist(blacklist);
        }
    }

    public void setTagFilter(String tagFilter) {
        if (isClientSide()) {
            this.tagFilter = tagFilter;
            sendClientAction(ACTION_SET_TAG_FILTER, tagFilter);
        } else {
            getHost().setTagFilter(tagFilter);
        }
    }
}
