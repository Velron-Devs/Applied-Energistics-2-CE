package appeng.menu.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import appeng.api.config.RedstoneMode;
import appeng.api.inventories.InternalInventory;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity.DamagedMode;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantic;
import appeng.menu.SlotSemantics;
import appeng.menu.guisync.GuiSync;
import appeng.menu.interfaces.IProgressProvider;
import appeng.menu.slot.AppEngSlot;
import appeng.menu.slot.OutputSlot;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.handlers.CrystalGrowthRecipe;

/**
 * @see appeng.client.gui.implementations.CrystalGrowthChamberScreen
 */
public class CrystalGrowthChamberMenu extends UpgradeableMenu<CrystalGrowthChamberBlockEntity> {
    public static final MenuType<CrystalGrowthChamberMenu> TYPE = MenuTypeBuilder
            .create(CrystalGrowthChamberMenu::new, CrystalGrowthChamberBlockEntity.class)
            .build("crystal_growth_chamber");

    public static final MenuType<CrystalGrowthChamberMenu> TIERED_TYPE = MenuTypeBuilder
            .create(CrystalGrowthChamberMenu::new, CrystalGrowthChamberBlockEntity.class)
            .build("tiered_crystal_growth_chamber");

    /**
     * The catalyst slot (its place is in the screen's style).
     */
    public static final SlotSemantic CATALYST = SlotSemantics.register("AE2_GROWTH_CATALYST", false);
    private static final String SET_DAMAGED_MODE = "setDamagedMode";
    private static final String SET_CHARGE_OUTPUT = "setChargeOutput";
    private static final String SET_EXPORT = "setExportToNetwork";
    private static final String SET_REFILL = "setRefillCatalyst";
    private static final String SET_REDSTONE = "setRedstoneMode";
    private static final String SET_PAGE = "setPage";
    /**
     * The larger chambers show their rows in pages.
     */
    public static final int ROWS_PER_PAGE = 6;

    // One field a row of the page: GuiSync needs fields.
    @GuiSync(10)
    public int progress0;
    @GuiSync(11)
    public int progress1;
    @GuiSync(12)
    public int progress2;
    @GuiSync(13)
    public int progress3;
    @GuiSync(14)
    public int progress4;
    @GuiSync(15)
    public int progress5;
    @GuiSync(16)
    public DamagedMode damagedMode = DamagedMode.RECYCLE;
    @GuiSync(17)
    public boolean chargeOutput;
    @GuiSync(18)
    public boolean exportToNetwork;
    @GuiSync(19)
    public boolean refillCatalyst;
    @GuiSync(20)
    public int page;

    public CrystalGrowthChamberMenu(
            MenuType<CrystalGrowthChamberMenu> menuType, int id, Inventory playerInventory,
            CrystalGrowthChamberBlockEntity host) {
        super(menuType, id, playerInventory, host);
        registerClientAction(SET_DAMAGED_MODE, Integer.class, this::setDamagedMode);
        registerClientAction(SET_CHARGE_OUTPUT, Boolean.class, this::setChargeOutput);
        registerClientAction(SET_EXPORT, Boolean.class, this::setExportToNetwork);
        registerClientAction(SET_REFILL, Boolean.class, this::setRefillCatalyst);
        registerClientAction(SET_REDSTONE, Integer.class, this::chooseRedstoneMode);
        registerClientAction(SET_PAGE, Integer.class, this::setPage);

        for (var row = 0; row < host.getRowCount(); row++) {
            var inv = host.getRow(row);
            for (var slot = 0; slot < CrystalGrowthChamberBlockEntity.OUTPUT_SLOT; slot++) {
                var input = new InputSlot(inv, slot);
                var column = slot;
                input.setEmptyTooltip(() -> inputTooltip(inv, column));
                addSlot(input, SlotSemantics.MACHINE_INPUT);
            }
            var output = new OutputSlot(inv, CrystalGrowthChamberBlockEntity.OUTPUT_SLOT, null);
            addSlot(output, SlotSemantics.MACHINE_OUTPUT);
        }
        var catalyst = new CatalystSlot(host.getCatalystInventory());
        catalyst.setEmptyTooltip(this::catalystTooltip);
        addSlot(catalyst, CATALYST);
    }

