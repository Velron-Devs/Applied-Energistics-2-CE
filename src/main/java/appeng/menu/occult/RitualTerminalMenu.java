package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.RitualTerminalBlockEntity;
import appeng.core.network.occult.RitualTerminalStatePayload;
import appeng.helpers.occult.RitualTerminalEntry;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;

public class RitualTerminalMenu extends AbstractContainerMenu {
   public static final int BUTTON_CANCEL_BASE = 1000;
   private static final int REFRESH_TICKS = 20;
   private final RitualTerminalBlockEntity terminal;
   private final Player player;
   private List<RitualTerminalEntry> entries = List.of();
   private int ticksUntilRefresh;
   private RitualTerminalStatePayload lastSent;

   public RitualTerminalMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, terminalAt(inventory.player, buf.readBlockPos()));
   }

   public RitualTerminalMenu(int containerId, Inventory inventory, RitualTerminalBlockEntity terminal) {
      super(ModRegistry.RITUAL_TERMINAL_MENU.get(), containerId);
      this.terminal = terminal;
      this.player = inventory.player;
   }

   private static RitualTerminalBlockEntity terminalAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof RitualTerminalBlockEntity terminal) {
         return terminal;
      } else {
         throw new IllegalStateException("Terminal Ritualístico não encontrado em " + pos);
      }
   }

   public List<RitualTerminalEntry> entries() {
      return this.entries;
   }

   public void applyState(List<RitualTerminalEntry> entries) {
      this.entries = List.copyOf(entries);
   }

   private void refreshSoon() {
      this.ticksUntilRefresh = 0;
   }

   public void broadcastChanges() {
      super.broadcastChanges();
      if (this.player instanceof ServerPlayer serverPlayer && --this.ticksUntilRefresh <= 0) {
         this.ticksUntilRefresh = 20;
         RitualTerminalStatePayload state = new RitualTerminalStatePayload(this.containerId, this.terminal.entries());
         if (!state.equals(this.lastSent)) {
            PacketDistributor.sendToPlayer(serverPlayer, state, new CustomPacketPayload[0]);
            this.lastSent = state;
         }
      }
   }

   public boolean clickMenuButton(Player player, int id) {
      int index = id - 1000;
      if (index >= 0 && this.lastSent != null && index < this.lastSent.entries().size() && this.stillValid(player)) {
         RitualTerminalEntry entry = this.lastSent.entries().get(index);
         if (entry.canCancel() && this.terminal.cancelSummonerAt(entry.pos())) {
            this.refreshSoon();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      return ItemStack.EMPTY;
   }

   public boolean stillValid(Player player) {
      return !this.terminal.isRemoved() && player.distanceToSqr(this.terminal.getBlockPos().getCenter()) <= 64.0;
   }
}
