package appeng.datagen.providers.localization;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The order of the entries of a mod's language files, shared by all its languages: sections with a title, made of
 * groups of keys that a blank line separates.
 */
public final class LanguageOrder {
    record Section(String id, String title, List<List<String>> groups) {
    }

    private final List<Section> sections = new ArrayList<>();
    private final Set<String> keys = new HashSet<>();

    /**
     * Starts a section. Its title is written as the entry {@code _comment.<id>}, which the game ignores.
     */
    public LanguageOrder section(String id, String title) {
        sections.add(new Section(id, title, new ArrayList<>()));
        return this;
    }

    /**
     * Adds keys that belong together to the current section.
     */
    public LanguageOrder group(String... groupKeys) {
        for (var key : groupKeys) {
            if (!keys.add(key)) {
                throw new IllegalArgumentException("Language key " + key + " is in the order twice");
            }
        }
        sections.getLast().groups().add(List.of(groupKeys));
        return this;
    }

    List<Section> sections() {
        return sections;
    }

    boolean contains(String key) {
        return keys.contains(key);
    }
}
