package appeng.helpers.occult;

import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.blockentity.crafting.MolecularAssemblerBlockEntity;
import appeng.blockentity.misc.InscriberBlockEntity;
import appeng.helpers.patternprovider.PatternProviderLogicHost;
import appeng.me.helpers.IGridConnectedBlockEntity;
import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockState;

public final class MarbasWorkshop {
   public static final TagKey<Block> IGNORES = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("ae2", "marbas_ignores"));
   private static final int RESCAN = 20;
   private static final Set<MarbasWorkshop.Target> DONE = new HashSet<>();
   private static int doneTick = -1;
   private final List<MarbasWorkshop.Target> targets = new ArrayList<>();
   private int sinceScan = 20;
   private int accelerated;

   public int accelerated() {
      return this.accelerated;
   }

   public void tick(IGrid grid, int serverTick) {
      if (++this.sinceScan >= 20) {
         this.sinceScan = 0;
         this.scan(grid);
      }

      if (serverTick != doneTick) {
         DONE.clear();
         doneTick = serverTick;
      }

      this.accelerated = 0;

      for (MarbasWorkshop.Target target : this.targets) {
         if (DONE.add(target) && accelerate(target)) {
            this.accelerated++;
         }
      }
   }

   public void reset() {
      this.targets.clear();
      this.sinceScan = 20;
      this.accelerated = 0;
   }

   private void scan(IGrid grid) {
      this.targets.clear();
      Set<MarbasWorkshop.Target> seen = new HashSet<>();

      for (IGridNode node : grid.getNodes()) {
         if (node.getOwner() instanceof PatternProviderLogicHost host) {
            BlockEntity provider = host.getBlockEntity();
            if (provider != null && provider.getLevel() instanceof ServerLevel level) {
               for (Direction side : host.getTargets()) {
                  MarbasWorkshop.Target target = new MarbasWorkshop.Target(level, provider.getBlockPos().relative(side));
                  if (seen.add(target)) {
                     this.targets.add(target);
                  }
               }
            }
         }
      }
   }

   private static boolean accelerate(MarbasWorkshop.Target target) {
      ServerLevel level = target.level();
      BlockPos pos = target.pos();
      if (level.isLoaded(pos) && level.shouldTickBlocksAt(pos)) {
         BlockEntity machine = level.getBlockEntity(pos);
         return machine != null
               && !machine.isRemoved()
               && !(machine instanceof PatternProviderLogicHost)
               && !(machine instanceof ConclaveThroneBlockEntity)
               && !machine.getBlockState().is(IGNORES)
            ? tickAgain(level, machine)
            : false;
      } else {
         return false;
      }
   }

   private static <T extends BlockEntity> boolean tickAgain(ServerLevel level, T machine) {
      if (!(machine instanceof MolecularAssemblerBlockEntity) && !(machine instanceof InscriberBlockEntity)) {
         BlockState state = machine.getBlockState();
         BlockEntityTicker<T> ticker = state.getTicker(level, (net.minecraft.world.level.block.entity.BlockEntityType<T>) machine.getType());
         if (ticker == null) {
            return false;
         }

         ticker.tick(level, machine.getBlockPos(), state, machine);
         return true;
      } else {
         IGridNode node = ((IGridConnectedBlockEntity)machine).getMainNode().getNode();
         if (node != null && node.isActive()) {
            ((IGridTickable)machine).tickingRequest(node, 1);
            return true;
         } else {
            return false;
         }
      }
   }

   private record Target(ServerLevel level, BlockPos pos) {
   }
}
