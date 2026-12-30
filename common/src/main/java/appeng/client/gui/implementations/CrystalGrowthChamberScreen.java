package appeng.client.gui.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jetbrains.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.block.tiers.TieredGrowthChamberBlock;
import appeng.blockentity.misc.ChargerBlockEntity;
import appeng.blockentity.misc.ChargerRecipes;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity;
import appeng.blockentity.misc.CrystalGrowthChamberBlockEntity.DamagedMode;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.tiers.PageButton;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.ProgressBar;
import appeng.client.gui.widgets.SettingToggleButton;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.core.localization.TierText;
import appeng.menu.SlotSemantics;
import appeng.menu.implementations.CrystalGrowthChamberMenu;
import appeng.menu.slot.AppEngSlot;
import appeng.recipes.AERecipeTypes;
import appeng.recipes.handlers.CrystalGrowthRecipe;

/**
 * Shows one line for each row. Empty slots faintly show what goes in them.
 */
public class CrystalGrowthChamberScreen extends UpgradeableScreen<CrystalGrowthChamberMenu> {
    /**
     * Where the rows are in the texture.
     */
    private static final int TOP = 18;
    private static final int ROW = 20;
    private static final int[] INPUTS = { 10, 30, 50, 70 };
    private static final int OUTPUT = 120;
    // The empty slots' faint items: the slot's colour over them.
    private static final int GHOST_COVER = 0xB0ADB0C4;

    private final List<ProgressBar> progressBars = new ArrayList<>();
    private final SettingToggleButton<RedstoneMode> redstoneMode;
    @Nullable
    private PageButton previous;
    @Nullable
    private PageButton next;

