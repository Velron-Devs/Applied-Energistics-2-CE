package appeng.integration.modules.occultism.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import appeng.integration.modules.occultism.OccultismContent;
import appeng.integration.modules.occultism.chamber.RitualChamberBlockEntity;

/**
 * While the chamber reaches the next tier, its materials circle around that block.
 */
public class RitualChamberRenderer implements BlockEntityRenderer<RitualChamberBlockEntity> {
    private final ItemRenderer items;

    public RitualChamberRenderer(BlockEntityRendererProvider.Context context) {
        items = context.getItemRenderer();
    }

    @Override
    public void render(RitualChamberBlockEntity chamber, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        var progress = chamber.getEvolutionProgress(partialTick);
        if (progress < 0) {
            return;
        }
        var time = chamber.getLevel().getGameTime() % 24000 + partialTick;
        var materials = chamber.getEvolutionItems();
        var radius = 1.35f * (1 - progress) + 0.15f;
        for (var i = 0; i < materials.size(); i++) {
            var angle = Math.toRadians(time * (3 + 25 * progress * progress) + i * 360f / materials.size());
            pose.pushPose();
            pose.translate(0.5 + Math.cos(angle) * radius, 1.25 + 0.35 * progress + Math.sin(time / 6 + i) * 0.08,
                    0.5 + Math.sin(angle) * radius);
            pose.mulPose(Axis.YP.rotationDegrees(time * 4 + i * 30));
            renderItem(chamber, materials.get(i), 0.45f * (1 - 0.7f * progress), pose, buffers);
            pose.popPose();
        }
        var next = chamber.getTier().next();
        if (next != null) {
            pose.pushPose();
            pose.translate(0.5, 1.55 + Math.sin(time / 8) * 0.05, 0.5);
            pose.mulPose(Axis.YP.rotationDegrees(time * (6 + 18 * progress)));
            pose.mulPose(Axis.XP.rotationDegrees(15));
            renderItem(chamber, OccultismContent.RITUAL_CHAMBERS.get(next).stack(), 0.15f + 0.55f * progress, pose,
                    buffers);
            pose.popPose();
        }
    }

    private void renderItem(RitualChamberBlockEntity chamber, ItemStack stack, float scale, PoseStack pose,
            MultiBufferSource buffers) {
        pose.scale(scale, scale, scale);
        items.renderStatic(stack, ItemDisplayContext.FIXED, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, pose,
                buffers, chamber.getLevel(), 0);
    }

    @Override
    public boolean shouldRenderOffScreen(RitualChamberBlockEntity chamber) {
        return chamber.isEvolving();
    }
}
