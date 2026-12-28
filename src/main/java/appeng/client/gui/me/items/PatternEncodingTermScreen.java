/*
 * This file is part of Applied Energistics 2.
 * Copyright (c) 2013 - 2014, AlgorithmX2, All rights reserved.
 *
 * Applied Energistics 2 is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Applied Energistics 2 is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Applied Energistics 2.  If not, see <http://www.gnu.org/licenses/lgpl>.
 */

package appeng.client.gui.me.items;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.ChatFormatting;
import org.jetbrains.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

import appeng.api.behaviors.ContainerItemStrategies;
import appeng.api.behaviors.EmptyingAction;
import appeng.api.integrations.mekanism.ChemicalText;
import appeng.api.integrations.mekanism.MekanismSupport;
import appeng.api.config.ActionItems;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.me.common.MEStorageScreen;
import appeng.client.gui.me.common.StackSizeRenderer;
import appeng.client.gui.Icon;
import appeng.client.gui.style.ScreenStyle;
import appeng.client.gui.widgets.ActionButton;
import appeng.client.gui.widgets.IconButton;
import appeng.client.gui.widgets.PatternFacesTabButton;
import appeng.client.gui.widgets.TabButton;
import appeng.core.AEConfig;
import appeng.core.localization.ButtonToolTips;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.core.network.ServerboundPacket;
import appeng.core.network.serverbound.InventoryActionPacket;
import appeng.crafting.pattern.PatternFaces;
import appeng.core.localization.UploadText;
import appeng.helpers.InventoryAction;
import appeng.menu.SlotSemantics;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.parts.encoding.EncodingMode;

public class PatternEncodingTermScreen<C extends PatternEncodingTermMenu> extends MEStorageScreen<C> {
    private final Map<EncodingMode, EncodingModePanel> modePanels = new EnumMap<>(EncodingMode.class);
    private final Map<EncodingMode, TabButton> modeTabButtons = new EnumMap<>(EncodingMode.class);

    private final ActionButton returnPatternButton;
    private final IconButton uploadPatternButton;
    private final ActionButton encodeButton;
    private Boolean sentRestockBlanks;
    @Nullable
    private final PatternFacesTabButton facesTabButton;

    public PatternEncodingTermScreen(C menu, Inventory playerInventory,
            Component title, ScreenStyle style) {
        super(menu, playerInventory, title, style);

        for (var mode : EncodingMode.values()) {
            var panel = switch (mode) {
                case CRAFTING -> new CraftingEncodingPanel(this, widgets);
                case PROCESSING -> new ProcessingEncodingPanel(this, widgets);
                case SMITHING_TABLE -> new SmithingTableEncodingPanel(this, widgets);
                case STONECUTTING -> new StonecuttingEncodingPanel(this, widgets);
            };
            var tabButton = new TabButton(
                    panel.getIcon(),
                    panel.getTabTooltip(),
                    btn -> getMenu().setMode(mode));
            tabButton.setStyle(TabButton.Style.HORIZONTAL);

            var modeIndex = modeTabButtons.size();
            widgets.add("modePanel" + modeIndex, panel);
            widgets.add("modeTabButton" + modeIndex, tabButton);
            modeTabButtons.put(mode, tabButton);
            modePanels.put(mode, panel);
        }

        if (MekanismSupport.isModLoaded()) {
            facesTabButton = new PatternFacesTabButton(btn -> {
                // Turning it on also switches to processing mode, which the faces belong to
                var enable = !menu.isFacesEnabled();
                menu.setMode(EncodingMode.PROCESSING);
                menu.setFacesEnabled(enable);
            });
            widgets.add("patternFacesTab", facesTabButton);
        } else {
            facesTabButton = null;
        }

        var encodeBtn = new ActionButton(ActionItems.ENCODE, act -> menu.encode());
        widgets.add("encodePattern", encodeBtn);
        encodeButton = encodeBtn;

        uploadPatternButton = new IconButton(btn -> menu.requestPatternProviders()) {
            // Half size buttons only shrink their click area, draw this one scaled so it does not cover "encode"
            @Override
            public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partial) {
                if (!visible) {
                    return;
                }
                width = 8;
                height = 8;
                var pose = guiGraphics.pose();
                pose.pushPose();
                pose.translate(getX(), getY(), 0);
                pose.scale(0.5f, 0.5f, 1);
                var background = isHovered() ? Icon.TOOLBAR_BUTTON_BACKGROUND_HOVER : Icon.TOOLBAR_BUTTON_BACKGROUND;
                background.getBlitter().dest(-1, 0, 18, 20).zOffset(2).blit(guiGraphics);
                getIcon().getBlitter().dest(0, 1).zOffset(3).blit(guiGraphics);
                pose.popPose();
            }

            @Override
            protected Icon getIcon() {
                return Icon.ARROW_UP;
            }
        };
        uploadPatternButton.setHalfSize(true);
        uploadPatternButton.setMessage(UploadText.UploadButton.text());

