package appeng.client.render.crafting;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

import appeng.client.render.cablebus.CubeBuilder;
import appeng.platform.model.ModelData;

public class UnitBakedModel extends CraftingCubeBakedModel {
    public UnitBakedModel(TextureAtlasSprite ringCorner, TextureAtlasSprite ringHor, TextureAtlasSprite ringVer,
            TextureAtlasSprite unitTexture) {
        super(ringCorner, ringHor, ringVer);
    }

    protected void addInnerCube(Direction facing, BlockState state, ModelData modelData, CubeBuilder builder, float x1,
            float y1, float z1, float x2, float y2, float z2) {
    }
}
