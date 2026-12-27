package appeng.client.render;

import net.minecraft.client.resources.model.BakedModel;

import appeng.client.render.cablebus.FacadeBuilder;

public class FacadeDispatcherBakedModel extends DelegateBakedModel {
    public FacadeDispatcherBakedModel(BakedModel baseModel, FacadeBuilder facadeBuilder) {
        super(baseModel);
    }

}
