package appeng.server.occult;

import appeng.helpers.occult.ChamberTier;
import appeng.api.integrations.occultism.spirit.CapturedSpirit;
import com.klikli_dev.occultism.common.entity.job.SpiritJobFactory;
import com.klikli_dev.occultism.common.entity.spirit.SpiritEntity;
import com.klikli_dev.occultism.registry.OccultismSpiritJobs;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.ResourceLocationArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.jetbrains.annotations.Nullable;

public final class SpiritSummonCommand {
   private SpiritSummonCommand() {
   }

   public static void register(RegisterCommandsEvent event) {
      LiteralArgumentBuilder<CommandSourceStack> spirit = Commands.literal("spirit");

      for (ChamberTier tier : ChamberTier.values()) {
         if (tier != ChamberTier.EMPTY) {
            spirit.then(
               ((LiteralArgumentBuilder)Commands.literal(tier.getSerializedName()).executes(ctx -> summon((CommandSourceStack)ctx.getSource(), tier, null)))
                  .then(
                     Commands.argument("job", ResourceLocationArgument.id())
                        .suggests((ctx, builder) -> SharedSuggestionProvider.suggestResource(OccultismSpiritJobs.REGISTRY.keySet(), builder))
                        .executes(ctx -> summon((CommandSourceStack)ctx.getSource(), tier, ResourceLocationArgument.getId(ctx, "job")))
                  )
            );
         }
      }

      event.getDispatcher()
         .register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal("ae2").requires(source -> source.hasPermission(2))).then(spirit));
   }

   private static int summon(CommandSourceStack source, ChamberTier tier, @Nullable ResourceLocation job) {
      Entity executor = source.getEntity();
      SpiritEntity spirit = spawn(source.getLevel(), BlockPos.containing(source.getPosition()), tier, job, executor instanceof Player player ? player : null);
      if (spirit == null) {
         source.sendFailure(Component.translatable("commands.ae2.spirit.unknown_job", new Object[]{String.valueOf(job)}));
         return 0;
      } else {
         source.sendSuccess(
            () -> job == null
               ? Component.translatable("commands.ae2.spirit.summoned", new Object[]{spirit.getType().getDescription()})
               : Component.translatable("commands.ae2.spirit.summoned_with_job", new Object[]{spirit.getType().getDescription(), job.toString()}),
            true
         );
         return 1;
      }
   }

   @Nullable
   public static SpiritEntity spawn(ServerLevel level, BlockPos at, ChamberTier tier, @Nullable ResourceLocation job, @Nullable Player owner) {
      SpiritJobFactory factory = null;
      if (job != null) {
         factory = (SpiritJobFactory)OccultismSpiritJobs.REGISTRY.get(job);
         if (factory == null) {
            return null;
         }
      }

      EntityType<?> type = CapturedSpirit.ofTier(tier).entityType();
      if (type.spawn(level, null, owner, at, MobSpawnType.COMMAND, false, false) instanceof SpiritEntity spirit) {
         if (owner != null) {
            spirit.tame(owner);
         }

         if (factory != null) {
            spirit.setJob(factory.create(spirit));
         }

         return spirit;
      } else {
         return null;
      }
   }
}
