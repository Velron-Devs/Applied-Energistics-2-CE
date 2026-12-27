/*
 * Armor slots and player preview are based on AE2 Wireless Terminal Library by mari_023 (MIT License).
 */
package appeng.client.gui.me.wireless;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;

import appeng.client.gui.me.items.CraftingTermScreen;
import appeng.client.gui.style.Blitter;
import appeng.client.gui.style.ScreenStyle;
import appeng.core.AppEng;
import appeng.menu.me.items.WirelessCraftingTermMenu;
import appeng.menu.me.wireless.ArmorSlot;

public class WirelessCraftingTermScreen extends CraftingTermScreen<WirelessCraftingTermMenu> {

    public WirelessCraftingTermScreen(WirelessCraftingTermMenu menu, Inventory playerInventory, Component title,
            ScreenStyle style) {
        super(menu, playerInventory, title, style);
        widgets.add("player", new PlayerPreview(Minecraft.getInstance().player));
    }

    @Override
    public void renderSlot(GuiGraphics guiGraphics, Slot slot) {
        if (slot instanceof ArmorSlot armorSlot && !slot.hasItem()) {
            int row = switch (armorSlot.getEquipmentSlot()) {
                case HEAD -> 0;
                case CHEST -> 1;
                case LEGS -> 2;
                case FEET -> 3;
                default -> 4;
            };
            Blitter.texture(AppEng.makeId("textures/wtlib/guis/icons.png"), 128, 128)
                    .src(112, row * 16, 16, 16)
                    .dest(slot.x, slot.y)
                    .opacity(0.4f)
                    .blit(guiGraphics);
        }
        super.renderSlot(guiGraphics, slot);
    }

    private static class PlayerPreview extends AbstractWidget {
        private final LivingEntity entity;

        PlayerPreview(LivingEntity entity) {
            super(0, 0, 0, 0, Component.empty());
            this.entity = entity;
        }

        @Override
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(guiGraphics, getX(), getY(), getX() + 46,
                    getY() + 70, 30, 0.0625F, mouseX, mouseY, entity);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput narration) {
        }
    }
}
