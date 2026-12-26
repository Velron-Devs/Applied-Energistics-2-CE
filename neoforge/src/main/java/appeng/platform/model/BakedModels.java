package appeng.platform.model;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.model.data.ModelData;

/**
 * Uses models without data from a block entity, the same way on every loader.
 */
public final class BakedModels {
    private BakedModels() {
    }

    public static List<BakedQuad> getQuads(BakedModel model, @Nullable BlockState state, @Nullable Direction side,
            RandomSource rand) {
        return model.getQuads(state, side, rand, ModelData.EMPTY, null);
    }

    public static BakedModel applyTransform(BakedModel model, ItemDisplayContext context, PoseStack poseStack,
            boolean applyLeftHandTransform) {
        return model.applyTransform(context, poseStack, applyLeftHandTransform);
    }

    public static void tesselateBlock(ModelBlockRenderer renderer, BlockAndTintGetter level, BakedModel model,
            BlockState state, BlockPos pos, PoseStack poseStack, VertexConsumer buffer, RandomSource rand,
            int combinedOverlay) {
        renderer.tesselateBlock(level, model, state, pos, poseStack, buffer, false, rand, 0L,
                combinedOverlay, ModelData.EMPTY, null);
    }

    public static void renderModel(ModelBlockRenderer renderer, PoseStack.Pose pose, VertexConsumer buffer,
            BakedModel model, int combinedLight, int combinedOverlay) {
        renderer.renderModel(pose, buffer, null, model, 1, 1, 1, combinedLight, combinedOverlay,
                ModelData.EMPTY, null);
    }

    public static boolean hasAmbientOcclusion(BakedQuad quad) {
        return quad.hasAmbientOcclusion();
    }

    public static BakedQuad createQuad(int[] vertexData, int colorIndex, Direction side, TextureAtlasSprite sprite,
            boolean shade, boolean ambientOcclusion) {
        return new BakedQuad(vertexData, colorIndex, side, sprite, shade, ambientOcclusion);
    }
}
