package appeng.integration.modules.mekanism;

import java.util.ArrayList;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRenderHandler;
import appeng.api.client.AEKeyRendering;
import appeng.client.gui.style.Blitter;
import appeng.util.Platform;

/**
 * Client only.
 */
public final class ChemicalRendering implements AEKeyRenderHandler<ChemicalKey> {

    public static void init() {
        AEKeyRendering.register(ChemicalKeyType.TYPE, ChemicalKey.class, new ChemicalRendering());
    }

    @Override
    public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, ChemicalKey what) {
        var stack = what.getStack();

        Blitter.sprite(minecraft.getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(stack.getChemical().getIcon()))
                .colorRgb(stack.getChemicalTint())
                // Most of these textures have transparency, but we want an opaque slot
                .blending(false)
                .dest(x, y, 16, 16)
                .blit(guiGraphics);
    }

    @Override
    public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, ChemicalKey what, float scale,
            int combinedLight, Level level) {
        var stack = what.getStack();
        var color = stack.getChemicalTint() | 0xFF000000;
        var sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                .apply(stack.getChemical().getIcon());

        poseStack.pushPose();
        // Push it out of the block face a bit to avoid z-fighting
        poseStack.translate(0, 0, 0.01f);

        var buffer = buffers.getBuffer(RenderType.solid());

        // In comparison to items, make it _slightly_ smaller because item icons usually don't extend to the full size
        scale -= 0.05f;

        // y is flipped here
        var x0 = -scale / 2;
        var y0 = scale / 2;
        var x1 = scale / 2;
        var y1 = -scale / 2;

        var transform = poseStack.last().pose();
        buffer.addVertex(transform, x0, y1, 0)
                .setColor(color)
                .setUv(sprite.getU0(), sprite.getV1())
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(combinedLight)
                .setNormal(0, 0, 1);
        buffer.addVertex(transform, x1, y1, 0)
                .setColor(color)
                .setUv(sprite.getU1(), sprite.getV1())
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(combinedLight)
                .setNormal(0, 0, 1);
        buffer.addVertex(transform, x1, y0, 0)
                .setColor(color)
                .setUv(sprite.getU1(), sprite.getV0())
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(combinedLight)
                .setNormal(0, 0, 1);
        buffer.addVertex(transform, x0, y0, 0)
                .setColor(color)
                .setUv(sprite.getU0(), sprite.getV0())
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(combinedLight)
                .setNormal(0, 0, 1);
        poseStack.popPose();
    }

    @Override
    public Component getDisplayName(ChemicalKey stack) {
        return stack.getDisplayName();
    }

    @Override
    public List<Component> getTooltip(ChemicalKey stack) {
        var tooltip = new ArrayList<Component>();
        tooltip.add(getDisplayName(stack));

        stack.getStack().appendHoverText(Item.TooltipContext.EMPTY, tooltip, TooltipFlag.NORMAL);

        // Add the mod name, unless Mekanism already did
        var modName = Platform.formatModName(stack.getModId());
        if (!tooltip.getLast().getString().equals(modName)) {
            tooltip.add(Component.literal(modName));
        }

        return tooltip;
    }
}
