package appeng.integration.modules.occultism.client.demon;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import appeng.integration.modules.occultism.conclave.Demon;

public final class MarbasModel extends DemonModel {
    private final ModelPart body = this.part("body");
    private final ModelPart head = this.part("head");
    private final ModelPart jaw = this.part("jaw");
    private final ModelPart mane = this.part("mane");
    private final ModelPart tail = this.part("tail");
    private final ModelPart gear = this.part("gear");
    private final ModelPart gearSmall = this.part("gear_small");
    private final ModelPart brassLeg = this.part("leg_front_right");

    public MarbasModel(ModelPart baked) {
        super(baked, Demon.MARBAS);
    }

    @Override
    protected void animate(float time, float headYaw) {
        float roar = call(time);
        float breath = Mth.sin(time * 0.1F);
        this.body.y += breath * 0.4F;
        this.mane.xScale = this.mane.yScale = 1.0F + breath * 0.05F + 0.08F * roar;
        float spin = time * 0.06F + roar * 2.5F;
        this.gear.zRot += spin;
        this.gearSmall.zRot -= spin * 5.0F / 3.0F;
        this.tail.yRot = this.tail.yRot + Mth.sin(time * 0.2F) * 0.35F;
        this.tail.xRot = this.tail.xRot + Mth.sin(time * 0.13F) * 0.1F;
        this.brassLeg.xRot = this.brassLeg.xRot + 0.12F * Math.max(0.0F, Mth.sin(time * 0.25F));
        this.head.yRot += headYaw;
        this.head.xRot -= 0.5F * roar;
        this.head.zRot = this.head.zRot + twitch(time, 7);
        this.jaw.xRot = this.jaw.xRot + (0.15F * Math.max(0.0F, Mth.sin(time * 0.05F)) + 0.8F * roar);
    }
}
