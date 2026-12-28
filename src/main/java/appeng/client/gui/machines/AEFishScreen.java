package appeng.client.gui.machines;

import appeng.core.AppEng;

import appeng.menu.machines.AEFishMenu;

import appeng.blockentity.machines.AEFishBlockEntity;

import appeng.helpers.machines.OutputSide;

import appeng.client.gui.Icon;
import appeng.core.localization.ButtonToolTips;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.ChatFormatting;
import net.neoforged.fml.ModList;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class AEFishScreen extends AbstractContainerScreen<AEFishMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            AppEng.MOD_ID, "textures/guis/machines/fish.png");
    private static final int TEXTURE_SIZE = 256;
    private static final int TOOLBAR_WIDTH = 24;
    private static final int TOOLBAR_HEIGHT = 44;
    private static final int PANEL_COLOR = 0xffcbccd4;
    private static final int BORDER_COLOR = 0xff413f54;
    private static final int LIGHT_COLOR = 0xfff2f2f2;
    private final List<AltarIconButton> iconButtons = new ArrayList<>();
    private AltarIconButton outputConfigurationButton;
    private boolean configurationOpen;

    public AEFishScreen(AEFishMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        imageWidth = AEFishMenu.IMAGE_WIDTH;
        imageHeight = AEFishMenu.IMAGE_HEIGHT;
    }

    @Override
    protected void init() {
        super.init();
        iconButtons.clear();
        outputConfigurationButton = null;
        menu.setConfigurationOpen(configurationOpen);
        if (configurationOpen) {
            addIcon(leftPos + 152, topPos + 6,
                    () -> Component.translatable("gui.ae2.machines.return"),
                    button -> changePage(false), () -> false, null, GuiIconSprites.RETURN);
            addSide(OutputSide.TOP, 80, 36);
            addSide(OutputSide.LEFT, 44, 72);
            addSide(OutputSide.FRONT, 80, 72);
            addSide(OutputSide.RIGHT, 116, 72);
            addSide(OutputSide.BOTTOM, 80, 108);
            addSide(OutputSide.BACK, 116, 108);
        } else {
            addIcon(leftPos - 20, topPos + 4,
                    () -> ButtonToolTips.OpenGuide.text(), button -> MachineGuides.open(minecraft.player),
                    () -> false, () -> Icon.HELP, null);
            addIcon(leftPos - 20, topPos + 24, this::autoExportDescription,
                    button -> sendSetting(AEFishMenu.TOGGLE_AUTO_EXPORT),
                    menu::isAutoExportEnabled,
                    () -> menu.isAutoExportEnabled() ? Icon.AUTO_EXPORT_ON : Icon.AUTO_EXPORT_OFF, null);
            for (int filter = 1; filter <= 3; filter++) {
                final int selected = filter;
                addIcon(leftPos + 60 + (filter - 1) * 20, topPos + 113,
                        () -> Component.translatable("gui.ae2.machines.fish.mode." + selected),
                        button -> sendSetting(AEFishMenu.MODE_START + selected),
                        () -> menu.mode() == selected, null, null);
            }
            addIcon(leftPos + 120, topPos + 113,
                    () -> Component.translatable("gui.ae2.machines.fish.block_unstackable"),
                    button -> sendSetting(AEFishMenu.TOGGLE_BLOCK_UNSTACKABLE),
                    menu::isBlockingUnstackable, null, null);
            outputConfigurationButton = addIcon(leftPos - 20, topPos + 44,
                    () -> Component.translatable("gui.ae2.machines.output_configuration"),
                    button -> changePage(true), () -> false, null, GuiIconSprites.DIRECTION);
        }
        updateOutputConfiguration();
    }

    private AltarIconButton addIcon(int x, int y, Supplier<Component> description,
            net.minecraft.client.gui.components.Button.OnPress onPress, BooleanSupplier selected,
            Supplier<Icon> aeIcon, GuiIconSprites projectIcon) {
        AltarIconButton button = new AltarIconButton(x, y, description, onPress, selected, aeIcon, projectIcon);
        iconButtons.add(button);
        return addRenderableWidget(button);
    }

    private void addSide(OutputSide side, int x, int y) {
        addIcon(leftPos + x, topPos + y, () -> Component.translatable(
                        "gui.ae2.machines.output_side." + side.name().toLowerCase(Locale.ROOT)),
                button -> sendSetting(side.buttonId()), () -> menu.isOutputSideEnabled(side), null, null);
    }

    private Component autoExportDescription() {
        return Component.empty().append(ButtonToolTips.AutoExport.text()).append("\n")
                .append(menu.isAutoExportEnabled()
                        ? ButtonToolTips.AutoExportOn.text() : ButtonToolTips.AutoExportOff.text());
    }

    private void sendSetting(int buttonId) {
        if (minecraft != null && minecraft.gameMode != null) {
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, buttonId);
        }
    }

    private void changePage(boolean open) {
        if (open && !menu.isAutoExportEnabled()) {
            return;
        }
        configurationOpen = open;
        sendSetting(open ? AEFishMenu.CONFIGURATION_PAGE : AEFishMenu.MAIN_PAGE);
        setFocused(null);
        clearWidgets();
        init();
    }

    private void updateOutputConfiguration() {
        boolean autoExportEnabled = menu.isAutoExportEnabled();
        if (configurationOpen && !autoExportEnabled) {
            changePage(false);
        }
        if (outputConfigurationButton != null) {
            outputConfigurationButton.visible = autoExportEnabled;
            outputConfigurationButton.active = autoExportEnabled;
        }
    }

    private int toolbarHeight() {
        return menu.isAutoExportEnabled() ? TOOLBAR_HEIGHT + 20 : TOOLBAR_HEIGHT;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        // Atlas sprites at x >= 176 are sampled into the panel only.
        graphics.blit(TEXTURE, leftPos, topPos, 0.0F, 0.0F,
                imageWidth, imageHeight, TEXTURE_SIZE, TEXTURE_SIZE);
        if (configurationOpen) {
            // Reuse the supplied panel border, clearing only its interior on this page.
            graphics.fill(leftPos + 2, topPos + 2, leftPos + imageWidth - 2,
                    topPos + imageHeight - 3, PANEL_COLOR);
        } else {
            drawProgress(graphics);
            int toolbarHeight = toolbarHeight();
            graphics.fill(leftPos - TOOLBAR_WIDTH, topPos, leftPos, topPos + toolbarHeight, BORDER_COLOR);
            graphics.fill(leftPos - TOOLBAR_WIDTH + 1, topPos + 1,
                    leftPos, topPos + toolbarHeight - 1, LIGHT_COLOR);
            graphics.fill(leftPos - TOOLBAR_WIDTH + 2, topPos + 2,
                    leftPos, topPos + toolbarHeight - 2, PANEL_COLOR);
            drawUpgradePanel(graphics);
        }
    }

    private void drawProgress(GuiGraphics graphics) {
        int filled = (int) (24 * menu.getProcessingProgress());
        if (filled <= 0) return;
        graphics.enableScissor(leftPos + 76, topPos + 102 - filled, leftPos + 100, topPos + 102);
        graphics.pose().pushPose();
        graphics.pose().translate(leftPos + 76, topPos + 78, 0);
        graphics.pose().scale(1.5F, 1.5F, 1);
        graphics.renderItem(new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.FISHING_ROD), 0, 0);
        graphics.pose().popPose();
        graphics.disableScissor();
    }

    private void drawUpgradePanel(GuiGraphics graphics) {
        int x = leftPos + imageWidth;
        int y = topPos;
        int width = AEFishMenu.UPGRADE_PANEL_WIDTH;
        int height = UpgradePanel.height(menu);
        if (height == 0) return;
        graphics.fill(x, y, x + width, y + height, BORDER_COLOR);
        graphics.fill(x, y + 1, x + width - 1, y + height - 1, LIGHT_COLOR);
        graphics.fill(x, y + 2, x + width - 2, y + height - 2, PANEL_COLOR);
        UpgradePanel.drawSlots(graphics, menu, leftPos, topPos);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        if (configurationOpen) {
            graphics.drawString(font, Component.translatable("gui.ae2.machines.output_configuration"),
                    8, 9, BORDER_COLOR, false);
            drawSideLabel(graphics, OutputSide.TOP, 88, 56);
            drawSideLabel(graphics, OutputSide.LEFT, 52, 92);
            drawSideLabel(graphics, OutputSide.FRONT, 88, 92);
            drawSideLabel(graphics, OutputSide.RIGHT, 124, 92);
            drawSideLabel(graphics, OutputSide.BOTTOM, 88, 128);
            drawSideLabel(graphics, OutputSide.BACK, 124, 128);
        }
    }

    private void drawSideLabel(GuiGraphics graphics, OutputSide side, int centerX, int y) {
        Component label = Component.translatable(
                "gui.ae2.machines.output_side." + side.name().toLowerCase(Locale.ROOT));
        graphics.drawString(font, label, centerX - font.width(label) / 2, y, BORDER_COLOR, false);
    }

    @Override
    protected boolean hasClickedOutside(double mouseX, double mouseY, int left, int top, int button) {
        if (!configurationOpen && mouseX >= left + imageWidth
                && mouseX < left + imageWidth + AEFishMenu.UPGRADE_PANEL_WIDTH
                && mouseY >= top && mouseY < top + UpgradePanel.height(menu)) {
            return false;
        }
        if (configurationOpen || mouseX >= left - TOOLBAR_WIDTH && mouseX < left
                && mouseY >= top && mouseY < top + toolbarHeight()) {
            return false;
        }
        return super.hasClickedOutside(mouseX, mouseY, left, top, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        boolean wasButtonPress = false;
        for (AltarIconButton iconButton : iconButtons) {
            wasButtonPress |= iconButton.releasePress();
        }
        if (wasButtonPress) {
            setDragging(false);
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public void onClose() {
        if (configurationOpen) {
            changePage(false);
        } else {
            super.onClose();
        }
    }

    @Override
    public void removed() {
        menu.setConfigurationOpen(false);
        super.removed();
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        if (!configurationOpen && hoveredSlot != null
                && hoveredSlot.index >= AEFishMenu.UPGRADE_MENU_START
                && hoveredSlot.index < AEFishMenu.UPGRADE_MENU_START + AEFishBlockEntity.UPGRADE_COUNT) {
            List<Component> lines = new ArrayList<>();
            if (hoveredSlot.hasItem() && menu.getCarried().isEmpty()) {
                lines.addAll(getTooltipFromContainerItem(hoveredSlot.getItem()));
                lines.add(Component.empty());
            }
            lines.add(Component.translatable("gui.ae2.machines.available_upgrades"));
            lines.add(Component.translatable("gui.ae2.machines.upgrade_limit",
                    Component.translatable("item.ae2.speed_card"), AEFishBlockEntity.UPGRADE_COUNT)
                    .withStyle(ChatFormatting.GRAY));
            graphics.renderComponentTooltip(font, lines, mouseX, mouseY);
            return;
        }
        super.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        updateOutputConfiguration();
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
        if (!configurationOpen && isHovering(76, 78, 24, 24, mouseX, mouseY)) {
            graphics.renderTooltip(font, Component.translatable(
                    "gui.ae2.machines.progress", (int) (100 * menu.getProcessingProgress())), mouseX, mouseY);
        }
    }
}