    public CrystalGrowthChamberScreen(
            CrystalGrowthChamberMenu menu, Inventory playerInventory, Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);
        for (var row = 0; row < menu.getVisibleRowCount(); row++) {
            var bar = new ProgressBar(
                    menu.rowProgress(row), style.getImage("progressBar"), ProgressBar.Direction.VERTICAL);
            widgets.add("progress" + row, bar);
            progressBars.add(bar);
        }
        if (menu.getPageCount() > 1) {
            previous = addToLeftToolbar(PageButton.previous(() -> menu.setPage(menu.page - 1)));
            next = addToLeftToolbar(PageButton.next(() -> menu.setPage(menu.page + 1)));
        }
        if (menu.getHost().getBlockState().getBlock() instanceof TieredGrowthChamberBlock block) {
            setTextContent(TEXT_ID_DIALOG_TITLE, title.getString().isEmpty() ? block.getName() : title);
        }
        addToLeftToolbar(new DamagedModeButton());
        addToLeftToolbar(new ChargeButton());
        addToLeftToolbar(new ExportButton());
        addToLeftToolbar(new RefillButton());
        // Without the pulse mode, since a chamber works on its own time
        redstoneMode = addToLeftToolbar(new SettingToggleButton<>(
                Settings.REDSTONE_CONTROLLED,
                RedstoneMode.IGNORE,
                mode -> mode != RedstoneMode.SIGNAL_PULSE,
                (button, backwards) -> menu.chooseRedstoneMode(button.getNextValue(backwards).ordinal())));
    }

    @Override
    protected void init() {
        super.init();
        placeRows();
    }

    private void placeRows() {
        // One line a row: the style can only lay a semantic's slots out as one grid.
        var inputs = menu.getSlots(SlotSemantics.MACHINE_INPUT);
        var outputs = menu.getSlots(SlotSemantics.MACHINE_OUTPUT);
        for (var row = 0; row < menu.getRowCount(); row++) {
            for (var column = 0; column < INPUTS.length; column++) {
                var slot = inputs.get(row * INPUTS.length + column);
                slot.x = INPUTS[column];
                slot.y = TOP + row % CrystalGrowthChamberMenu.ROWS_PER_PAGE * ROW;
                show(slot, row);
            }
            var output = outputs.get(row);
            output.x = OUTPUT;
            output.y = TOP + row % CrystalGrowthChamberMenu.ROWS_PER_PAGE * ROW;
            show(output, row);
        }
    }

    private void show(Slot slot, int row) {
        if (slot instanceof AppEngSlot appEngSlot) {
            appEngSlot.setActive(row / CrystalGrowthChamberMenu.ROWS_PER_PAGE == menu.page);
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY != 0 && menu.getPageCount() > 1 && getSlotUnderMouse() == null) {
            menu.setPage(menu.page + (scrollY > 0 ? -1 : 1));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();
        redstoneMode.set(menu.getRedStoneMode());
        redstoneMode.setVisibility(menu.hasUpgrade(AEItems.REDSTONE_CARD));
        if (previous != null && next != null) {
            placeRows();
            previous.active = menu.page > 0;
            next.active = menu.page < menu.getPageCount() - 1;
            setTextContent("page", TierText.Page.text(menu.page + 1, menu.getPageCount()));
        }
        for (var row = 0; row < progressBars.size(); row++) {
            var progress = menu.rowProgress(row);
            progressBars.get(row).setFullMsg(
                    Component.literal(progress.getCurrentProgress() * 100 / progress.getMaxProgress() + "%"));
        }
    }

    @Override
    public void drawBG(
            GuiGraphics guiGraphics, int offsetX, int offsetY, int mouseX, int mouseY, float partialTicks) {
        super.drawBG(guiGraphics, offsetX, offsetY, mouseX, mouseY, partialTicks);
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }

        var inputs = menu.getSlots(SlotSemantics.MACHINE_INPUT);
        var outputs = menu.getSlots(SlotSemantics.MACHINE_OUTPUT);
        CrystalGrowthRecipe anyRecipe = null;
        var firstRow = menu.page * CrystalGrowthChamberMenu.ROWS_PER_PAGE;
        for (var row = firstRow; row < Math.min(menu.getRowCount(),
                firstRow + CrystalGrowthChamberMenu.ROWS_PER_PAGE); row++) {
            var rowSlots = inputs.subList(row * INPUTS.length, (row + 1) * INPUTS.length);
            var recipe = recipeOf(level, rowSlots);
            if (recipe != null) {
                anyRecipe = recipe;
            } else {
                recipe = firstRecipe(level);
            }
            if (recipe == null) {
                continue;
            }
            for (var column = 0; column < INPUTS.length; column++) {
                ghost(guiGraphics, offsetX, offsetY, rowSlots.get(column), ghostItem(recipe, column));
            }
            ghost(guiGraphics, offsetX, offsetY, outputs.get(row), output(level, recipe));
        }

        var catalysts = menu.getSlots(CrystalGrowthChamberMenu.CATALYST);
        var recipe = anyRecipe != null ? anyRecipe : firstRecipe(level);
        if (recipe != null && !catalysts.isEmpty()) {
            var catalyst = recipe.catalyst().map(ItemStack::new).orElse(ItemStack.EMPTY);
            ghost(guiGraphics, offsetX, offsetY, catalysts.get(0), catalyst);
        }
    }

    @Nullable
    private static CrystalGrowthRecipe recipeOf(Level level, List<Slot> row) {
        for (var slot : row) {
            var recipe = CrystalGrowthRecipe.find(level, slot.getItem());
            if (recipe != null) {
                return recipe;
            }
        }
        return null;
    }

    @Nullable
    private static CrystalGrowthRecipe firstRecipe(Level level) {
        for (var holder : level.getRecipeManager().byType(AERecipeTypes.CRYSTAL_GROWTH)) {
            return holder.value();
        }
        return null;
    }

    // What goes in a row's input slot: the best stage of its slot (flawless before flawed), or the base.
    private static ItemStack ghostItem(CrystalGrowthRecipe recipe, int column) {
        if (column == CrystalGrowthChamberBlockEntity.BASE_SLOT) {
            return recipe.base().map(ItemStack::new).orElse(ItemStack.EMPTY);
        }
        var stage = column == 0 ? CrystalGrowthRecipe.FLAWLESS : column + 1;
        var item = recipe.stage(stage);
        if (item.isEmpty() && column == 0) {
            item = recipe.stage(CrystalGrowthRecipe.FLAWED);
        }
        return item.map(ItemStack::new).orElse(ItemStack.EMPTY);
    }

    // The crystal, charged when the chamber charges its output and AE2's charger has a recipe for it.
    private ItemStack output(Level level, CrystalGrowthRecipe recipe) {
        var crystal = recipe.getResultItem().copy();
        if (menu.chargeOutput) {
            var charged = ChargerRecipes.findRecipe(level, crystal);
            if (charged != null) {
                return charged.getResultItem();
            }
        }
        return crystal;
    }

    private static void ghost(
            GuiGraphics guiGraphics, int offsetX, int offsetY, Slot slot, ItemStack item) {
        if (!slot.getItem().isEmpty() || item.isEmpty()) {
            return;
        }
        var x = offsetX + slot.x;
        var y = offsetY + slot.y;
        guiGraphics.renderItem(item, x, y);
        guiGraphics.fill(x, y, x + 16, y + 16, GHOST_COVER);
    }

    /**
     * What becomes of the damaged blocks: broken into the base, kept, or used up.
     */
    private class DamagedModeButton extends IconButton {
        DamagedModeButton() {
            super(btn -> menu.setDamagedMode(menu.damagedMode.ordinal() + 1));
        }

        @Override
        protected @Nullable Icon getIcon() {
            return switch (menu.damagedMode) {
                case RECYCLE -> null;
                case KEEP -> Icon.LOCKED;
                case CONSUME -> Icon.CONDENSER_OUTPUT_TRASH;
            };
        }

        @Override
        protected @Nullable Item getItemOverlay() {
            return menu.damagedMode == DamagedMode.RECYCLE ? AEBlocks.QUARTZ_BLOCK.asItem() : null;
        }

        @Override
        public List<Component> getTooltipMessage() {
            // Named after the recipe's last stage (AE2's own name for it).
            var recipe = menu.displayRecipe(null);
            var title = Optional.ofNullable(recipe)
                    .flatMap(CrystalGrowthChamberMenu::lastStage)
                    .map(CrystalGrowthChamberMenu::name)
                    .orElse(Component.empty());
            return List.of(
                    title, CrystalGrowthChamberMenu.describe(menu.damagedMode, recipe).withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * Whether the crystals come out charged.
     */
    private class ChargeButton extends IconButton {
        ChargeButton() {
            super(btn -> menu.setChargeOutput(!menu.chargeOutput));
        }

        @Override
        protected @Nullable Icon getIcon() {
            return null;
        }

        @Override
        protected Item getItemOverlay() {
            return menu.chargeOutput
                    ? AEItems.CERTUS_QUARTZ_CRYSTAL_CHARGED.asItem()
                    : AEItems.CERTUS_QUARTZ_CRYSTAL.asItem();
        }

        @Override
        public List<Component> getTooltipMessage() {
            var level = Minecraft.getInstance().level;
            var recipe = menu.displayRecipe(null);
            var crystal = level == null || recipe == null
                    ? Component.empty()
                    : output(level, recipe).getHoverName();
            var state = menu.chargeOutput
                    ? GuiText.ChargeOutputOn.text(crystal, ChargerBlockEntity.POWER_MAXIMUM_AMOUNT)
                    : GuiText.ChargeOutputOff.text(crystal);
            return List.of(GuiText.ChargeOutput.text(), state.withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * Whether the crystals go into the ME network, in the words of AE2's auto-export.
     */
    private class ExportButton extends IconButton {
        ExportButton() {
            super(btn -> menu.setExportToNetwork(!menu.exportToNetwork));
        }

        @Override
        protected Icon getIcon() {
            return menu.exportToNetwork ? Icon.AUTO_EXPORT_ON : Icon.AUTO_EXPORT_OFF;
        }

        @Override
        public List<Component> getTooltipMessage() {
            var state = menu.exportToNetwork ? ButtonToolTips.AutoExportOn : ButtonToolTips.AutoExportOff;
            return List.of(ButtonToolTips.AutoExport.text(), state.text().withStyle(ChatFormatting.GRAY));
        }
    }

    /**
     * Whether the catalyst slot is kept full from the ME network (an export bus does that much).
     */
    private class RefillButton extends IconButton {
        RefillButton() {
            super(btn -> menu.setRefillCatalyst(!menu.refillCatalyst));
        }

        @Override
        protected @Nullable Icon getIcon() {
            return menu.refillCatalyst ? null : Icon.INVALID;
        }

        @Override
        protected @Nullable Item getItemOverlay() {
            return menu.refillCatalyst ? AEParts.EXPORT_BUS.asItem() : null;
        }

        @Override
        public List<Component> getTooltipMessage() {
            var recipe = menu.displayRecipe(null);
            var catalyst = Optional.ofNullable(recipe)
                    .flatMap(CrystalGrowthRecipe::catalyst)
                    .map(CrystalGrowthChamberMenu::name)
                    .orElse(Component.empty());
            var state = menu.refillCatalyst
                    ? GuiText.RefillCatalystOn.text(catalyst)
                    : GuiText.RefillCatalystOff.text();
            return List.of(GuiText.RefillCatalyst.text(), state.withStyle(ChatFormatting.GRAY));
        }
    }
}
