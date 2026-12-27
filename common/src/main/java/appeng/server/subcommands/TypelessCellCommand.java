package appeng.server.subcommands;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

import java.util.Comparator;
import java.util.UUID;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

import org.jetbrains.annotations.Nullable;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.UuidArgument;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;

import appeng.api.ids.AEComponents;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.core.localization.PlayerMessages;
import appeng.items.storage.BasicStorageCell;
import appeng.me.cells.BasicCellInventory;
import appeng.me.cells.TypelessCellStorage;
import appeng.server.ISubCommand;

/**
 * Shows the id of the held typeless cell, and gives a new cell for the content of one that was lost.
 */
public class TypelessCellCommand implements ISubCommand {
    @Override
    public void addArguments(LiteralArgumentBuilder<CommandSourceStack> builder) {
        builder.then(literal("recover")
                .requires(source -> source.hasPermission(4))
                .then(argument("id", UuidArgument.uuid())
                        .suggests((ctx, suggestions) -> {
                            var storage = TypelessCellStorage.get();
                            if (storage == null) {
                                return suggestions.buildFuture();
                            }
                            return SharedSuggestionProvider.suggest(storage.getIds().stream().map(UUID::toString),
                                    suggestions);
                        })
                        .executes(ctx -> {
                            var id = UuidArgument.getUuid(ctx, "id");
                            var player = ctx.getSource().getPlayerOrException();
                            var cell = recover(id);
                            if (cell == null) {
                                ctx.getSource().sendFailure(PlayerMessages.TypelessCellIdUnknown.text(id.toString()));
                                return 0;
                            }
                            player.getInventory().placeItemBackInInventory(cell);
                            ctx.getSource().sendSuccess(() -> PlayerMessages.TypelessCellRecovered
                                    .text(player.getDisplayName(), id.toString()), true);
                            return 1;
                        })));
    }

    @Override
    public void call(MinecraftServer srv, CommandContext<CommandSourceStack> ctx, CommandSourceStack sender) {
        var player = sender.getPlayer();
        var id = player != null ? player.getMainHandItem().get(AEComponents.STORAGE_CELL_UUID) : null;
        if (id == null) {
            sender.sendFailure(PlayerMessages.TypelessCellHoldOne.text());
            return;
        }
        sender.sendSuccess(() -> PlayerMessages.TypelessCellId
                .text(ComponentUtils.copyOnClickText(id.toString())), false);
    }

    /**
     * @return The largest typeless cell for what is stored under the id, since it is unknown which one held it. Null if
     *         there is nothing.
     */
    @Nullable
    public static ItemStack recover(UUID id) {
        var storage = TypelessCellStorage.get();
        if (storage == null || storage.getContent(id).isEmpty()) {
            return null;
        }
        var content = storage.getContent(id);
        var keyType = content.getFirst().what().getType();
        var cell = AEItems.getItems().stream()
                .filter(definition -> definition.asItem() instanceof BasicStorageCell item
                        && item.getKeyType() == keyType
                        && item.getTotalTypes(ItemStack.EMPTY) == BasicStorageCell.UNLIMITED_TYPES)
                .max(Comparator.comparingLong(
                        definition -> ((BasicStorageCell) definition.asItem()).getBytes(ItemStack.EMPTY)));
        if (cell.isEmpty()) {
            return null;
        }
        var stack = cell.get().stack();
        stack.set(AEComponents.STORAGE_CELL_UUID, id);
        stack.set(AEComponents.STORAGE_CELL_SUMMARY, BasicCellInventory.summarize(content,
                content.stream().mapToLong(GenericStack::amount).sum()));
        return stack;
    }
}
