package appeng.client.render.tesr.spatial;

import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.Nullable;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

import appeng.platform.model.IDynamicBakedModel;
import appeng.platform.model.ModelData;

class SpatialPylonBakedModel implements IDynamicBakedModel {
    SpatialPylonBakedModel(Map<SpatialPylonTextureType, TextureAtlasSprite> textures) {
    }

    public List<BakedQuad> getQuads(@Nullable BlockState blockState, @Nullable Direction side, RandomSource rand,
            ModelData extraData, RenderType renderType) {
        throw new AssertionError();
    }

    public boolean usesBlockLight() {
        throw new AssertionError();
    }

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

    public ItemOverrides getOverrides() {
        throw new AssertionError();
    }

}