        returnPatternButton = new ActionButton(ActionItems.S_CLOSE, act -> menu.returnEncodedPattern());
        returnPatternButton.setHalfSize(true);
        returnPatternButton.setDisableBackground(true);
        returnPatternButton.setMessage(GuiText.ReturnPattern.text());
    }

    @Override
    public void init() {
        super.init();
        addRenderableWidget(returnPatternButton);
        addRenderableWidget(uploadPatternButton);
    }

    @Override
    protected void updateBeforeRender() {
        super.updateBeforeRender();

        var restockBlanks = AEConfig.instance().isRestockBlankPatterns();
        if (sentRestockBlanks == null || sentRestockBlanks != restockBlanks) {
            sentRestockBlanks = restockBlanks;
            menu.setRestockBlanks(restockBlanks);
        }

        uploadPatternButton.setX(encodeButton.getX() - 10);
        uploadPatternButton.setY(encodeButton.getY() + 4);
        uploadPatternButton.setVisibility(AEConfig.instance().isPatternUploadButton());

        var encodedSlots = menu.getSlots(SlotSemantics.ENCODED_PATTERN);
        if (!encodedSlots.isEmpty()) {
            var slot = encodedSlots.get(0);
            returnPatternButton.setX(leftPos + slot.x + 14);
            returnPatternButton.setY(topPos + slot.y - 6);
            returnPatternButton.setVisibility(AEConfig.instance().isReturnPatternButton()
                    && PatternDetailsHelper.isEncodedPattern(slot.getItem()));
        }

        for (var mode : EncodingMode.values()) {
            var selected = menu.getMode() == mode;
            modeTabButtons.get(mode).setSelected(selected);
            modePanels.get(mode).setVisible(selected);
        }

        if (facesTabButton != null) {
            facesTabButton.setSelected(menu.isFacesEnabled());
        }
    }

    @Override
    public boolean mouseClicked(double xCoord, double yCoord, int btn) {
        if (isOverSearchSuggestions(xCoord, yCoord)) {
            return super.mouseClicked(xCoord, yCoord, btn);
        }

        // Ctrl+click on an input opens the selection of its tag
        if (btn == 0 && hasControlDown() && menu.getCarried().isEmpty()) {
            var slot = this.findSlot(xCoord, yCoord);
            var index = menu.getInputIndex(slot);
            if (index != -1) {
                var stack = GenericStack.fromItemStack(slot.getItem());
                if (stack != null) {
                    switchToScreen(new SelectInputTagScreen<>(this, index, stack.what()));
                    return true;
                }
            }
        }

        // handler for middle mouse button crafting in survival mode
        if (this.minecraft.options.keyPickItem.matchesMouse(btn)) {
            var slot = this.findSlot(xCoord, yCoord);
            if (menu.canModifyAmountForSlot(slot)) {
                var currentStack = GenericStack.fromItemStack(slot.getItem());
                if (currentStack != null) {
                    var screen = new SetProcessingPatternAmountScreen<>(
                            this,
                            currentStack,
                            newStack -> {
                                ServerboundPacket message = new InventoryActionPacket(
                                        InventoryAction.SET_FILTER, slot.index,
                                        GenericStack.wrapInItemStack(newStack));
                                PacketDistributor.sendToServer(message);
                            });
                    switchToScreen(screen);
                    return true;
                }
            }
        }

        return super.mouseClicked(xCoord, yCoord, btn);
    }

    // Left or right click with an empty cursor on a filled processing input changes its insertion face
    @Override
    protected void slotClicked(Slot slot, int slotIdx, int mouseButton, ClickType clickType) {
        if (menu.isFacesEnabled() && clickType == ClickType.PICKUP && (mouseButton == 0 || mouseButton == 1)
                && menu.getCarried().isEmpty() && slot != null && slot.hasItem()) {
            var index = menu.getInputIndex(slot);
            if (index != -1) {
                menu.setInputFace(index, PatternFaces.cycle(menu.getInputFace(index), mouseButton == 1));
                return;
            }
        }
        super.slotClicked(slot, slotIdx, mouseButton, clickType);
    }

    /**
     * When in processing mode, show a hint in the tooltip that middle-click will open the amount entry dialog.
     */
    @Override
    protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
        if (this.menu.getCarried().isEmpty() && menu.canModifyAmountForSlot(this.hoveredSlot)
                && !isOverSearchSuggestions(x, y)) {
            var itemTooltip = new ArrayList<>(getTooltipFromContainerItem(this.hoveredSlot.getItem()));
            var unwrapped = GenericStack.fromItemStack(this.hoveredSlot.getItem());
            if (unwrapped != null) {
                itemTooltip.add(Tooltips.getAmountTooltip(ButtonToolTips.Amount, unwrapped));
            }
            itemTooltip.add(Tooltips.getSetAmountTooltip());
            addInputTagLines(this.hoveredSlot, itemTooltip);
            drawTooltip(guiGraphics, x, y, itemTooltip);
        } else {
            super.renderTooltip(guiGraphics, x, y);
        }
    }

    @Override
    protected EmptyingAction getEmptyingAction(Slot slot, ItemStack carried) {
        // Since the crafting matrix and output slot are not backed by a config inventory, the default behavior
        // does not work out of the box.
        if (menu.isProcessingPatternSlot(slot)) {
            // See if we should offer the left-/right-click differentiation for setting a different filter
            var emptyingAction = ContainerItemStrategies.getEmptyingAction(carried);
            if (emptyingAction != null) {
                return emptyingAction;
            }
        }

        return super.getEmptyingAction(slot, carried);
    }

    @Override
    public void renderSlot(GuiGraphics guiGraphics, Slot s) {
        super.renderSlot(guiGraphics, s);

        var inputIndex = menu.getInputIndex(s);
        if (inputIndex != -1 && s.hasItem() && menu.getInputTags().containsKey(inputIndex)) {
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(0, 0, 100);
            StackSizeRenderer.renderSizeLabel(guiGraphics, this.font, s.x, s.y - 11, "#", false);
            poseStack.popPose();
        }

        if (inputIndex != -1 && s.hasItem() && menu.isFacesEnabled()
                && menu.getInputFace(inputIndex) != PatternFaces.NONE) {
            var direction = PatternFaces.direction(menu.getInputFace(inputIndex));
            var letter = direction.getName().substring(0, 1).toUpperCase(Locale.ROOT);
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(0, 0, 200);
            guiGraphics.drawString(this.font, letter, s.x, s.y, 0xFF7CE30B, true);
            poseStack.popPose();
        }

        if (shouldShowCraftableIndicatorForSlot(s)) {
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(0, 0, 100); // Items are rendered with offset of 100, offset text too.
            StackSizeRenderer.renderSizeLabel(guiGraphics, this.font, s.x - 11, s.y - 11, "+", false);
            poseStack.popPose();
        }
    }

    @Override
    protected List<Component> getTooltipFromContainerItem(ItemStack stack) {
        var lines = super.getTooltipFromContainerItem(stack);

        // Append an indication to the tooltip that the item is craftable
        if (hoveredSlot != null && shouldShowCraftableIndicatorForSlot(hoveredSlot)) {
            lines = new ArrayList<>(lines); // Ensures we're not modifying a cached copy
            lines.add(ButtonToolTips.Craftable.text().withStyle(ChatFormatting.DARK_GRAY));
        }

        // The tooltip of processing slots adds these lines itself
        if (hoveredSlot != null && !menu.canModifyAmountForSlot(hoveredSlot)
                && menu.getInputIndex(hoveredSlot) != -1) {
            lines = new ArrayList<>(lines);
            addInputTagLines(hoveredSlot, lines);
        }

        return lines;
    }

    private void addInputTagLines(Slot slot, List<Component> lines) {
        var index = menu.getInputIndex(slot);
        if (index == -1 || !slot.hasItem()) {
            return;
        }
        var tag = menu.getInputTags().get(index);
        if (tag != null) {
            lines.add(GuiText.PatternTooltipTag.text().append(": #" + tag).withStyle(ChatFormatting.GOLD));
        }
        lines.add(GuiText.InputTagHint.text().withStyle(ChatFormatting.DARK_GRAY));
        if (menu.isFacesEnabled()) {
            lines.add(ChemicalText.InsertionFace.text(faceName(menu.getInputFace(index)))
                    .withStyle(ChatFormatting.GREEN));
            lines.add(ChemicalText.InsertionFaceHint.text().withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    private static Component faceName(int face) {
        if (face == PatternFaces.NONE) {
            return ChemicalText.FaceAny.text();
        }
        return switch (PatternFaces.direction(face)) {
            case DOWN -> ChemicalText.FaceDown.text();
            case UP -> ChemicalText.FaceUp.text();
            case NORTH -> ChemicalText.FaceNorth.text();
            case SOUTH -> ChemicalText.FaceSouth.text();
            case WEST -> ChemicalText.FaceWest.text();
            case EAST -> ChemicalText.FaceEast.text();
        };
    }

    private boolean shouldShowCraftableIndicatorForSlot(Slot s) {
        // Mark inputs for patterns for which the grid already has a pattern
        var semantic = menu.getSlotSemantic(s);
        if (semantic == SlotSemantics.CRAFTING_GRID
                || semantic == SlotSemantics.PROCESSING_INPUTS
                || semantic == SlotSemantics.SMITHING_TABLE_ADDITION
                || semantic == SlotSemantics.SMITHING_TABLE_BASE
                || semantic == SlotSemantics.SMITHING_TABLE_TEMPLATE
                || semantic == SlotSemantics.STONECUTTING_INPUT) {
            var slotContent = GenericStack.fromItemStack(s.getItem());
            if (slotContent == null) {
                return false;
            }

            return repo.isCraftable(slotContent.what());
        }
        return false;
    }

    @Override
    public void onClose() {
        if (AEConfig.instance().isClearGridOnClose()) {
            this.getMenu().clear();
        }
        super.onClose();
    }
}
