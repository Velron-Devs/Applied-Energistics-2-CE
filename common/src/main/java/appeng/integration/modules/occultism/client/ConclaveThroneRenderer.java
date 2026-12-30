package appeng.integration.modules.occultism.client;

import java.util.EnumMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;

import appeng.integration.modules.occultism.client.demon.BelialModel;
import appeng.integration.modules.occultism.client.demon.BuneModel;
import appeng.integration.modules.occultism.client.demon.DemonModel;
import appeng.integration.modules.occultism.client.demon.GlasyaLabolasModel;
import appeng.integration.modules.occultism.client.demon.JsonModelLoader;
import appeng.integration.modules.occultism.client.demon.MarbasModel;
import appeng.integration.modules.occultism.client.demon.PaimonModel;
import appeng.integration.modules.occultism.client.demon.ZaganModel;
import appeng.integration.modules.occultism.conclave.ConclaveThroneBlockEntity;
import appeng.integration.modules.occultism.conclave.Demon;

/**
 * The demon above its throne, which looks at whoever is near. Without a pact, the sigil lies on it.
 */
public class ConclaveThroneRenderer implements BlockEntityRenderer<ConclaveThroneBlockEntity> {
    private static final float TURN_TICKS = 800;
    private static final float HEAD_LIMIT = 70 * Mth.DEG_TO_RAD;
    private static final double LOOK_DISTANCE = 32;

    private final Map<Demon, DemonModel> models = new EnumMap<>(Demon.class);
    private final Map<ConclaveThroneBlockEntity, Float> headYaw = new WeakHashMap<>();

    public ConclaveThroneRenderer(BlockEntityRendererProvider.Context context) {
    }

    private static DemonModel createModel(Demon demon) {
        Function<ModelPart, DemonModel> constructor = switch (demon) {
            case PAIMON -> PaimonModel::new;
            case BELIAL -> BelialModel::new;
            case ZAGAN -> ZaganModel::new;
            case BUNE -> BuneModel::new;
            case GLASYA_LABOLAS -> GlasyaLabolasModel::new;
            case MARBAS -> MarbasModel::new;
        };
        return constructor.apply(JsonModelLoader.load(demon.getId()).bakeRoot());
    }

    private static float getScale(Demon demon) {
        return switch (demon) {
            case PAIMON -> 0.75F;
            case BUNE -> 0.85F;
            case MARBAS, ZAGAN -> 0.9F;
            case BELIAL, GLASYA_LABOLAS -> 1;
        };
    }

    @Override
    public void render(ConclaveThroneBlockEntity throne, float partialTick, PoseStack poseStack,
            MultiBufferSource buffers, int packedLight, int packedOverlay) {
        var level = throne.getLevel();
        if (level == null) {
            return;
        }
        var light = LevelRenderer.getLightColor(level, throne.getBlockPos().above());
        poseStack.pushPose();
        if (throne.getPact() != null) {
            renderDemon(throne, throne.getPact(), partialTick, poseStack, buffers, light);
        } else if (!throne.getSigil().isEmpty()) {
            poseStack.translate(0.5, 0.9, 0.5);
            poseStack.mulPose(Axis.XP.rotationDegrees(90));
            poseStack.scale(0.6F, 0.6F, 0.6F);
            Minecraft.getInstance().getItemRenderer().renderStatic(throne.getSigil(), ItemDisplayContext.FIXED, light,
                    OverlayTexture.NO_OVERLAY, poseStack, buffers, level, 0);
        }
        poseStack.popPose();
    }

    private void renderDemon(ConclaveThroneBlockEntity throne, Demon demon, float partialTick, PoseStack poseStack,
            MultiBufferSource buffers, int light) {
        var level = throne.getLevel();
        // The models repeat after a while, and the time of an old world is too much for a float
        var time = level.getGameTime() % (ConclaveThroneBlockEntity.CALL_INTERVAL * 100_000L) + partialTick;
        var body = time % TURN_TICKS / TURN_TICKS * Mth.TWO_PI;

        var center = throne.getBlockPos().getCenter();
        var wanted = 0F;
        var player = level.getNearestPlayer(center.x, center.y, center.z, LOOK_DISTANCE, false);
        if (player != null) {
            var target = (float) Mth.atan2(center.x - player.getX(), center.z - player.getZ());
            var turn = Mth.wrapDegrees((target - body) * Mth.RAD_TO_DEG) * Mth.DEG_TO_RAD;
            wanted = Math.abs(turn) <= HEAD_LIMIT ? turn : 0;
        }
        var head = Mth.lerp(0.1F, headYaw.getOrDefault(throne, wanted), wanted);
        headYaw.put(throne, head);

        var scale = getScale(demon);
        poseStack.translate(0.5, 0.875, 0.5);
        poseStack.mulPose(Axis.YP.rotation(body));
        poseStack.scale(-scale, -scale, scale);
        // As models of entities have their feet there
        poseStack.translate(0, -1.501, 0);
        models.computeIfAbsent(demon, ConclaveThroneRenderer::createModel).render(poseStack, buffers, light, time,
                -head);
    }

    /** It is much larger than its throne. */
    @Override
    public boolean shouldRenderOffScreen(ConclaveThroneBlockEntity throne) {
        return true;
    }

    @Override
    public int getViewDistance() {
        return 96;
    }
}
