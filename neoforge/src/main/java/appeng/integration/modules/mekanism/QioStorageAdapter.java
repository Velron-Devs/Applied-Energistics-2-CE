package appeng.integration.modules.mekanism;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import mekanism.api.Action;
import mekanism.api.inventory.IHashedItem;
import mekanism.api.inventory.qio.IQIOComponent;
import mekanism.api.inventory.qio.IQIOFrequency;
import mekanism.api.security.ISecurityObject;
import mekanism.api.security.ISecurityUtils;
import mekanism.api.security.SecurityMode;

import appeng.api.AECapabilities;
import appeng.api.config.Actionable;
import appeng.api.networking.GridHelper;
import appeng.api.networking.security.IActionSource;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.KeyCounter;
import appeng.api.storage.MEStorage;
import appeng.core.localization.ChemicalText;

/**
 * Lets a storage bus on the front of a QIO dashboard access the items of its frequency. The generic type captures both
 * the block entity and the QIO component without depending on the Mekanism block entity class.
 */
class QioStorageAdapter<D extends BlockEntity & IQIOComponent & ISecurityObject> implements MEStorage {

    private static final Map<IHashedItem, AEItemKey> CACHE = new WeakHashMap<>();

    private final D dashboard;
    private final Direction queriedSide;
    @Nullable
    private final UUID owner;

    private QioStorageAdapter(D dashboard, Direction queriedSide, @Nullable UUID owner) {
        this.dashboard = dashboard;
        this.queriedSide = queriedSide;
        this.owner = owner;
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    static void registerCapability(RegisterCapabilitiesEvent event) {
        var dashboardBlock = BuiltInRegistries.BLOCK
                .get(ResourceLocation.fromNamespaceAndPath(MekanismSupport.MOD_ID, "qio_dashboard"));

        event.registerBlock(AECapabilities.ME_STORAGE, (level, pos, state, be, side) -> {
            if (side == null || !(be instanceof IQIOComponent) || !(be instanceof ISecurityObject)) {
                return null;
            }

            // The player who placed the storage bus decides the access to private frequencies
            var host = GridHelper.getNodeHost(level, pos.relative(side));
            if (host == null) {
                return null;
            }

            var source = host.getGridNode(side.getOpposite());
            if (source == null) {
                source = host.getGridNode(null);
            }
            if (source == null) {
                return null;
            }

            QioStorageAdapter<?> adapter = new QioStorageAdapter((BlockEntity) be, side,
                    source.getOwningPlayerProfileId());
            return adapter.getFrequency() != null ? adapter : null;
        }, dashboardBlock);
    }

    @Nullable
    private IQIOFrequency getFrequency() {
        if (dashboard.getBlockState().getValue(BlockStateProperties.FACING).getOpposite() != queriedSide) {
            return null;
        }

        var frequency = dashboard.getQIOFrequency();
        if (frequency == null || !frequency.isValid()) {
            return null;
        }

        var utils = ISecurityUtils.INSTANCE;
        var securityMode = utils.getSecurityMode(() -> dashboard, () -> dashboard, dashboard.getLevel().isClientSide());

        if (securityMode != SecurityMode.PUBLIC
                && !utils.canAccessObject(owner, dashboard, dashboard.getLevel().isClientSide())) {
            return null;
        }

        return frequency;
    }

    @Override
    public long insert(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (what instanceof AEItemKey itemKey && amount > 0) {
            var frequency = getFrequency();
            if (frequency != null) {
                return frequency.massInsert(itemKey.toStack(), amount, Action.fromFluidAction(mode.getFluidAction()));
            }
        }

        return 0;
    }

    @Override
    public long extract(AEKey what, long amount, Actionable mode, IActionSource source) {
        if (what instanceof AEItemKey itemKey && amount > 0) {
            var frequency = getFrequency();
            if (frequency != null) {
                return frequency.massExtract(itemKey.toStack(), amount, Action.fromFluidAction(mode.getFluidAction()));
            }
        }

        return 0;
    }

    @Override
    public void getAvailableStacks(KeyCounter out) {
        var frequency = getFrequency();
        if (frequency != null) {
            frequency.forAllHashedStored((type, count) -> out.add(
                    CACHE.computeIfAbsent(type, it -> AEItemKey.of(it.getInternalStack())), count));
        }
    }

    @Override
    public Component getDescription() {
        var frequency = getFrequency();
        return ChemicalText.QioFrequency.text(frequency != null ? frequency.getName() : "?");
    }
}
