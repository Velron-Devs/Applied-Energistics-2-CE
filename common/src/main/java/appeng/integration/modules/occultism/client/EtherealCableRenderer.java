package appeng.integration.modules.occultism.client;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import appeng.core.AppEng;
import appeng.integration.modules.occultism.cable.EtherealCableBlockEntity;
import appeng.integration.modules.occultism.cable.ThirdEye;
import appeng.platform.model.ModelLocations;

/**
 * Only draws something for a player with the Third Eye.
 */
public class EtherealCableRenderer implements BlockEntityRenderer<EtherealCableBlockEntity> {
    private static final ModelResourceLocation CENTER = model("block/ethereal_cable_center");
    private static final ModelResourceLocation ARM = model("block/ethereal_cable_arm");
    private static final ModelResourceLocation CONNECTION = model("block/ethereal_cable_connection");
    private static final ModelResourceLocation DENSE_CENTER = model("block/ethereal_cable_dense_center");
    private static final ModelResourceLocation DENSE_ARM = model("block/ethereal_cable_dense_arm");
    private static final ModelResourceLocation DENSE_CONNECTION = model("block/ethereal_cable_dense_connection");
    /** No blockstate or item uses these. */
    public static final List<ModelResourceLocation> MODELS = List.of(CENTER, ARM, CONNECTION, DENSE_CENTER, DENSE_ARM,
            DENSE_CONNECTION);
    private static final float ALPHA = 0.6F;

    private final RandomSource random = RandomSource.create();

    private static ModelResourceLocation model(String path) {
        return ModelLocations.standalone(AppEng.makeId(path));
    }

    public EtherealCableRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public boolean shouldRender(EtherealCableBlockEntity cable, Vec3 cameraPos) {
        return ThirdEye.isOpen(Minecraft.getInstance().player)
                && BlockEntityRenderer.super.shouldRender(cable, cameraPos);
    }

    @Override
    public int getViewDistance() {
        return 32;
    }

    @Override
    public void render(EtherealCableBlockEntity cable, float partialTick, PoseStack poseStack,
            MultiBufferSource buffers, int packedLight, int packedOverlay) {
        if (cable.getLevel() == null) {
            return;
        }
        var dense = cable.isDense();
        var status = cable.getStatus();
        draw(poseStack, buffers, dense ? DENSE_CENTER : CENTER, Direction.NORTH, status);
        var connections = EtherealCableBlockEntity.Connections.find(cable.getLevel(), cable.getBlockPos());
        for (var side : Direction.values()) {
            if (connections.hasCable(side)) {
                draw(poseStack, buffers, dense ? DENSE_ARM : ARM, side, status);
            } else if (connections.hasDevice(side)) {
                draw(poseStack, buffers, dense ? DENSE_CONNECTION : CONNECTION, side, status);
            }
        }
    }

    private void draw(PoseStack poseStack, MultiBufferSource buffers, ModelResourceLocation id, Direction side,
            EtherealCableBlockEntity.Status status) {
        var model = Minecraft.getInstance().getModelManager().getModel(id);
        var consumer = buffers.getBuffer(RenderType.entityTranslucentCull(TextureAtlas.LOCATION_BLOCKS));
        poseStack.pushPose();
        poseStack.translate(0.5F, 0.5F, 0.5F);
        poseStack.mulPose(switch (side) {
            case NORTH -> Axis.YP.rotationDegrees(0);
            case SOUTH -> Axis.YP.rotationDegrees(180);
            case EAST -> Axis.YP.rotationDegrees(-90);
            case WEST -> Axis.YP.rotationDegrees(90);
            case UP -> Axis.XP.rotationDegrees(90);
            case DOWN -> Axis.XP.rotationDegrees(-90);
        });
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        // None of its faces is culled
        for (BakedQuad quad : model.getQuads(null, null, random)) {
            switch (status) {
                case OFFLINE -> consumer.putBulkData(poseStack.last(), quad, 1, 0.45F, 0.45F, ALPHA,
                        LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                case ONLINE -> consumer.putBulkData(poseStack.last(), quad, 0.85F, 0.8F, 1, ALPHA,
                        LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                case FULL -> consumer.putBulkData(poseStack.last(), quad, 1, 0.75F, 0.35F, ALPHA,
                        LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
            }
        }
        poseStack.popPose();
    }
}
