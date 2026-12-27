package appeng.resourcecells.compat.client;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;

import appeng.client.render.cablebus.CubeBuilder;
import appeng.resourcecells.compat.MESourceJarBlockEntity;

/**
 * Draws the source inside of it.
 * <p>
 * Taken from Ars Énergistique (LGPL-3.0, 62832).
 */
class MESourceJarRenderer implements BlockEntityRenderer<MESourceJarBlockEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("ars_nouveau",
            "block/mana_still");

    MESourceJarRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(MESourceJarBlockEntity jar, float partialTick, PoseStack poseStack, MultiBufferSource buffers,
            int light, int overlay) {
        var fill = jar.getVisibleFill() / 10000f;
        if (fill <= 0) {
            return;
        }
        var builder = new CubeBuilder();
        builder.setTexture(Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(TEXTURE));
        builder.addCube(4, 2, 4, 12, Mth.lerp(fill, 2.5f, 12), 12);
        var buffer = buffers.getBuffer(RenderType.translucentMovingBlock());
        for (var quad : builder.getOutput()) {
            buffer.putBulkData(poseStack.last(), quad, 1, 1, 1, 1, light, overlay);
        }
    }
}
