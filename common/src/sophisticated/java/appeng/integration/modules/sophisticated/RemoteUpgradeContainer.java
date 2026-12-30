package appeng.integration.modules.sophisticated;

import org.jetbrains.annotations.Nullable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.p3pp3rf1y.sophisticatedcore.common.gui.StorageContainerMenuBase;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerBase;
import net.p3pp3rf1y.sophisticatedcore.common.gui.UpgradeContainerType;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogic;
import net.p3pp3rf1y.sophisticatedcore.upgrades.FilterLogicContainer;

public class RemoteUpgradeContainer extends UpgradeContainerBase<RemoteUpgradeWrapper, RemoteUpgradeContainer> {
    public static final UpgradeContainerType<RemoteUpgradeWrapper, RemoteUpgradeContainer> TYPE = new UpgradeContainerType<>(
            RemoteUpgradeContainer::new);

    /** Most items a filter slot can ask for. */
    private static final int MAX_AMOUNT = 4096;

    private final FilterLogicContainer<FilterLogic> filter;

    public RemoteUpgradeContainer(Player player, int upgradeContainerId, RemoteUpgradeWrapper wrapper,
            UpgradeContainerType<RemoteUpgradeWrapper, RemoteUpgradeContainer> type) {
        super(player, upgradeContainerId, wrapper, type);
        // The terminal upgrades have no filter
        filter = new FilterLogicContainer<>(() -> getUpgradeWrapper().getFilterLogic(), this,
                wrapper.kind().filterSlots() > 0 ? slots::add : slot -> {
                });
    }

    public FilterLogicContainer<FilterLogic> getFilter() {
        return filter;
    }

    /** Changes a setting on both sides. */
    public void changeSetting(String name, int value) {
        getUpgradeWrapper().setSetting(name, value);
        sendDataToServer(() -> {
            var data = new CompoundTag();
            data.putString("setting", name);
            data.putInt("value", value);
            return data;
        });
    }

    /** Opens the terminal, deposits or restocks. */
    public void runAction() {
        sendBooleanToServer("action", true);
    }

    /** Stores (negative) or takes (positive) the given levels of experience, 0 stores everything. */
    public void moveExperience(int levels) {
        sendDataToServer(() -> {
            var data = new CompoundTag();
            data.putInt("xp", levels);
            return data;
        });
    }

    /** Sends the stack of a slot of the open storage into the network. */
    public void sendSlot(int menuSlot) {
        sendDataToServer(() -> {
            var data = new CompoundTag();
            data.putInt("send", menuSlot);
            return data;
        });
    }

    /** @return The largest accepted value of a setting, 0 if there is no such setting. */
    public static int maxValue(String name) {
        if (name.matches("amount[0-9]")) {
            return MAX_AMOUNT;
        }
        if (name.matches("cond[0-9]")) {
            return RemoteActions.CONDITIONS - 1;
        }
        return switch (name) {
            case "auto", "source", "world", "mend" -> 1;
            case "mode" -> 3;
            case "direction" -> RemoteXp.DIRECTIONS - 1;
            case "level", "levels" -> RemoteXp.MAX_LEVEL;
            default -> 0;
        };
    }

    @Override
    public void handlePacket(CompoundTag data) {
        if (data.contains("setting")) {
            var name = data.getString("setting");
            int max = maxValue(name);
            if (max > 0) {
                getUpgradeWrapper().setSetting(name, Math.clamp(data.getInt("value"), 0, max));
            }
        } else if (data.contains("action")) {
            if (player instanceof ServerPlayer serverPlayer && !serverPlayer.isSpectator()) {
                runAction(serverPlayer);
            }
        } else if (data.contains("xp")) {
            if (player instanceof ServerPlayer serverPlayer && !serverPlayer.isSpectator()) {
                moveExperience(serverPlayer, data.getInt("xp"));
            }
        } else if (data.contains("send")) {
            if (player instanceof ServerPlayer serverPlayer && !serverPlayer.isSpectator()) {
                sendSlot(serverPlayer, data.getInt("send"));
            }
        } else {
            filter.handlePacket(data);
        }
    }

    @Nullable
    private RemoteNetwork connect(ServerPlayer serverPlayer) {
        var network = getUpgradeWrapper().network(serverPlayer.level(), serverPlayer.position(), serverPlayer);
        if (network == null) {
            serverPlayer.displayClientMessage(Component.translatable("ae2remote.not_connected"), true);
        }
        return network;
    }

    private void moveExperience(ServerPlayer serverPlayer, int levels) {
        var wrapper = getUpgradeWrapper();
        if (!wrapper.isEnabled() || wrapper.kind() != RemoteKind.XP_PUMP) {
            return;
        }
        var network = connect(serverPlayer);
        if (network == null) {
            return;
        }
        levels = Math.clamp(levels, -RemoteXp.MAX_LEVEL, RemoteXp.MAX_LEVEL);
        if (levels > 0) {
            RemoteXp.takeLevels(network, serverPlayer, levels);
        } else if (levels < 0) {
            RemoteXp.storeLevels(network, serverPlayer, -levels);
        } else {
            RemoteXp.store(network, serverPlayer, Long.MAX_VALUE);
        }
    }

    private void sendSlot(ServerPlayer serverPlayer, int index) {
        var wrapper = getUpgradeWrapper();
        if (!wrapper.isEnabled() || !wrapper.kind().acceptsSentSlots()
                || !(serverPlayer.containerMenu instanceof StorageContainerMenuBase<?> menu)
                || !menu.getUpgradeContainers().containsValue(this) || index < 0
                || !menu.isStorageInventorySlot(index)) {
            return;
        }
        var slot = menu.getSlot(index);
        var network = connect(serverPlayer);
        if (network == null) {
            return;
        }
        while (slot.hasItem() && slot.mayPickup(serverPlayer)) {
            var present = slot.getItem();
            var probe = present.copyWithCount(Math.min(present.getCount(), present.getMaxStackSize()));
            int accepted = probe.getCount() - network.insert(probe, true).getCount();
            if (accepted <= 0) {
                break;
            }
            var taken = slot.remove(accepted);
            if (taken.isEmpty()) {
                break;
            }
            var rest = network.insert(taken, false);
            if (!rest.isEmpty()) {
                slot.safeInsert(rest);
                break;
            }
        }
        slot.setChanged();
    }

    private void runAction(ServerPlayer serverPlayer) {
        var wrapper = getUpgradeWrapper();
        if (!wrapper.isEnabled()) {
            return;
        }
        switch (wrapper.kind()) {
            case TERMINAL, CRAFTING -> {
                // The storage menu stops being valid if the player loses access to the storage
                var storageMenu = serverPlayer.containerMenu;
                var upgrade = wrapper.getUpgradeStack();
                var upgrades = wrapper.storage().getUpgradeHandler();
                RemoteMenus.open(serverPlayer, wrapper, () -> {
                    if (!storageMenu.stillValid(serverPlayer)) {
                        return false;
                    }
                    for (int i = 0; i < SophisticatedPlatform.slots(upgrades); i++) {
                        if (upgrades.getStackInSlot(i) == upgrade) {
                            return true;
                        }
                    }
                    return false;
                });
            }
            case DEPOSIT, RESTOCK -> {
                var network = connect(serverPlayer);
                if (network == null) {
                    return;
                }
                if (wrapper.kind() == RemoteKind.DEPOSIT) {
                    RemoteActions.deposit(wrapper, network);
                } else {
                    RemoteActions.restock(wrapper, network);
                }
            }
            default -> {
            }
        }
    }
}