    /**
     * The recipe a row grows, for what the screen shows of it: the row's own, or else the first one (also for no row:
     * the catalyst slot). Null without any crystal growth recipe.
     */
    @Nullable
    public CrystalGrowthRecipe displayRecipe(@Nullable InternalInventory row) {
        var level = getHost().getLevel();
        if (level == null) {
            return null;
        }
        if (row != null) {
            for (var slot = 0; slot < CrystalGrowthChamberBlockEntity.OUTPUT_SLOT; slot++) {
                var recipe = CrystalGrowthRecipe.find(level, row.getStackInSlot(slot));
                if (recipe != null) {
                    return recipe;
                }
            }
        }
        for (var holder : level.getRecipeManager().byType(AERecipeTypes.CRYSTAL_GROWTH)) {
            return holder.value();
        }
        return null;
    }

    /**
     * An item's name, as its mod translates it (or in English where it does not).
     */
    public static Component name(Item item) {
        return item.getDefaultInstance().getHoverName();
    }

    // What goes in an empty input slot, by the items' own names: the best stages, chipped, damaged, or the base.
    @Nullable
    private List<Component> inputTooltip(InternalInventory row, int column) {
        var recipe = displayRecipe(row);
        if (recipe == null) {
            return null;
        }
        if (column == CrystalGrowthChamberBlockEntity.BASE_SLOT) {
            var base = recipe.base();
            if (base.isEmpty()) {
                return null;
            }
            var lines = new ArrayList<Component>();
            lines.add(GuiText.SlotBase.text(name(base.get())));
            lastStage(recipe)
                    .ifPresent(last -> lines.add(GuiText.SlotBaseHint.text(name(last)).withStyle(ChatFormatting.GRAY)));
            return lines;
        }
        if (column == 0) {
            var flawless = recipe.stage(CrystalGrowthRecipe.FLAWLESS);
            var flawed = recipe.stage(CrystalGrowthRecipe.FLAWED);
            if (flawless.isPresent() && flawed.isPresent()) {
                return List.of(GuiText.SlotBuddingBest.text(name(flawless.get()), name(flawed.get())));
            }
            return flawless.or(() -> flawed).map(item -> List.of(name(item))).orElse(null);
        }
        return recipe.stage(column + 1).map(item -> List.of(name(item))).orElse(null);
    }

    @Nullable
    private List<Component> catalystTooltip() {
        var recipe = displayRecipe(null);
        if (recipe == null || recipe.catalyst().isEmpty()) {
            return null;
        }
        var lines = new ArrayList<Component>();
        lines.add(GuiText.SlotCatalyst.text(name(recipe.catalyst().get())));
        recipe.renewedBase().ifPresent(
                renewed -> lines.add(GuiText.SlotCatalystHint.text(name(renewed)).withStyle(ChatFormatting.GRAY)));
        return lines;
    }

    /**
     * The recipe's last stage, the one that breaks (damaged).
     */
    public static Optional<Item> lastStage(CrystalGrowthRecipe recipe) {
        for (var stage = CrystalGrowthRecipe.DAMAGED; stage > CrystalGrowthRecipe.FLAWLESS; stage--) {
            if (recipe.stage(stage).isPresent()) {
                return recipe.stage(stage);
            }
        }
        return Optional.empty();
    }

    public int getRowCount() {
        return getHost().getRowCount();
    }

    public int getPageCount() {
        return (getRowCount() + ROWS_PER_PAGE - 1) / ROWS_PER_PAGE;
    }

    /**
     * How many rows a page shows.
     */
    public int getVisibleRowCount() {
        return Math.min(getRowCount(), ROWS_PER_PAGE);
    }

    /**
     * From the client, the server follows.
     */
    public void setPage(int newPage) {
        page = Math.clamp(newPage, 0, getPageCount() - 1);
        if (isClientSide()) {
            sendClientAction(SET_PAGE, page);
        }
    }

