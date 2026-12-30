package appeng.integration.modules.occultism.client;

import com.mojang.blaze3d.vertex.PoseStack;

import org.joml.Matrix4f;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import appeng.api.client.AEKeyRenderHandler;
import appeng.integration.modules.occultism.summoner.SummonKey;
import appeng.integration.modules.occultism.summoner.SummonTarget;

/**
 * Souls look like their mob, and rituals like the item that stands for them.
 */
class SummonRenderHandler implements AEKeyRenderHandler<SummonKey> {
    static void draw(GuiGraphics guiGraphics, SummonTarget target, int x, int y) {
        var mob = target.getMob();
        if (mob != null) {
            MobIconRenderer.draw(guiGraphics, mob, x, y);
        } else {
            guiGraphics.renderItem(getItem(target, Minecraft.getInstance().level), x, y);
        }
    }

    private static ItemStack getItem(SummonTarget target, Level level) {
        var mob = target.getMob();
        if (mob != null) {
            return MobIconRenderer.getEgg(mob);
        }
        var ritual = target.getRitual(level);
        return ritual == null ? new ItemStack(Items.BARRIER) : ritual.getResultItem(level.registryAccess());
    }

    @Override
    public void drawInGui(Minecraft minecraft, GuiGraphics guiGraphics, int x, int y, SummonKey summon) {
        draw(guiGraphics, summon.getTarget(), x, y);
    }

    @Override
    public void drawOnBlockFace(PoseStack poseStack, MultiBufferSource buffers, SummonKey summon, float scale,
            int combinedLight, Level level) {
        poseStack.pushPose();
        poseStack.translate(0, 0, 0.01F);
        poseStack.mulPose(new Matrix4f().scale(scale, scale, 0.001F));
        // As for items: light them from the front
        poseStack.last().normal().rotateX(Mth.DEG_TO_RAD * -45);
        Minecraft.getInstance().getItemRenderer().renderStatic(getItem(summon.getTarget(), level),
                ItemDisplayContext.GUI, combinedLight, OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
        poseStack.popPose();
    }

    @Override
    public Component getDisplayName(SummonKey summon) {
        return summon.getDisplayName();
    }
}
