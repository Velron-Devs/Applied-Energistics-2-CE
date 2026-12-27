package appeng.client.render.cablebus;

import java.util.List;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

import appeng.platform.model.IDynamicBakedModel;
import appeng.platform.model.ModelData;

public class P2PTunnelFrequencyBakedModel implements IDynamicBakedModel {
    public P2PTunnelFrequencyBakedModel(TextureAtlasSprite texture) {
    }

    public List<BakedQuad> getQuads(BlockState state, Direction side, RandomSource rand, ModelData modelData,
            RenderType renderType) {
        throw new AssertionError();
    }

    public boolean useAmbientOcclusion() {
        throw new AssertionError();
    }

    public boolean isGui3d() {
        throw new AssertionError();
    }

    public boolean usesBlockLight() {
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
