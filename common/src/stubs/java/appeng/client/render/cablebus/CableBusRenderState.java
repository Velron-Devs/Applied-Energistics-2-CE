package appeng.client.render.cablebus;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;

import appeng.api.parts.IPartModel;
import appeng.api.util.AECableType;
import appeng.api.util.AEColor;
import appeng.parts.networking.CableTier;
import appeng.platform.model.ModelData;

public class CableBusRenderState {

    public EnumSet<Direction> getSkyStoneSides() {
        throw new AssertionError();
    }

    public CableCoreType getCoreType() {
        throw new AssertionError();
    }

    public void setCoreType(CableCoreType coreType) {
    }

    public void setCableType(AECableType cableType) {
    }

    public void setCableTier(CableTier cableTier) {
    }

    public void setCableColor(AEColor cableColor) {
    }

    public EnumMap<Direction, Integer> getChannelsOnSide() {
        throw new AssertionError();
    }

    public EnumMap<Direction, AECableType> getConnectionTypes() {
        throw new AssertionError();
    }

    public EnumSet<Direction> getCableBusAdjacent() {
        throw new AssertionError();
    }

    public EnumMap<Direction, IPartModel> getAttachments() {
        throw new AssertionError();
    }

    public EnumMap<Direction, Integer> getAttachmentConnections() {
        throw new AssertionError();
    }

    public EnumMap<Direction, FacadeRenderState> getFacades() {
        throw new AssertionError();
    }

    public List<AABB> getBoundingBoxes() {
        throw new AssertionError();
    }

    public EnumMap<Direction, ModelData> getPartModelData() {
        throw new AssertionError();
    }

}
