package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class GlasyaLabolasModel extends DemonModel {
    private final ModelPart body = this.part("body");
    private final ModelPart head = this.part("head");
    private final ModelPart jaw = this.part("jaw");
    private final ModelPart mane = this.part("mane");
    private final ModelPart tail = this.part("tail");
    private final ModelPart wingLeft = this.part("wing_left");
    private final ModelPart wingRight = this.part("wing_right");
    private final ModelPart wingLeftTip = this.part("wing_left_tip");
    private final ModelPart wingRightTip = this.part("wing_right_tip");

    public GlasyaLabolasModel(ModelPart baked) {
        super(baked, Demon.GLASYA_LABOLAS);
    }

    @Override
    protected void animate(float time, float headYaw) {
        float howl = call(time);
        float breath = Mth.sin(time * 0.14F);
        this.body.y += breath * 0.35F;
        this.mane.yScale = 1.0F + breath * 0.06F;
        this.tail.yRot = this.tail.yRot + Mth.sin(time * 0.3F) * 0.3F;
        float flap = Mth.sin(time * 0.12F) * 0.25F - 0.4F * howl;
        this.wingLeft.zRot += flap;
        this.wingRight.zRot -= flap;
        this.wingLeftTip.zRot += flap * 0.5F;
        this.wingRightTip.zRot -= flap * 0.5F;
        this.head.yRot += headYaw;
        this.head.xRot -= 0.7F * howl;
        this.head.zRot = this.head.zRot + twitch(time, 13);
        this.jaw.xRot = this.jaw.xRot + (0.25F * Math.max(0.0F, Mth.sin(time * 0.07F)) + 0.6F * howl);
    }
}
