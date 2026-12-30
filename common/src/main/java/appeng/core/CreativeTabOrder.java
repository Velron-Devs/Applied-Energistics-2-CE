package appeng.core;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/**
 * Keeps all storage cells and their parts together in the creative tab. They are grouped by what they store, and within
 * that go housing, components, cells, typeless cells and portable cells, each from small to large.
 */
final class CreativeTabOrder {
    private static final List<String> KINDS = List.of("item", "fluid", "chemical", "energy", "xp", "source", "mana",
            "blood",
            "soul", "mob_soul",
            "bulk", "infinity", "spatial");

    private static final int HOUSING = 0;
    private static final int COMPONENT = 1;
    private static final int CELL = 2;
    private static final int TYPELESS = 3;
    private static final int PORTABLE = 4;

    private static final Pattern SIZED_CELL = Pattern
            .compile("(typeless_|portable_)?(mob_soul|[a-z]+)_(?:storage_)?cell_(\\d+)([kmbtq]?)");
    private static final Pattern SIZED_COMPONENT = Pattern.compile("(?:([a-z]+)_)?cell_component_(\\d+)([kmbtq]?)");
    private static final Pattern CELL_HOUSING = Pattern.compile("([a-z]+)_cell_housing(?:_([mbtq]))?");

    private CreativeTabOrder() {
    }

    /**
     * Passes on what the contents give, with the cells moved to where the first of them was.
     */
    static void accept(Consumer<CreativeModeTab.Output> contents, CreativeModeTab.Output output) {
        record Entry(ItemStack stack, CreativeModeTab.TabVisibility visibility) {
        }

        var entries = new ArrayList<Entry>();
        contents.accept((stack, visibility) -> entries.add(new Entry(stack, visibility)));
        for (var entry : sort(entries,
                entry -> BuiltInRegistries.ITEM.getKey(entry.stack().getItem()).getPath())) {
            output.accept(entry.stack(), entry.visibility());
        }
    }

    static <T> List<T> sort(List<T> entries, Function<T, String> getId) {
        record Cell<T>(T entry, long position) {
        }

        var result = new ArrayList<T>(entries.size());
        var cells = new ArrayList<Cell<T>>();
        var start = 0;
        for (var entry : entries) {
            var position = getPosition(getId.apply(entry));
            if (position < 0) {
                result.add(entry);
            } else {
                if (cells.isEmpty()) {
                    start = result.size();
                }
                cells.add(new Cell<>(entry, position));
            }
        }
        cells.sort(Comparator.comparingLong(Cell::position));
        result.addAll(start, cells.stream().map(Cell::entry).toList());
        return result;
    }

    /**
     * @return The position among the cells, or -1 for any other item.
     */
    private static long getPosition(String id) {
        switch (id) {
            case "creative_storage_cell", "creative_mana_storage_cell" -> {
                return 0;
            }
            case "bulk_cell_component" -> {
                return getPosition("bulk", COMPONENT, 0);
            }
            case "bulk_item_cell" -> {
                return getPosition("bulk", CELL, 0);
            }
        }
        if (id.startsWith("infinity_") && id.endsWith("_cell")) {
            // They stay in the order in which they are registered
            return getPosition("infinity", CELL, 0);
        }
        var housing = CELL_HOUSING.matcher(id);
        if (housing.matches()) {
            return getPosition(housing.group(1), HOUSING,
                    getSize("0", housing.group(2) == null ? "" : housing.group(2)));
        }
        var component = SIZED_COMPONENT.matcher(id);
        if (component.matches()) {
            var size = getSize(component.group(2), component.group(3));
            // Those without a kind are for all cells
            return component.group(1) == null ? 1 + size : getPosition(component.group(1), COMPONENT, size);
        }
        var cell = SIZED_CELL.matcher(id);
        if (cell.matches()) {
            var variant = cell.group(1) == null ? CELL : cell.group(1).equals("typeless_") ? TYPELESS : PORTABLE;
            return getPosition(cell.group(2), variant, getSize(cell.group(3), cell.group(4)));
        }
        return -1;
    }

    private static long getPosition(String kind, int variant, long size) {
        var index = KINDS.indexOf(kind);
        return index < 0 ? -1 : (index + 1) * 1_000_000L + variant * 100_000L + size;
    }

    private static long getSize(String number, String unit) {
        return (unit.isEmpty() ? 0 : "kmbtq".indexOf(unit) * 1000L) + Integer.parseInt(number);
    }
}
