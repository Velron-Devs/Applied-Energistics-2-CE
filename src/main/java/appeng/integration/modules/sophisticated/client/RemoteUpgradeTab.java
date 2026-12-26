package appeng.integration.modules.sophisticated.client;

import java.util.function.IntConsumer;
import java.util.function.Supplier;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import net.p3pp3rf1y.sophisticatedcore.client.gui.StorageScreenBase;
import net.p3pp3rf1y.sophisticatedcore.client.gui.UpgradeSettingsTab;
import net.p3pp3rf1y.sophisticatedcore.client.gui.utils.Position;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogic;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicContainer;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicControl;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicControlBase.MatchButton;

import appeng.integration.modules.sophisticated.RemoteKind;
import appeng.integration.modules.sophisticated.RemoteUpgradeContainer;

public class RemoteUpgradeTab extends UpgradeSettingsTab<RemoteUpgradeContainer> {
    private FilterLogicControl<FilterLogic, FilterLogicContainer<FilterLogic>> filterControl;
    private int nextY;
    /** The filter slot edited by the amount and condition buttons. */
    private int selected;

    public RemoteUpgradeTab(RemoteUpgradeContainer container, Position position, StorageScreenBase<?> screen) {
        super(container, position, screen, container.getUpgradeStack().getHoverName(),
                Component.translatable("ae2remote.tooltip."
                        + container.getUpgradeWrapper().kind().itemId()));
        var kind = container.getUpgradeWrapper().kind();
        nextY = y + 24;

        if (kind == RemoteKind.TERMINAL || kind == RemoteKind.CRAFTING) {
            button(() -> text("open"), container::runAction);
        }
        if (kind == RemoteKind.DEPOSIT || kind == RemoteKind.RESTOCK) {
            button(() -> text(kind == RemoteKind.DEPOSIT ? "deposit" : "restock"), container::runAction);
        }
        if (kind.hasAutoOption()) {
            button(() -> text(container.getUpgradeWrapper().isAuto() ? "auto_on" : "auto_off"),
                    () -> toggle("auto"));
        }
        if (kind.hasSourceOption()) {
            var option = switch (kind) {
                case PUMP -> "pump";
                case SMELTING -> "output";
                default -> "priority";
            };
            button(() -> text(option + (container.getUpgradeWrapper().preferStorage() ? ".storage" : ".network")),
                    () -> toggle("source"));
        }
        if (kind == RemoteKind.PUMP) {
            button(() -> text(setting("world") != 0 ? "world_on" : "world_off"), () -> toggle("world"));
        }
        if (kind.modes() > 0) {
            var option = kind == RemoteKind.FEEDING ? "hunger." : "fuel.";
            button(() -> text(option + container.getUpgradeWrapper().mode()),
                    () -> container.changeSetting("mode",
                            (container.getUpgradeWrapper().mode() + 1) % kind.modes()));
        }
        if (kind == RemoteKind.XP_PUMP) {
            experienceButtons();
        }
        if (kind == RemoteKind.RESTOCK || kind == RemoteKind.SMELTING || kind == RemoteKind.ALCHEMY) {
            slotButtons(kind);
        }
        if (kind.filterSlots() > 0) {
            filterControl = addHideableChild(new FilterLogicControl<>(screen, new Position(x + 3, nextY),
                    container.getFilter(), 4, matchButtons(kind)));
            // Tag matching makes the control grow and shrink
            filterControl.setDimensionsChangedHandler(this::refreshOpenTabDimension);
        }
    }

    private static MatchButton[] matchButtons(RemoteKind kind) {
        if (!kind.hasMatchOptions()) {
            return new MatchButton[0];
        }
        return kind.hasAllowToggle()
                ? new MatchButton[] { MatchButton.ALLOW_LIST, MatchButton.PRIMARY_MATCH, MatchButton.DURABILITY,
                        MatchButton.NBT }
                : new MatchButton[] { MatchButton.PRIMARY_MATCH, MatchButton.DURABILITY, MatchButton.NBT };
    }

    private void experienceButtons() {
        var container = getContainer();
        button(() -> text("xp.direction." + setting("direction")),
                () -> container.changeSetting("direction", (setting("direction") + 1) % 4));
        stepButton(() -> text("xp.level", container.getUpgradeWrapper().targetLevel()),
                delta -> change("level", container.getUpgradeWrapper().targetLevel(),
                        delta * (Screen.hasShiftDown() ? 10 : 1), 0));
        button(() -> text(setting("mend") != 0 ? "xp.mend_on" : "xp.mend_off"), () -> toggle("mend"));
        stepButton(() -> text("xp.levels", container.getUpgradeWrapper().manualLevels()),
                delta -> change("levels", container.getUpgradeWrapper().manualLevels(),
                        delta * (Screen.hasShiftDown() ? 10 : 1), 1));
        button(() -> text("xp.store"),
                () -> container.moveExperience(-container.getUpgradeWrapper().manualLevels()));
        button(() -> text("xp.take"),
                () -> container.moveExperience(container.getUpgradeWrapper().manualLevels()));
        button(() -> text("xp.store_all"), () -> container.moveExperience(0));
    }

    private void slotButtons(RemoteKind kind) {
        var container = getContainer();
        stepButton(() -> {
            var stack = container.getUpgradeWrapper().getFilterLogic().getFilterHandler().getStackInSlot(selected);
            return stack.isEmpty() ? text("slot", selected + 1)
                    : text("slot_item", selected + 1, stack.getHoverName());
        }, delta -> selected = Math.floorMod(selected + delta, kind.filterSlots()));

        if (kind == RemoteKind.ALCHEMY) {
            stepButton(() -> text("condition." + setting("cond" + selected)), delta -> {
                int conditions = RemoteUpgradeContainer.maxValue("cond" + selected) + 1;
                container.changeSetting("cond" + selected,
                        Math.floorMod(setting("cond" + selected) + delta, conditions));
            });
        } else {
            var key = kind == RemoteKind.RESTOCK ? "amount" : "limit";
            var none = kind == RemoteKind.RESTOCK ? "amount.stack" : "limit.none";
            stepButton(() -> setting("amount" + selected) == 0 ? text(none) : text(key, setting("amount" + selected)),
                    delta -> change("amount" + selected, setting("amount" + selected),
                            delta * (Screen.hasControlDown() ? 64 : Screen.hasShiftDown() ? 16 : 1), 0));
        }
    }

    private int setting(String name) {
        return getContainer().getUpgradeWrapper().getSetting(name);
    }

    private void toggle(String name) {
        getContainer().changeSetting(name, setting(name) != 0 ? 0 : 1);
    }

    private void change(String name, int value, int delta, int min) {
        getContainer().changeSetting(name,
                Math.clamp(value + delta, min, RemoteUpgradeContainer.maxValue(name)));
    }

    private static Component text(String key, Object... args) {
        return Component.translatable("ae2remote.button." + key, args);
    }

    private void button(Supplier<Component> label, Runnable action) {
        addHideableChild(new TextButton(new Position(x + 3, nextY), label, action));
        nextY += 16;
    }

    /** Left click goes up, right click goes down. */
    private void stepButton(Supplier<Component> label, IntConsumer action) {
        addHideableChild(new TextButton(new Position(x + 3, nextY), label, action));
        nextY += 16;
    }

    @Override
    protected void moveSlotsToTab() {
        if (filterControl != null) {
            filterControl.moveSlotsToView();
        }
    }
}
