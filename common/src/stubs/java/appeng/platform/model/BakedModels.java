package appeng.platform.model;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.state.BlockState;

public final class BakedModels {
    public static BakedModel applyTransform(BakedModel model, ItemDisplayContext context, PoseStack poseStack,
            boolean applyLeftHandTransform) {
        throw new AssertionError();
    }

    public static List<BakedQuad> getQuads(BakedModel model, @Nullable BlockState state, @Nullable Direction side,
            RandomSource rand) {
        throw new AssertionError();
    }

    public static void renderModel(ModelBlockRenderer renderer, PoseStack.Pose pose, VertexConsumer buffer,
            BakedModel model, int combinedLight, int combinedOverlay) {
    }

    public static boolean hasAmbientOcclusion(BakedQuad quad) {
        throw new AssertionError();
    }

    public static BakedQuad createQuad(int[] vertexData, int colorIndex, Direction side, TextureAtlasSprite sprite,
            boolean shade, boolean ambientOcclusion) {
        throw new AssertionError();
    }
}
