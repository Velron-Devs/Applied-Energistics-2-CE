package appeng.client.render.agriculture;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;

import appeng.blockentity.agriculture.ChamberBlockEntity;

/**
 * Shows the template floating inside the machine.
 */
public class ChamberRenderer<T extends ChamberBlockEntity> implements BlockEntityRenderer<T> {
    @Override
    public void render(T be, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light,
            int overlay) {
        var stack = be.template().getStackInSlot(0);
        if (stack.isEmpty()) {
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5, stack.getItem() instanceof BlockItem ? 0.3 : 0.2, 0.5);
        Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.GROUND, light,
                OverlayTexture.NO_OVERLAY, poseStack, buffers, be.getLevel(), 0);
        poseStack.popPose();
    }
}
