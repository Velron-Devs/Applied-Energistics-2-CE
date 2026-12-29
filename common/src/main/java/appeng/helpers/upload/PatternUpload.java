/*
 * Ported from AE2 Auto Pattern Upload (https://github.com/GaLicn/AE2-Auto-Pattern-Upload) by GaLi.
 * Licensed under the GNU Lesser General Public License v3.0 or later, see
 * META-INF/licenses/AE2AutoPatternUpload.txt.
 */

package appeng.helpers.upload;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.inventories.InternalInventory;
import appeng.api.networking.IGrid;
import appeng.core.localization.UploadText;
import appeng.core.network.clientbound.PatternProviderListPacket;
import appeng.helpers.patternprovider.PatternContainer;
import appeng.menu.me.items.PatternEncodingTermMenu;
import appeng.platform.network.PacketDistributor;

/**
 * Server side of uploading the encoded pattern of a pattern encoding terminal into a pattern provider of its network.
 * The client refers to providers by their index in the list it was last sent, which the server keeps.
 */
public final class PatternUpload {

    private List<PatternContainer> targets = List.of();

    public void sendProviders(PatternEncodingTermMenu menu, ServerPlayer player, Slot encodedSlot) {
        var pattern = encodedSlot.getItem();
        if (!PatternDetailsHelper.isEncodedPattern(pattern)) {
            player.sendSystemMessage(UploadText.UploadFailed.text());
            return;
        }

        var found = new ArrayList<PatternContainer>();
        var entries = new ArrayList<PatternProviderListPacket.Entry>();
        var grid = getGrid(menu);
        if (grid != null) {
            for (var machineClass : grid.getMachineClasses()) {
                if (!PatternContainer.class.isAssignableFrom(machineClass)) {
                    continue;
                }
                Class<? extends PatternContainer> containerClass = machineClass.asSubclass(PatternContainer.class);
                for (PatternContainer provider : grid.getActiveMachines(containerClass)) {
                    if (!provider.isVisibleInTerminal()) {
                        continue;
                    }
                    var inventory = provider.getTerminalPatternInventory();
                    int emptySlots = countEmptySlots(inventory);
                    if (emptySlots > 0 && inventory.simulateAdd(pattern.copyWithCount(1)).isEmpty()) {
                        found.add(provider);
                        entries.add(new PatternProviderListPacket.Entry(provider.getTerminalGroup().name(),
                                emptySlots));
                    }
                }
            }
        }
        targets = found;
        PacketDistributor.sendToPlayer(player, new PatternProviderListPacket(menu.containerId, entries));
    }

    /**
     * Moves the encoded pattern into the provider.
     *
     * @param reportSuccess Tells the player where the pattern went, used when the provider was chosen automatically.
     */
    public void upload(PatternEncodingTermMenu menu, ServerPlayer player, Slot encodedSlot, int index,
            boolean reportSuccess) {
        var grid = getGrid(menu);
        ItemStack pattern = encodedSlot.getItem();
        if (grid == null || index < 0 || index >= targets.size() || !PatternDetailsHelper.isEncodedPattern(pattern)) {
            player.sendSystemMessage(UploadText.UploadFailed.text());
            return;
        }

        var provider = targets.get(index);
        // The provider may have been removed or disconnected since the list was sent
        if (provider.getGrid() != grid || !provider.isVisibleInTerminal()
                || !provider.getTerminalPatternInventory().addItems(pattern.copyWithCount(1)).isEmpty()) {
            player.sendSystemMessage(UploadText.UploadFailed.text());
            return;
        }

        var rest = pattern.copy();
        rest.shrink(1);
        encodedSlot.set(rest);
        if (reportSuccess) {
            player.sendSystemMessage(UploadText.Uploaded.text(provider.getTerminalGroup().name()));
        }
    }

    @Nullable
    private static IGrid getGrid(PatternEncodingTermMenu menu) {
        var node = menu.getGridNode();
        if (node == null || !node.isActive() || !menu.getLinkStatus().connected()) {
            return null;
        }
        return node.getGrid();
    }

    private static int countEmptySlots(InternalInventory inventory) {
        int empty = 0;
        for (int slot = 0; slot < inventory.size(); slot++) {
            if (inventory.getStackInSlot(slot).isEmpty()) {
                empty++;
            }
        }
        return empty;
    }
}
