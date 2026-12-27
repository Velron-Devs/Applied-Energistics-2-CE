package appeng.resourcecells.compat;

import com.hollingsworth.arsnouveau.api.source.ISourceCap;
import com.hollingsworth.arsnouveau.setup.registry.CapabilityRegistry;

import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;

import appeng.api.AECapabilities;
import appeng.api.behaviors.ContainerItemStrategy;
import appeng.api.parts.RegisterPartCapabilitiesEvent;
import appeng.core.definitions.ResourceContent;
import appeng.parts.p2p.SourceP2PTunnelPart;
import appeng.parts.p2p.SpellP2PTunnelPart;
import appeng.resourcecells.ResourceType;
import appeng.resourcecells.SimpleKey;
import appeng.resourcecells.SingleResourceFacade;
import appeng.resourcecells.SingleResourceStrategy;

/**
 * Only load this class if Ars Nouveau is installed.
 */
public final class ArsNouveauCompat {
    private ArsNouveauCompat() {
    }

    public static void init() {
        SingleResourceStrategy.register(ResourceType.SOURCE, CapabilityRegistry.SOURCE_CAPABILITY,
                SourceFacade::new);
        ContainerItemStrategy.register(ResourceType.SOURCE.keyType(), SimpleKey.Source.class,
                new SourceContainerStrategy());
        NeoForge.EVENT_BUS.addListener(SpellP2PTunnelPart::onSpellHit);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(CapabilityRegistry.SOURCE_CAPABILITY,
                ResourceContent.Source.ME_SOURCE_JAR_ENTITY.get(), (jar, side) -> jar.getSourceCap());
        event.registerBlockEntity(CapabilityRegistry.SOURCE_CAPABILITY,
                ResourceContent.Source.SOURCE_ACCEPTOR_ENTITY.get(), (acceptor, side) -> acceptor.getSourceCap());
    }

    public static void registerPartCapabilities(RegisterPartCapabilitiesEvent event) {
        event.register(CapabilityRegistry.SOURCE_CAPABILITY, (part, side) -> part.getExposedApi(),
                SourceP2PTunnelPart.class);
        event.register(CapabilityRegistry.SOURCE_CAPABILITY, (part, side) -> part.getSourceCap(),
                SourceAcceptorPart.class);
    }

    /**
     * Lets the machines of Ars Nouveau use a block with an interface or pattern provider.
     */
    public static void registerGenericInvAdapter(RegisterCapabilitiesEvent event, Block block) {
        event.registerBlock(CapabilityRegistry.SOURCE_CAPABILITY, (level, pos, state, blockEntity, side) -> {
            var inventory = level.getCapability(AECapabilities.GENERIC_INTERNAL_INV, pos, state, blockEntity, side);
            return inventory != null ? new GenericStackSource(inventory) : null;
        }, block);
    }

    private static class SourceFacade extends SingleResourceFacade {
        private final ISourceCap source;

        SourceFacade(ISourceCap source) {
            super(ResourceType.SOURCE);
            this.source = source;
        }

        @Override
        protected long getStored() {
            return source.getSource();
        }

        @Override
        protected boolean canExtractAny() {
            return source.canExtract();
        }

        @Override
        protected int insertAmount(int amount, boolean simulate) {
            return source.receiveSource(amount, simulate);
        }

        @Override
        protected int extractAmount(int amount, boolean simulate) {
            return source.extractSource(amount, simulate);
        }
    }
}
