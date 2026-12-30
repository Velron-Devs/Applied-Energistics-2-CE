package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class ZaganModel extends DemonModel {
    private final ModelPart body = this.part("body");
    private final ModelPart head = this.part("head");
    private final ModelPart jaw = this.part("jaw");
    private final ModelPart wingLeft = this.part("wing_left");
    private final ModelPart wingRight = this.part("wing_right");
    private final ModelPart wingLeftTip = this.part("wing_left_tip");
    private final ModelPart wingRightTip = this.part("wing_right_tip");
    private final ModelPart legFrontLeft = this.part("leg_front_left");

    public ZaganModel(ModelPart baked) {
        super(baked, Demon.ZAGAN);
    }

    @Override
    protected void animate(float time, float headYaw) {
        float charge = call(time);
        float breath = Mth.sin(time * 0.09F);
        this.body.y += breath * 0.45F;
        float flap = Mth.sin(time * 0.08F) * 0.2F - 0.5F * charge;
        this.wingLeft.zRot += flap;
        this.wingRight.zRot -= flap;
        this.wingLeftTip.zRot += flap * 0.6F;
        this.wingRightTip.zRot -= flap * 0.6F;
        this.head.yRot += headYaw * (1.0F - charge);
        this.head.xRot = this.head.xRot + (0.45F * charge + twitch(time, 19));
        this.legFrontLeft.xRot = this.legFrontLeft.xRot - 0.5F * charge * Mth.sin(time * 0.6F);
        this.jaw.xRot = this.jaw.xRot + (0.2F * Math.max(0.0F, Mth.sin(time * 0.06F)) + 0.3F * charge);
    }
}
