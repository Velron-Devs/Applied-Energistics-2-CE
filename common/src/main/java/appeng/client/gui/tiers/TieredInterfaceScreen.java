package appeng.client.gui.tiers;

import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import appeng.client.gui.implementations.InterfaceScreen;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.localization.TierText;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.InterfaceMenu;
import appeng.menu.locator.MenuHostLocator;
import appeng.menu.slot.AppEngSlot;

/**
 * The slots in pages, each with two rows of filters above what is stored for them.
 */
public class TieredInterfaceScreen extends InterfaceScreen<InterfaceMenu> {
    private static final int SLOTS_PER_ROW = 9;
    private static final int SLOTS_PER_PAGE = 2 * SLOTS_PER_ROW;
    private static final int LEFT = 8;
    private static final int CONFIG_TOP = 53;
    private static final int STORAGE_TOP = 71;
    private static final int ROW_OFFSET = 56;

    // Setting an amount closes this screen: it opens again on the page where it was
    @Nullable
    private static MenuHostLocator lastInterface;
    private static int lastPage;

    private final PageButton previous;
    private final PageButton next;
    private int page;

    public TieredInterfaceScreen(InterfaceMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        previous = addToLeftToolbar(PageButton.previous(() -> setPage(page - 1)));
        next = addToLeftToolbar(PageButton.next(() -> setPage(page + 1)));
        setTextContent(TEXT_ID_DIALOG_TITLE,
                title.getString().isEmpty() ? menu.getHost().getMainMenuIcon().getHoverName() : title);
        if (menu.getLocator() != null && menu.getLocator().equals(lastInterface)) {
            page = Math.clamp(lastPage, 0, getPageCount() - 1);
        }
    }

    @Override
    protected int getVisibleConfigSlots() {
        return SLOTS_PER_PAGE;
    }

    @Override
    protected int getFirstConfigSlot() {
        return page * SLOTS_PER_PAGE;
    }

    private int getPageCount() {
        return menu.getSlots(SlotSemantics.CONFIG).size() / SLOTS_PER_PAGE;
    }

    private void setPage(int newPage) {
        page = Math.clamp(newPage, 0, getPageCount() - 1);
        lastInterface = menu.getLocator();
        lastPage = page;
        showPage();
    }

    @Override
    protected void init() {
        super.init();
        showPage();
    }

    private void showPage() {
        showPage(SlotSemantics.CONFIG, CONFIG_TOP);
        showPage(SlotSemantics.STORAGE, STORAGE_TOP);
    }

    private void showPage(SlotSemantic semantic, int top) {
        var slots = menu.getSlots(semantic);
        for (int i = 0; i < slots.size(); i++) {
            var slot = slots.get(i);
            var onPage = i % SLOTS_PER_PAGE;
            slot.x = LEFT + onPage % SLOTS_PER_ROW * 18;
            slot.y = top + onPage / SLOTS_PER_ROW * ROW_OFFSET;
            if (slot instanceof AppEngSlot appEngSlot) {
                appEngSlot.setActive(i / SLOTS_PER_PAGE == page);
            }
        }
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        previous.active = page > 0;
        next.active = page < getPageCount() - 1;
        setTextContent("page", TierText.Page.text(page + 1, getPageCount()));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY != 0 && getSlotUnderMouse() == null) {
            setPage(page + (scrollY > 0 ? -1 : 1));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }
}
