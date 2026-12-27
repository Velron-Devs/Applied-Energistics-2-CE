package appeng.client.render.crafting;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

import appeng.client.render.cablebus.CubeBuilder;
import appeng.platform.model.IDynamicBakedModel;
import appeng.platform.model.ModelData;

abstract class CraftingCubeBakedModel implements IDynamicBakedModel {
    CraftingCubeBakedModel(TextureAtlasSprite ringCorner, TextureAtlasSprite ringHor, TextureAtlasSprite ringVer) {
    }

    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand,
            ModelData extraData, RenderType renderType) {
        throw new AssertionError();
    }

    protected abstract void addInnerCube(Direction facing, BlockState state, ModelData modelData, CubeBuilder builder,
            float x1, float y1, float z1, float x2, float y2, float z2);

    public boolean useAmbientOcclusion() {
        throw new AssertionError();
    }

    public boolean isGui3d() {
        throw new AssertionError();
    }

    public boolean isCustomRenderer() {
        throw new AssertionError();
    }

    public TextureAtlasSprite getParticleIcon() {
        throw new AssertionError();
    }

    public boolean usesBlockLight() {
        throw new AssertionError();
    }

    public ItemOverrides getOverrides() {
        throw new AssertionError();
    }

}
