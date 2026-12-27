package appeng.parts.p2p;

import java.util.List;

import com.hollingsworth.arsnouveau.api.event.SpellProjectileHitEvent;
import com.hollingsworth.arsnouveau.api.util.BlockUtil;
import com.hollingsworth.arsnouveau.common.advancement.ANCriteriaTriggers;
import com.hollingsworth.arsnouveau.common.entity.EntityProjectileSpell;
import com.hollingsworth.arsnouveau.common.spell.augment.AugmentAccelerate;
import com.hollingsworth.arsnouveau.common.spell.augment.AugmentDecelerate;

import net.minecraft.Util;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import appeng.api.parts.IPartHost;
import appeng.api.parts.IPartItem;
import appeng.api.parts.IPartModel;
import appeng.core.AppEng;
import appeng.items.parts.PartModels;

/**
 * A spell that hits the input flies on from one of the outputs.
 * <p>
 * Taken from Ars Énergistique (LGPL-3.0, 62832).
 */
public class SpellP2PTunnelPart extends P2PTunnelPart<SpellP2PTunnelPart> {
    private static final P2PModels MODELS = new P2PModels(AppEng.makeId("part/p2p/p2p_tunnel_spell"));

    public SpellP2PTunnelPart(IPartItem<?> partItem) {
        super(partItem);
    }

    @Override
    protected float getPowerDrainPerTick() {
        return 0.5f;
    }

    @PartModels
    public static List<IPartModel> getModels() {
        return MODELS.getModels();
    }

    @Override
    public IPartModel getStaticModels() {
        return MODELS.getModel(this.isPowered(), this.isActive());
    }

    public static void onSpellHit(SpellProjectileHitEvent event) {
        var spell = event.getProjectile();
        if (!(event.getHitResult() instanceof BlockHitResult hit) || spell.level().isClientSide()) {
            return;
        }
        if (spell.level().getBlockEntity(hit.getBlockPos()) instanceof IPartHost host
                && host.getPart(hit.getDirection()) instanceof SpellP2PTunnelPart tunnel
                && !tunnel.isOutput() && tunnel.isActive()) {
            var outputs = tunnel.getOutputs().stream().filter(SpellP2PTunnelPart::isActive).toList();
            if (!outputs.isEmpty()) {
                Util.getRandom(outputs, spell.level().getRandom()).shoot(spell);
                event.setCanceled(true);
            }
        }
    }

    /**
     * Does the same as a spell prism.
     */
    private void shoot(EntityProjectileSpell spell) {
        if (spell.level() != getLevel() || spell.resolver() == null) {
            spell.discard();
            return;
        }
        var pos = getBlockEntity().getBlockPos();
        var direction = getSide();
        spell.setPos(Vec3.atCenterOf(pos).relative(direction, 0.6));
        spell.prismRedirect++;
        if (spell.prismRedirect >= 3) {
            ANCriteriaTriggers.rewardNearbyPlayers(ANCriteriaTriggers.PRISMATIC.get(), (ServerLevel) getLevel(), pos,
                    10);
        }
        var faster = spell.resolver().spell.getBuffsAtIndex(0, null, AugmentAccelerate.INSTANCE);
        var slower = spell.resolver().spell.getBuffsAtIndex(0, null, AugmentDecelerate.INSTANCE);
        var velocity = Math.max(0.1, 0.5 + 0.1 * Math.min(2, faster - slower * 0.5));
        spell.shoot(direction.getStepX(), direction.getStepY(), direction.getStepZ(), (float) velocity, 0);
        BlockUtil.updateObservers(getLevel(), pos);
    }
}
