package appeng.client.gui.me.crafting;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

import appeng.menu.me.crafting.CraftingPlanSummaryEntry;
import appeng.menu.me.crafting.CraftingStatusEntry;

/**
 * Client-side registry for {@link CraftingScreenExtension}. Register during client setup.
 */
public final class CraftingScreenExtensions {
    private static final List<Supplier<? extends CraftingScreenExtension<CraftConfirmScreen, CraftingPlanSummaryEntry>>> CONFIRM = new CopyOnWriteArrayList<>();
    private static final List<Supplier<? extends CraftingScreenExtension<CraftingCPUScreen<?>, CraftingStatusEntry>>> STATUS = new CopyOnWriteArrayList<>();

    private CraftingScreenExtensions() {
    }

    public static void registerCraftConfirm(
            Supplier<? extends CraftingScreenExtension<CraftConfirmScreen, CraftingPlanSummaryEntry>> factory) {
        CONFIRM.add(factory);
    }

    /**
     * Applies to both the crafting CPU screen and the crafting status screen of terminals.
     */
    public static void registerCraftingStatus(
            Supplier<? extends CraftingScreenExtension<CraftingCPUScreen<?>, CraftingStatusEntry>> factory) {
        STATUS.add(factory);
    }

    static List<CraftingScreenExtension<CraftConfirmScreen, CraftingPlanSummaryEntry>> createCraftConfirm() {
        return CONFIRM.stream()
                .<CraftingScreenExtension<CraftConfirmScreen, CraftingPlanSummaryEntry>>map(Supplier::get)
                .toList();
    }

    static List<CraftingScreenExtension<CraftingCPUScreen<?>, CraftingStatusEntry>> createCraftingStatus() {
        return STATUS.stream()
                .<CraftingScreenExtension<CraftingCPUScreen<?>, CraftingStatusEntry>>map(Supplier::get)
                .toList();
    }
}
