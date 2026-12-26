package appeng.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.jetbrains.annotations.Nullable;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;

/**
 * A boolean expression over the tags of items and fluids, e.g. {@code (c:ores/* | c:raw_materials/*) & !c:ores/coal}.
 * <p>
 * Operators are {@code |} (or {@code ,}), {@code &}, {@code !} and parentheses. {@code *} matches any number of
 * characters. A term without a namespace only has to match the path of a tag.
 */
public final class TagExpression {
    public static final int MAX_LENGTH = 200;

    private static int tagGeneration;

    static {
        NeoForge.EVENT_BUS.addListener((TagsUpdatedEvent event) -> tagGeneration++);
    }

    private final Predicate<List<ResourceLocation>> predicate;
    // Results per item or fluid, since this is evaluated against the whole network inventory
    private final Map<Object, Boolean> cache = new HashMap<>();
    private int cacheGeneration = tagGeneration;

    private TagExpression(Predicate<List<ResourceLocation>> predicate) {
        this.predicate = predicate;
    }

    /**
     * @return null if the expression is blank or malformed.
     */
    @Nullable
    public static TagExpression parse(String expression) {
        if (expression.isBlank() || expression.length() > MAX_LENGTH) {
            return null;
        }

        var parser = new Parser(expression);
        var predicate = parser.or();
        if (predicate == null || parser.peek() != 0) {
            return null;
        }
        return new TagExpression(predicate);
    }

    public boolean matches(AEKey key) {
        if (cacheGeneration != tagGeneration) {
            cacheGeneration = tagGeneration;
            cache.clear();
        }

        return cache.computeIfAbsent(key.getPrimaryKey(), k -> {
            var tags = getTags(key).map(TagKey::location).toList();
            return predicate.test(tags);
        });
    }

    @SuppressWarnings("deprecation")
    private static Stream<? extends TagKey<?>> getTags(AEKey key) {
        if (key instanceof AEItemKey itemKey) {
            return itemKey.getItem().builtInRegistryHolder().tags();
        } else if (key instanceof AEFluidKey fluidKey) {
            return fluidKey.getFluid().builtInRegistryHolder().tags();
        }
        return Stream.empty();
    }

    private static final class Parser {
        private final String input;
        private int pos;
        private int depth;

        private Parser(String input) {
            this.input = input;
        }

        private char peek() {
            while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) {
                pos++;
            }
            return pos < input.length() ? input.charAt(pos) : 0;
        }

        @Nullable
        private Predicate<List<ResourceLocation>> or() {
            var result = and();
            while (result != null && (peek() == '|' || peek() == ',')) {
                pos++;
                var right = and();
                result = right == null ? null : result.or(right);
            }
            return result;
        }

        @Nullable
        private Predicate<List<ResourceLocation>> and() {
            var result = unary();
            while (result != null && peek() == '&') {
                pos++;
                var right = unary();
                result = right == null ? null : result.and(right);
            }
            return result;
        }

        @Nullable
        private Predicate<List<ResourceLocation>> unary() {
            // Limit recursion
            if (++depth > 40) {
                return null;
            }

            try {
                var next = peek();
                if (next == '!') {
                    pos++;
                    var inner = unary();
                    return inner == null ? null : inner.negate();
                } else if (next == '(') {
                    pos++;
                    var inner = or();
                    if (inner == null || peek() != ')') {
                        return null;
                    }
                    pos++;
                    return inner;
                }
                return term();
            } finally {
                depth--;
            }
        }

        @Nullable
        private Predicate<List<ResourceLocation>> term() {
            peek();
            var start = pos;
            while (pos < input.length() && "|,&!() \t".indexOf(input.charAt(pos)) == -1) {
                pos++;
            }

            var term = input.substring(start, pos);
            if (term.startsWith("#")) {
                term = term.substring(1);
            }
            if (term.isEmpty()) {
                return null;
            }

            var regex = new ArrayList<String>();
            for (var literal : term.split("\\*", -1)) {
                regex.add(literal.isEmpty() ? "" : Pattern.quote(literal));
            }
            var pattern = Pattern.compile(String.join(".*", regex));
            var fullId = term.indexOf(':') != -1;

            return tags -> {
                for (var tag : tags) {
                    if (pattern.matcher(fullId ? tag.toString() : tag.getPath()).matches()) {
                        return true;
                    }
                }
                return false;
            };
        }
    }
}
