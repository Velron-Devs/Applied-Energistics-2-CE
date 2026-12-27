package appeng.server.subcommands;

import com.mojang.brigadier.context.CommandContext;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;

import appeng.server.ISubCommand;

public class ChunkLogger implements ISubCommand {
    public void call(MinecraftServer srv, CommandContext<CommandSourceStack> data, CommandSourceStack sender) {
    }
}