    @Override
    protected void standardDetectAndSendChanges() {
        if (isServerSide()) {
            var host = getHost();
            progress0 = progressOf(host, page * ROWS_PER_PAGE + 0);
            progress1 = progressOf(host, page * ROWS_PER_PAGE + 1);
            progress2 = progressOf(host, page * ROWS_PER_PAGE + 2);
            progress3 = progressOf(host, page * ROWS_PER_PAGE + 3);
            progress4 = progressOf(host, page * ROWS_PER_PAGE + 4);
            progress5 = progressOf(host, page * ROWS_PER_PAGE + 5);
            damagedMode = host.getDamagedMode();
            chargeOutput = host.isChargeOutput();
            exportToNetwork = host.isExportToNetwork();
            refillCatalyst = host.isRefillCatalyst();
            setRedStoneMode(host.getRedstoneMode());
        }
        super.standardDetectAndSendChanges();
    }

    private static int progressOf(CrystalGrowthChamberBlockEntity host, int row) {
        return row < host.getRowCount() ? host.getProgress(row) : 0;
    }

    /**
     * From the client, the server follows.
     */
    public void setDamagedMode(int mode) {
        var modes = DamagedMode.values();
        var chosen = modes[Math.floorMod(mode, modes.length)];
        if (isClientSide()) {
            sendClientAction(SET_DAMAGED_MODE, chosen.ordinal());
        } else {
            getHost().setDamagedMode(chosen);
        }
        damagedMode = chosen;
    }

    public void setChargeOutput(boolean charge) {
        if (isClientSide()) {
            sendClientAction(SET_CHARGE_OUTPUT, charge);
        } else {
            getHost().setChargeOutput(charge);
        }
        chargeOutput = charge;
    }

    public void setExportToNetwork(boolean export) {
        if (isClientSide()) {
            sendClientAction(SET_EXPORT, export);
        } else {
            getHost().setExportToNetwork(export);
        }
        exportToNetwork = export;
    }

    public void setRefillCatalyst(boolean refill) {
        if (isClientSide()) {
            sendClientAction(SET_REFILL, refill);
        } else {
            getHost().setRefillCatalyst(refill);
        }
        refillCatalyst = refill;
    }

    /**
     * From the client, the server follows; the base menu syncs the mode back ({@link #getRedStoneMode()}).
     */
    public void chooseRedstoneMode(int mode) {
        var modes = RedstoneMode.values();
        var chosen = modes[Math.floorMod(mode, modes.length)];
        if (isClientSide()) {
            sendClientAction(SET_REDSTONE, chosen.ordinal());
        } else {
            getHost().setRedstoneMode(chosen);
        }
        setRedStoneMode(chosen);
    }

    /**
     * The progress of one row, for its progress bar.
     */
    public IProgressProvider rowProgress(int row) {
        return new IProgressProvider() {
            @Override
            public int getCurrentProgress() {
                return switch (row) {
                    case 0 -> progress0;
                    case 1 -> progress1;
                    case 2 -> progress2;
                    case 3 -> progress3;
                    case 4 -> progress4;
                    default -> progress5;
                };
            }

            @Override
            public int getMaxProgress() {
                return CrystalGrowthChamberBlockEntity.MAX_PROGRESS;
            }
        };
    }

    /**
     * A budding block or base slot: takes only what belongs there (the chamber's own rule).
     */
    private class InputSlot extends AppEngSlot {
        InputSlot(InternalInventory inv, int slot) {
            super(inv, slot);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return super.mayPlace(stack) && getHost().canHold(getInventory(), getContainerSlot(), stack);
        }

        // What a player puts in here stays in its row (see CrystalGrowthChamberBlockEntity#shareInputs).
        @Override
        public void setChanged() {
            super.setChanged();
            getHost().markManualRow(getInventory());
        }
    }

    private class CatalystSlot extends AppEngSlot {
        CatalystSlot(InternalInventory inv) {
            super(inv, 0);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return super.mayPlace(stack) && getHost().isCatalyst(stack);
        }
    }

    /**
     * The texts of a damaged mode, for its button: what they break into, by its name.
     */
    public static MutableComponent describe(DamagedMode mode, @Nullable CrystalGrowthRecipe recipe) {
        return switch (mode) {
            case RECYCLE -> GuiText.DamagedRecycle.text(
                    recipe != null && recipe.base().isPresent() ? name(recipe.base().get()) : Component.empty());
            case KEEP -> GuiText.DamagedKeep.text();
            case CONSUME -> GuiText.DamagedConsume.text();
        };
    }
}
