package appeng.menu.occult;

import appeng.core.definitions.occult.ModRegistry;
import appeng.blockentity.occult.SummonerBlockEntity;
import appeng.items.occult.ThaumaturgicCardItem;
import appeng.core.network.occult.SummonerStatePayload;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import appeng.api.integrations.occultism.summoner.SummonerEntry;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

public class SummonerMenu extends AbstractContainerMenu {
   public static final int BUTTON_CLEAR_QUEUE = 0;
   public static final int BUTTON_STOP_KEEP = 1;
   public static final int BUTTON_CYCLE_ANCHOR = 2;
   public static final int BUTTON_CANCEL_CURRENT = 3;
   public static final int BUTTON_REMOVE_CARD_BASE = 10;
   private static final int DATA_PENDING = 0;
   private static final int DATA_PROGRESS = 1;
   private static final int DATA_ONLINE = 2;
   private static final int DATA_KEEP_COUNT = 3;
   private static final int DATA_ALIVE = 4;
   private static final int DATA_CARD = 5;
   private static final int DATA_COUNT = 7;
   private static final int REFRESH_TICKS = 20;
   private final SummonerBlockEntity summoner;
   private final ContainerData data;
   private final Player player;
   private int ticksUntilRefresh;
   private SummonerStatePayload lastSent;
   private List<SummonerEntry> entries = List.of();
   private Optional<SummonTarget> current = Optional.empty();
   private Optional<Component> problem = Optional.empty();
   private Optional<SummonTarget> keepTarget = Optional.empty();
   private Optional<BlockPos> selectedAnchor = Optional.empty();
   private List<BlockPos> anchors = List.of();

   public SummonerMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
      this(containerId, inventory, summonerAt(inventory.player, buf.readBlockPos()), new SimpleContainerData(7));
   }

   public SummonerMenu(int containerId, Inventory inventory, final SummonerBlockEntity summoner) {
      this(
         containerId,
         inventory,
         summoner,
         new ContainerData() {
            public int get(int index) {
               return switch (index) {
                  case 0 -> summoner.pendingCount();
                  case 1 -> summoner.progressPercent() + 1;
                  case 2 -> summoner.isNodeActive() ? 1 : 0;
                  case 3 -> summoner.keepCount();
                  case 4 -> summoner.keepCount() > 0 ? summoner.aliveCount() : 0;
                  default -> {
                     int slot = index - 5;
                     yield slot >= 0 && slot < 2 && summoner.upgrades().getStackInSlot(slot).getItem() instanceof ThaumaturgicCardItem card
                        ? card.effect().ordinal() + 1
                        : 0;
                  }
               };
            }

            public void set(int index, int value) {
            }

            public int getCount() {
               return 7;
            }
         }
      );
   }

   private SummonerMenu(int containerId, Inventory inventory, SummonerBlockEntity summoner, ContainerData data) {
      super(ModRegistry.SUMMONER_MENU.get(), containerId);
      this.summoner = summoner;
      this.data = data;
      this.player = inventory.player;
      this.addDataSlots(data);
   }

   private static SummonerBlockEntity summonerAt(Player player, BlockPos pos) {
      if (player.level().getBlockEntity(pos) instanceof SummonerBlockEntity summoner) {
         return summoner;
      } else {
         throw new IllegalStateException("Invocador não encontrado em " + pos);
      }
   }

   public SummonerBlockEntity summoner() {
      return this.summoner;
   }

   public int pending() {
      return this.data.get(0);
   }

   public int progress() {
      return this.data.get(1) - 1;
   }

   public boolean online() {
      return this.data.get(2) != 0;
   }

   public int keepCount() {
      return this.data.get(3);
   }

   public int alive() {
      return this.data.get(4);
   }

   @Nullable
   public ThaumaturgicCardItem.Effect card(int slot) {
      int value = this.data.get(5 + slot);
      return value > 0 && value <= ThaumaturgicCardItem.Effect.values().length ? ThaumaturgicCardItem.Effect.values()[value - 1] : null;
   }

   public List<SummonerEntry> entries() {
      return this.entries;
   }

   public Optional<SummonTarget> current() {
      return this.current;
   }

   public Optional<Component> problem() {
      return this.problem;
   }

   public Optional<SummonTarget> keepTarget() {
      return this.keepTarget;
   }

   public Optional<BlockPos> selectedAnchor() {
      return this.selectedAnchor;
   }

   public List<BlockPos> anchors() {
      return this.anchors;
   }

   public void applyState(SummonerStatePayload state) {
      this.entries = state.entries();
      this.current = state.current();
      this.problem = state.problem();
      this.keepTarget = state.keepTarget();
      this.selectedAnchor = state.selectedAnchor();
      this.anchors = state.anchors();
   }

   public void refreshSoon() {
      this.ticksUntilRefresh = 0;
   }

   public void broadcastChanges() {
      super.broadcastChanges();
      if (this.player instanceof ServerPlayer serverPlayer && --this.ticksUntilRefresh <= 0) {
         this.ticksUntilRefresh = 20;
         SummonerStatePayload state = new SummonerStatePayload(
            this.containerId,
            this.summoner.entries(),
            Optional.ofNullable(this.summoner.current()),
            Optional.ofNullable(this.summoner.lastProblem()),
            Optional.ofNullable(this.summoner.keepTarget()),
            Optional.ofNullable(this.summoner.selectedAnchor()),
            this.summoner.availableAnchors()
         );
         if (!state.equals(this.lastSent)) {
            PacketDistributor.sendToPlayer(serverPlayer, state, new CustomPacketPayload[0]);
            this.lastSent = state;
         }
      }
   }

   public boolean clickMenuButton(Player player, int id) {
      if (id == 0) {
         this.summoner.clearQueue();
         return true;
      }

      if (id == 1) {
         this.summoner.stopKeep();
         return true;
      }

      if (id >= 10 && id < 12) {
         return this.summoner.removeCard(id - 10, player);
      }

      if (id == 3) {
         boolean cancelled = this.summoner.cancelCurrent();
         if (cancelled) {
            this.refreshSoon();
         }

         return cancelled;
      } else if (id == 2) {
         this.summoner.cycleAnchor();
         this.refreshSoon();
         return true;
      } else {
         return false;
      }
   }

   public ItemStack quickMoveStack(Player player, int index) {
      return ItemStack.EMPTY;
   }

   public boolean stillValid(Player player) {
      return !this.summoner.isRemoved() && player.distanceToSqr(this.summoner.getBlockPos().getCenter()) <= 64.0;
   }
}
