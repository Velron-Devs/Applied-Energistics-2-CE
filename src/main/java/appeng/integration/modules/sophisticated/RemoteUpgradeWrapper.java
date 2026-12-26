package appeng.integration.modules.sophisticated;

import java.util.function.Consumer;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import net.p3pp3rf1y.sophisticatedcore.api.IStorageWrapper;
import net.p3pp3rf1y.sophisticatedcore.init.ModCoreDataComponents;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogic;
import net.p3pp3rf1y.sophisticatedcore.upgrades.ITickableUpgrade;
import net.p3pp3rf1y.sophisticatedcore.upgrades.UpgradeWrapperBase;

public class RemoteUpgradeWrapper extends UpgradeWrapperBase<RemoteUpgradeWrapper, RemoteUpgradeItem>
        implements ITickableUpgrade {
    private static final String DATA = "ae2remote";

    private final FilterLogic filterLogic;
    /** The entity that carried the storage in the last tick, null for placed blocks. */
    @Nullable
    protected Entity holder;

    public RemoteUpgradeWrapper(IStorageWrapper storageWrapper, ItemStack upgrade,
            Consumer<ItemStack> upgradeSaveHandler) {
        super(storageWrapper, upgrade, upgradeSaveHandler);
        filterLogic = new FilterLogic(upgrade, upgradeSaveHandler, Math.max(1, upgradeItem.kind().filterSlots()),
                ModCoreDataComponents.FILTER_ATTRIBUTES);
        filterLogic.setAllowByDefault(!upgradeItem.kind().hasAllowToggle());
    }

    public RemoteKind kind() {
        return upgradeItem.kind();
    }

    public FilterLogic getFilterLogic() {
        return filterLogic;
    }

    public IStorageWrapper storage() {
        return storageWrapper;
    }

    /** Saves changes made directly to the components of the upgrade. */
    public void saveUpgrade() {
        save();
    }

    private CompoundTag data() {
        return upgrade.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getCompound(DATA);
    }

    public int getSetting(String name) {
        return data().getInt(name);
    }

    public void setSetting(String name, int value) {
        var settings = data();
        settings.putInt(name, value);
        CustomData.update(DataComponents.CUSTOM_DATA, upgrade, tag -> tag.put(DATA, settings));
        save();
    }

    /** Deposit and restock run on their own instead of only when the button is pressed. */
    public boolean isAuto() {
        return getSetting("auto") != 0;
    }

    /** Inverts the default priority (network first), direction (tank to network) or output (network). */
    public boolean preferStorage() {
        return getSetting("source") != 0;
    }

    /** The level the experience pump keeps the player at. */
    public int targetLevel() {
        return data().contains("level") ? getSetting("level") : 10;
    }

    /** The levels moved by the buttons of the experience pump. */
    public int manualLevels() {
        return Math.max(1, getSetting("levels"));
    }

    public int mode() {
        return kind().modes() == 0 ? 0 : Math.floorMod(getSetting("mode"), kind().modes());
    }

    @Override
    public void tick(@Nullable Entity entity, Level level, BlockPos pos) {
        if (level.isClientSide()) {
            return;
        }
        holder = entity;
        if (!isEnabled() || isInCooldown(level)) {
            return;
        }
        setCooldown(level, RemoteActions.interval(kind()));
        if (entity instanceof Player p && (p.isSpectator() || !p.isAlive())) {
            return;
        }
        var player = entity instanceof ServerPlayer serverPlayer ? serverPlayer : null;
        var network = network(level, entity != null ? entity.position() : Vec3.atCenterOf(pos), player);
        if (network != null) {
            RemoteActions.tick(this, network, level, pos, entity, player);
        }
    }

    @Nullable
    public RemoteNetwork network(Level level, Vec3 position, @Nullable Player player) {
        return RemoteNetwork.find(upgrade, level, position, player);
    }
}
