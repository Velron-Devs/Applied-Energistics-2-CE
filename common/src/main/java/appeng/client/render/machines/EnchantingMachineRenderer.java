/*
 * Based on Applied More Machines (https://github.com/XinXi1337/Applied_More_Machines) by XinXi.
 * MIT License, see META-INF/licenses/AppliedMoreMachines.txt.
 */
package appeng.client.render.machines;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.model.BookModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import appeng.blockentity.machines.EnchantingMachineBlockEntity;
import appeng.core.AppEng;

/**
 * The book over the AE Enchanting Table.
 */
public final class EnchantingMachineRenderer implements BlockEntityRenderer<EnchantingMachineBlockEntity> {
    private static final ResourceLocation TEXTURE = AppEng
            .makeId("textures/entity/machines/enchanting_table_book.png");

    private final BookModel model;

    public EnchantingMachineRenderer(BlockEntityRendererProvider.Context context) {
        model = new BookModel(context.bakeLayer(ModelLayers.BOOK));
    }

    @Override
    public void render(EnchantingMachineBlockEntity table, float partialTick, PoseStack poseStack,
            MultiBufferSource buffers, int packedLight, int packedOverlay) {
        var time = table.getTime(partialTick);
        poseStack.pushPose();
        poseStack.translate(0.5f, 0.85f + Mth.sin(time * 0.1f) * 0.01f, 0.5f);
        poseStack.mulPose(Axis.YP.rotation(-table.getRotation(partialTick)));
        poseStack.mulPose(Axis.ZP.rotationDegrees(80));
        model.setupAnim(time, 0.1f, 0.9f, table.getOpen(partialTick));
        model.render(poseStack, buffers.getBuffer(RenderType.entitySolid(TEXTURE)), packedLight, packedOverlay, -1);
        poseStack.popPose();
    }
}
