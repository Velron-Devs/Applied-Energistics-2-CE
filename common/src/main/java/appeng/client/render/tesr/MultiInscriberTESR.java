package appeng.client.render.tesr;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemStack;

import appeng.api.orientation.BlockOrientation;
import appeng.blockentity.misc.InscriberJob;
import appeng.blockentity.misc.MultiInscriberBlockEntity;
import appeng.recipes.handlers.InscriberProcessType;

/**
 * Like the {@link InscriberTESR inscriber}, with the items of several jobs in a grid at half their size. The press
 * comes down once an item is made, no slower than the next one takes.
 */
public class MultiInscriberTESR implements BlockEntityRenderer<MultiInscriberBlockEntity> {
    private static final long SMASH_MILLIS = 800;
    private static final float GRID_OFFSET = 0.1875f;

    public MultiInscriberTESR(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(MultiInscriberBlockEntity be, float partialTicks, PoseStack ms, MultiBufferSource buffers,
            int light, int overlay) {
        ms.pushPose();
        ms.translate(0.5F, 0.5F, 0.5F);
        ms.mulPose(BlockOrientation.get(be).getQuaternion());
        ms.translate(-0.5F, -0.5F, -0.5F);

        var cycle = be.getAnimationCycle();
        var millis = cycle <= 0 ? SMASH_MILLIS : Math.min(SMASH_MILLIS, cycle * 50L);

        // There is one pair of stamps for all the jobs, which follows the last one that finished
        long latestSmash = 0;
        for (int i = 0; i < be.getJobCount(); i++) {
            latestSmash = Math.max(latestSmash, be.getJob(i).getSmashStart());
        }
        float progress = getSmashProgress(latestSmash, millis);
        progress = progress > 1 ? 1 - InscriberTESR.easeDecompressMotion(progress - 1)
                : InscriberTESR.easeCompressMotion(progress);
        float press = 0.2f - progress / 5.0f;
        InscriberTESR.renderStamps(ms, buffers, InscriberTESR.TEXTURE_INSIDE.sprite(), press, light, overlay);

        for (int i = 0; i < be.getJobCount(); i++) {
            var job = be.getJob(i);
            ms.pushPose();
            if (be.getJobCount() > 1) {
                ms.translate(i % 2 == 0 ? -GRID_OFFSET : GRID_OFFSET, 0, i / 2 == 0 ? -GRID_OFFSET : GRID_OFFSET);
                ms.translate(0.5f, 0.5f, 0.5f);
                ms.scale(0.5f, 1, 0.5f);
                ms.translate(-0.5f, -0.5f, -0.5f);
            }
            renderJob(be, job, getSmashProgress(job.getSmashStart(), millis), press, ms, buffers, light, overlay);
            ms.popPose();
        }

        ms.popPose();
    }

    /**
     * @return 0 to 1 while the press comes down, 1 to 2 while it goes back up, 0 otherwise.
     */
    private static float getSmashProgress(long smashStart, long millis) {
        var elapsed = System.currentTimeMillis() - smashStart;
        return elapsed >= millis ? 0 : elapsed / (millis / 2.0f);
    }

    private static void renderJob(MultiInscriberBlockEntity be, InscriberJob job, float progress, float press,
            PoseStack ms, MultiBufferSource buffers, int light, int overlay) {
        var empty = job.getTop().isEmpty() && job.getBottom().isEmpty() && job.getInput().isEmpty();

        var renderPresses = true;
        ItemStack middle = job.getInput();
        if (progress > 1 || empty) {
            // The presses may have been used up
            renderPresses = false;
            middle = job.getOutput();
            var task = middle.isEmpty() ? job.getTask() : null;
            if (task != null) {
                renderPresses = task.getProcessType() == InscriberProcessType.INSCRIBE;
                middle = task.getResultItem();
            }
        }

        InscriberTESR.renderItem(ms, middle, 0, buffers, light, overlay, be.getLevel());
        if (renderPresses) {
            InscriberTESR.renderItem(ms, job.getTop(), press, buffers, light, overlay, be.getLevel());
            InscriberTESR.renderItem(ms, job.getBottom(), -press, buffers, light, overlay, be.getLevel());
        }
    }
}
