package appeng.integration.modules.occultism.client;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;

import appeng.core.AELog;

/**
 * Draws a mob as the icon of its soul, slowly turning and scaled to fit. Those that can't be drawn show their egg.
 */
final class MobIconRenderer {
    private static final float ICON_SIZE = 14;
    private static final float TILT = Mth.DEG_TO_RAD * 20;
    private static final long TURN_MILLIS = 6000;
    private static final Vector3f LIGHT_LEFT = new Vector3f(0.4F, -0.3F, 1).normalize();
    private static final Vector3f LIGHT_RIGHT = new Vector3f(-0.4F, -0.3F, 1).normalize();

    private record Icon(LivingEntity mob, float size, float centerY) {
    }

    private static final Map<EntityType<?>, Icon> ICONS = new HashMap<>();
    private static final Set<EntityType<?>> BROKEN = new HashSet<>();
    @Nullable
    private static Level level;

    private MobIconRenderer() {
    }

    static ItemStack getEgg(EntityType<?> type) {
        var egg = SpawnEggItem.byId(type);
        return new ItemStack(egg != null ? egg : Items.SOUL_LANTERN);
    }

    static void draw(GuiGraphics graphics, EntityType<?> type, int x, int y) {
        var icon = getIcon(type);
        if (icon == null || !draw(graphics, icon, x, y)) {
            graphics.renderItem(getEgg(type), x, y);
        }
    }

    @Nullable
    private static Icon getIcon(EntityType<?> type) {
        var currentLevel = Minecraft.getInstance().level;
        if (level != currentLevel) {
            ICONS.clear();
            level = currentLevel;
        }
        if (level == null || BROKEN.contains(type)) {
            return null;
        }
        var icon = ICONS.get(type);
        if (icon == null) {
            try {
                if (type.create(level) instanceof LivingEntity mob) {
                    mob.setYRot(180);
                    mob.yBodyRot = mob.yBodyRotO = 180;
                    mob.yHeadRot = mob.yHeadRotO = 180;
                    icon = measure(mob);
                    ICONS.put(type, icon);
                }
            } catch (RuntimeException e) {
                AELog.warn(e, "Can't create " + EntityType.getKey(type) + " to draw its soul");
            }
            if (icon == null) {
                BROKEN.add(type);
            }
        }
        return icon;
    }

    /**
     * Models are often larger than the hitbox, such as horns or wings, so this looks at what is really drawn.
     */
    private static Icon measure(LivingEntity mob) {
        var bounds = new Bounds();
        render(mob, new PoseStack(), type -> bounds);
        var height = bounds.isEmpty() ? mob.getBbHeight() : bounds.maxY - bounds.minY;
        var bottom = bounds.isEmpty() ? 0 : bounds.minY;
        var diameter = bounds.isEmpty() ? mob.getBbWidth() * Mth.SQRT_OF_TWO : 2 * Mth.sqrt(bounds.maxRadiusSquared);
        var heightOnScreen = height * Mth.cos(TILT) + diameter * Mth.sin(TILT);
        return new Icon(mob, Math.max(0.1F, Math.max(diameter, heightOnScreen)), bottom + height / 2);
    }

    private static void render(LivingEntity mob, PoseStack pose,
            MultiBufferSource buffers) {
        var dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        dispatcher.overrideCameraOrientation(new Quaternionf().rotateX(TILT).conjugate());
        dispatcher.setRenderShadow(false);
        try {
            RenderSystem.runAsFancy(() -> dispatcher.render(mob, 0, 0, 0, 0, 1, pose, buffers,
                    LightTexture.FULL_BRIGHT));
        } finally {
            dispatcher.setRenderShadow(true);
        }
    }

    private static boolean draw(GuiGraphics graphics, Icon icon, int x, int y) {
        var scale = ICON_SIZE / icon.size();
        var turn = Util.getMillis() % TURN_MILLIS / (float) TURN_MILLIS * Mth.TWO_PI;
        var pose = graphics.pose();
        pose.pushPose();
        try {
            pose.translate(x + 8, y + 8, 50);
            pose.mulPose(new Matrix4f().scaling(scale, scale, -scale));
            pose.mulPose(new Quaternionf().rotateZ(Mth.PI).rotateX(TILT).rotateY(turn));
            pose.translate(0, -icon.centerY(), 0);
            RenderSystem.setShaderLights(new Vector3f(LIGHT_LEFT), new Vector3f(LIGHT_RIGHT));
            render(icon.mob(), pose, graphics.bufferSource());
            graphics.flush();
            return true;
        } catch (RuntimeException e) {
            var type = icon.mob().getType();
            AELog.warn(e, "Can't draw the soul of " + EntityType.getKey(type));
            BROKEN.add(type);
            return false;
        } finally {
            pose.popPose();
            Lighting.setupFor3DItems();
        }
    }

    private static class Bounds implements VertexConsumer {
        private float minY = Float.MAX_VALUE;
        private float maxY = -Float.MAX_VALUE;
        private float maxRadiusSquared;

        private boolean isEmpty() {
            return minY > maxY;
        }

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
            maxRadiusSquared = Math.max(maxRadiusSquared, x * x + z * z);
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float normalX, float normalY, float normalZ) {
            return this;
        }
    }
}
