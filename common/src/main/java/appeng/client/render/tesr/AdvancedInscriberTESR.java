package appeng.client.render.tesr;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemStack;

import appeng.api.orientation.BlockOrientation;
import appeng.blockentity.misc.AdvancedInscriberBlockEntity;
import appeng.recipes.handlers.InscriberProcessType;

/**
 * Like the {@link InscriberTESR inscriber}. The press comes down once an operation is done, no slower than the next one
 * takes.
 */
public class AdvancedInscriberTESR implements BlockEntityRenderer<AdvancedInscriberBlockEntity> {
    private static final long SMASH_MILLIS = 800;

    public AdvancedInscriberTESR(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(AdvancedInscriberBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffers,
            int light, int overlay) {
        ms.pushPose();
        ms.translate(0.5F, 0.5F, 0.5F);
        ms.mulPose(BlockOrientation.get(be).getQuaternion());
        ms.translate(-0.5F, -0.5F, -0.5F);

        var cycle = be.getAnimationCycle();
        var millis = cycle <= 0 ? SMASH_MILLIS : Math.min(SMASH_MILLIS, cycle * 50L);

        float smash = getSmashProgress(be.getSmashStart(), millis);
        float progress = smash > 1 ? 1 - InscriberTESR.easeDecompressMotion(smash - 1)
                : InscriberTESR.easeCompressMotion(smash);
        float press = 0.2f - progress / 5.0f;
        InscriberTESR.renderStamps(ms, buffers, InscriberTESR.TEXTURE_INSIDE.sprite(), press, light, overlay);

        renderItems(be, smash, press, ms, buffers, light, overlay);

        ms.popPose();
    }

    /**
     * @return 0 to 1 while the press comes down, 1 to 2 while it goes back up, 0 otherwise.
     */
    private static float getSmashProgress(long smashStart, long millis) {
        var elapsed = System.currentTimeMillis() - smashStart;
        return elapsed >= millis ? 0 : elapsed / (millis / 2.0f);
    }

    private static void renderItems(AdvancedInscriberBlockEntity be, float progress, float press,
            PoseStack ms, MultiBufferSource buffers, int light, int overlay) {
        var inv = be.getInternalInventory();
        var empty = inv.getStackInSlot(0).isEmpty() && inv.getStackInSlot(1).isEmpty()
                && inv.getStackInSlot(2).isEmpty();

        var renderPresses = true;
        ItemStack middle = inv.getStackInSlot(2);
        if (progress > 1 || empty) {
            // The presses may have been used up
            renderPresses = false;
            middle = inv.getStackInSlot(3);
            var task = middle.isEmpty() ? be.getTask() : null;
            if (task != null) {
                renderPresses = task.getProcessType() == InscriberProcessType.INSCRIBE;
                middle = task.getResultItem();
            }
        }

        InscriberTESR.renderItem(ms, middle, 0, buffers, light, overlay, be.getLevel());
        if (renderPresses) {
            InscriberTESR.renderItem(ms, inv.getStackInSlot(0), press, buffers, light, overlay, be.getLevel());
            InscriberTESR.renderItem(ms, inv.getStackInSlot(1), -press, buffers, light, overlay, be.getLevel());
        }
    }
}
