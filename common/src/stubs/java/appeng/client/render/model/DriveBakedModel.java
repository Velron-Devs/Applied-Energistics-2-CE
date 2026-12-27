package appeng.client.render.model;

import java.util.Map;

import com.mojang.math.Transformation;

import org.joml.Vector3f;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.Item;

import appeng.client.render.DelegateBakedModel;

public class DriveBakedModel extends DelegateBakedModel {
    public DriveBakedModel(Transformation rotation, BakedModel bakedBase, Map<Item, BakedModel> cellModels,
            BakedModel defaultCell) {
        super(bakedBase);
    }

    public static void getSlotOrigin(int row, int col, Vector3f translation) {
    }

    public boolean useAmbientOcclusion() {
        throw new AssertionError();
    }

}
