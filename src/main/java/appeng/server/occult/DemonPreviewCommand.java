package appeng.server.occult;

import appeng.blockentity.occult.ConclaveThroneBlockEntity;
import appeng.helpers.occult.Demon;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.jetbrains.annotations.Nullable;

public final class DemonPreviewCommand {
   private static final int RADIUS = 16;

   private DemonPreviewCommand() {
   }

   public static void register(RegisterCommandsEvent event) {
      event.getDispatcher()
         .register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal("ae2").requires(source -> source.hasPermission(2)))
                  .then(preview("demon", "none")))
               .then(preview("demonio", "nenhum"))
         );
   }

   private static LiteralArgumentBuilder<CommandSourceStack> preview(String literal, String clear) {
      LiteralArgumentBuilder<CommandSourceStack> demon = Commands.literal(literal);

      for (Demon d : Demon.values()) {
         demon.then(Commands.literal(d.id()).executes(ctx -> show((CommandSourceStack)ctx.getSource(), d)));
      }

      return (LiteralArgumentBuilder<CommandSourceStack>)demon.then(Commands.literal(clear).executes(ctx -> show((CommandSourceStack)ctx.getSource(), null)));
   }

   private static int show(CommandSourceStack source, @Nullable Demon demon) {
      ConclaveThroneBlockEntity throne = nearest(source.getLevel(), BlockPos.containing(source.getPosition()));
      if (throne == null) {
         source.sendFailure(Component.translatable("commands.ae2.demon.no_throne", new Object[]{16}));
         return 0;
      } else {
         throne.setPreview(demon);
         String where = throne.getBlockPos().toShortString();
         source.sendSuccess(
            () -> demon == null
               ? Component.translatable("commands.ae2.demon.cleared", new Object[]{where})
               : Component.translatable("commands.ae2.demon.shown", new Object[]{demon.displayName(), where}),
            true
         );
         return 1;
      }
   }

   @Nullable
   static ConclaveThroneBlockEntity nearest(ServerLevel level, BlockPos origin) {
      ConclaveThroneBlockEntity best = null;
      double bestDistance = 256.0;
      ChunkPos min = new ChunkPos(origin.offset(-16, 0, -16));
      ChunkPos max = new ChunkPos(origin.offset(16, 0, 16));

      for (int x = min.x; x <= max.x; x++) {
         for (int z = min.z; z <= max.z; z++) {
            LevelChunk chunk = level.getChunkSource().getChunkNow(x, z);
            if (chunk != null) {
               for (BlockEntity be : chunk.getBlockEntities().values()) {
                  double distance = be.getBlockPos().distSqr(origin);
                  if (be instanceof ConclaveThroneBlockEntity throne && distance <= bestDistance) {
                     best = throne;
                     bestDistance = distance;
                  }
               }
            }
         }
      }

      return best;
   }
}
