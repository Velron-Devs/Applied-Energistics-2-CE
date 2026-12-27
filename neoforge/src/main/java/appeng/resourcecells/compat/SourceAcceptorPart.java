package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;

import appeng.api.parts.IPartCollisionHelper;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.api.util.AECableType;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;
import appeng.parts.AEBasePart;
import appeng.parts.PartModel;

public class SourceAcceptorPart extends AEBasePart {
    @PartModels
    private static final IPartModel MODEL = new PartModel(AppEng.makeId("part/source_acceptor"));

    private final SourcePower power = new SourcePower(getMainNode());

    public SourceAcceptorPart(IPartItem<?> partItem) {
        super(partItem);
        getMainNode().setIdlePowerUsage(0);
    }

    public ISourceCap getSourceCap() {
        return power;
    }

    @Override
    public void getBoxes(IPartCollisionHelper bch) {
        bch.addBox(2, 2, 14, 14, 14, 16);
        bch.addBox(4, 4, 12, 12, 12, 14);
    }

    @Override
    public float getCableConnectionLength(AECableType cable) {
        return 2;
    }

    @Override
    public IPartModel getStaticModels() {
        return MODEL;
    }
}
