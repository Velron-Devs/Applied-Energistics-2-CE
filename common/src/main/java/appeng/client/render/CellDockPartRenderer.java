package appeng.client.render;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import appeng.api.orientation.BlockOrientation;
import appeng.client.render.tesr.CellLedRenderer;
import appeng.parts.storage.CellDockPart;

/**
 * Shows the cell on the front of the dock, with its status light.
 */
public final class CellDockPartRenderer {
    private CellDockPartRenderer() {
    }

    public static void render(CellDockPart part, float partialTicks, PoseStack poseStack, MultiBufferSource buffers,
            int light) {
        var cell = new ItemStack(part.getCellItem(0));
        if (cell.isEmpty()) {
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        BlockEntityRenderHelper.rotateToFace(poseStack, BlockOrientation.get(part.getSide(), part.getSpin()));

        poseStack.pushPose();
        poseStack.translate(0, 0, 0.47);
        poseStack.scale(0.42f, 0.42f, 0.42f);
        Minecraft.getInstance().getItemRenderer().renderStatic(cell, ItemDisplayContext.NONE, light,
                OverlayTexture.NO_OVERLAY, poseStack, buffers, part.getLevel(), 0);
        poseStack.popPose();

        poseStack.translate(-5 / 16f, -5 / 16f, 7.01f / 16f);
        CellLedRenderer.renderLed(part, 0, buffers.getBuffer(CellLedRenderer.RENDER_LAYER), poseStack, partialTicks);
        poseStack.popPose();
    }
}
