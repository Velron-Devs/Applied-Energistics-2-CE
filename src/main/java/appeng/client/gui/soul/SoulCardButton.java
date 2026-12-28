/*
 * Ported from ME Soul Card (https://github.com/enzobocalon/me-soul-card) by enzobocalon (Yrley).
 * Licensed under the GNU Lesser General Public License v2.1, see META-INF/licenses/MESoulCard.txt.
 */

package appeng.client.gui.soul;

import java.util.List;
import java.util.function.IntConsumer;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

import appeng.api.integrations.industrialforegoingsouls.SoulDistributor;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.Icon;
import appeng.client.gui.widgets.IconButton;
import appeng.core.definitions.soul.SoulCardModule;
import appeng.helpers.soul.AccelerationStatus;

/** Cycles the multiplier of an installed Soul Card. Hidden while there is none. */
public class SoulCardButton extends IconButton {
    private final IntConsumer onChange;
    private int multiplier = 1;
    private AccelerationStatus status = AccelerationStatus.IDLE;

    public SoulCardButton(IntConsumer onChange) {
        super(button -> ((SoulCardButton) button).cycle());
        this.onChange = onChange;
        setVisibility(false);
    }

    /**
     * @param statusId Ordinal of the {@link AccelerationStatus}, or -1 without a card.
     */
    public void setState(int statusId, int multiplier) {
        setVisibility(statusId >= 0);
        if (statusId >= 0) {
            this.status = AccelerationStatus.values()[statusId];
            this.multiplier = multiplier;
        }
    }

    private void cycle() {
        var reverse = Minecraft.getInstance().screen instanceof AEBaseScreen<?> screen
                && screen.isHandlingRightClick();
        multiplier = 1 + Math.floorMod(multiplier - 1 + (reverse ? -1 : 1), SoulDistributor.MAX_MULTIPLIER);
        onChange.accept(multiplier);
    }

    @Override
    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partial) {
        super.renderWidget(guiGraphics, mouseX, mouseY, partial);
        if (visible) {
            var font = Minecraft.getInstance().font;
            var text = Integer.toString(multiplier);
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(0, 0, 300);
            guiGraphics.drawString(font, text, getX() + 16 - font.width(text), getY() + (isHovered() ? 10 : 9),
                    0xFFFFFF);
            guiGraphics.pose().popPose();
        }
    }

    @Override
    protected Icon getIcon() {
        return null;
    }

    @Override
    protected Item getItemOverlay() {
        var card = SoulCardModule.card();
        return card != null ? card.asItem() : null;
    }

    @Override
    public List<Component> getTooltipMessage() {
        var color = switch (status) {
            case ACTIVE -> ChatFormatting.GREEN;
            case NO_SOULS, OCCUPIED -> ChatFormatting.GOLD;
            default -> ChatFormatting.GRAY;
        };
        return List.of(Component.literal(multiplier + "x | ").append(status.text().text().withStyle(color)));
    }
}
