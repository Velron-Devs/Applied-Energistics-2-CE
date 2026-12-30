package appeng.integration.modules.occultism.client;

import java.util.Map;
import java.util.WeakHashMap;

import com.mojang.blaze3d.vertex.PoseStack;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import appeng.core.AELog;
import appeng.integration.modules.occultism.machine.CapturedSpirit;
import appeng.integration.modules.occultism.machine.SpiritMachineBlockEntity;

/**
 * The spirit inside of the machine, which turns faster while it works.
 */
public class SpiritMachineRenderer implements BlockEntityRenderer<SpiritMachineBlockEntity> {
    private static final float SIZE = 0.7f;

    /**
     * @param entity Null if it could not be made or drawn.
     */
    private record Shown(CapturedSpirit spirit, @Nullable Entity entity) {
    }

    private final Map<SpiritMachineBlockEntity, Shown> shown = new WeakHashMap<>();

    public SpiritMachineRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(SpiritMachineBlockEntity machine, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        var spirit = machine.getSpirit();
        var level = machine.getLevel();
        if (spirit == null || level == null) {
            return;
        }
        var current = shown.get(machine);
        if (current == null || !current.spirit.equals(spirit)
                || current.entity != null && current.entity.level() != level) {
            current = new Shown(spirit, spirit.create(level));
            shown.put(machine, current);
        }
        var entity = current.entity;
        if (entity == null) {
            return;
        }

        var time = level.getGameTime() % 24000 + partialTick;
        var angle = time * (machine.isWorking() ? 4 : 1.2f);
        entity.tickCount = (int) (level.getGameTime() % 24000);
        entity.setPos(machine.getBlockPos().getCenter());
        entity.setYRot(angle);
        entity.yRotO = angle;
        if (entity instanceof LivingEntity living) {
            living.yBodyRot = angle;
            living.yBodyRotO = angle;
            living.yHeadRot = angle;
            living.yHeadRotO = angle;
        }
        var scale = Math.min(1, SIZE / Math.max(entity.getBbHeight(), entity.getBbWidth()));
        var bob = machine.isWorking() ? Math.sin(time / 3) * 0.015 : Math.sin(time / 12) * 0.03;
        pose.pushPose();
        pose.translate(0.5, 0.1875 + bob, 0.5);
        pose.scale(scale, scale, scale);
        var dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        dispatcher.setRenderShadow(false);
        try {
            dispatcher.render(entity, 0, 0, 0, angle, partialTick, pose, buffers, LightTexture.FULL_BRIGHT);
        } catch (RuntimeException e) {
            AELog.error(e, "Failed to draw the spirit " + spirit.type());
            shown.put(machine, new Shown(spirit, null));
        } finally {
            dispatcher.setRenderShadow(true);
        }
        pose.popPose();
    }
}
