package appeng.blockentity.occult;

import appeng.api.networking.IGrid;
import appeng.block.occult.RitualTerminalBlock;
import appeng.core.definitions.occult.ModRegistry;
import appeng.menu.occult.RitualTerminalMenu;
import appeng.api.integrations.occultism.summoner.SummonTarget;
import appeng.helpers.occult.RitualTerminalEntry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class RitualTerminalBlockEntity extends AbstractGridBlockEntity implements MenuProvider {
   public RitualTerminalBlockEntity(BlockPos pos, BlockState state) {
      super(
         (BlockEntityType<?>)ModRegistry.RITUAL_TERMINAL_BE.get(),
         pos,
         state,
         state.hasProperty(RitualTerminalBlock.FACING)
            ? EnumSet.complementOf(EnumSet.of((Direction)state.getValue(RitualTerminalBlock.FACING)))
            : Set.of(Direction.values()),
         1.0
      );
   }

   @Override
   protected void tickWork(int tickCounter) {
   }

   public List<RitualTerminalEntry> entries() {
      IGrid grid = this.mainNode.getGrid();
      if (grid != null && this.level != null) {
         List<RitualTerminalEntry> entries = new ArrayList<>();

         for (RitualChamberBlockEntity chamber : grid.getMachines(RitualChamberBlockEntity.class)) {
            int running = chamber.runningCount();
            entries.add(
               new RitualTerminalEntry(
                  chamber.getBlockPos(),
                  chamber.getBlockState().getBlock().getName(),
                  running == 0
                     ? Component.translatable("gui.ae2.terminal.chamber_idle", new Object[]{running, chamber.ritualCapacity()})
                     : Component.translatable(
                        "gui.ae2.terminal.chamber_status", new Object[]{running, chamber.ritualCapacity(), (chamber.remainingTicks() + 19) / 20}
                     ),
                  -1,
                  false,
                  Optional.ofNullable(chamber.lastProblem)
               )
            );
         }

         for (SummonerBlockEntity summoner : grid.getMachines(SummonerBlockEntity.class)) {
            SummonTarget current = summoner.current();
            Component status = current == null
               ? Component.translatable("gui.ae2.terminal.summoner_idle", new Object[]{summoner.pendingCount()})
               : Component.translatable(
                  "gui.ae2.terminal.summoner_active", new Object[]{summoner.displayName(current), summoner.progressPercent(), summoner.pendingCount()}
               );
            entries.add(
               new RitualTerminalEntry(
                  summoner.getBlockPos(),
                  summoner.getDisplayName(),
                  status,
                  current == null ? -1 : summoner.progressPercent(),
                  current != null,
                  Optional.ofNullable(summoner.lastProblem())
               )
            );
         }

         entries.sort(Comparator.comparing(RitualTerminalEntry::pos));
         return List.copyOf(entries);
      } else {
         return List.of();
      }
   }

   public boolean cancelSummonerAt(BlockPos pos) {
      IGrid grid = this.mainNode.getGrid();
      return grid != null
            && this.level.getBlockEntity(pos) instanceof SummonerBlockEntity summoner
            && grid.getMachines(SummonerBlockEntity.class).contains(summoner)
         ? summoner.cancelCurrent()
         : false;
   }

   public Component getDisplayName() {
      return this.getBlockState().getBlock().getName();
   }

   @Nullable
   public AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
      return new RitualTerminalMenu(containerId, inventory, this);
   }

   @Override
   List<Component> describeStatus() {
      List<RitualTerminalEntry> entries = this.entries();
      List<Component> lines = new ArrayList<>();
      lines.add(Component.translatable("message.ae2.terminal.title"));
      lines.add(Component.translatable("message.ae2.terminal.machine_count", new Object[]{entries.size()}));
      this.addNetworkStatus(lines);
      return lines;
   }
}
