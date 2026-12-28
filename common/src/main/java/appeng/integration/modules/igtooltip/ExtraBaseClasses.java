package appeng.integration.modules.igtooltip;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import appeng.api.integrations.igtooltip.BaseClassRegistration;

/**
 * Block entities of AE2 that extend those of another mod, and are only there with it. They show the state of their
 * network like all others.
 */
public final class ExtraBaseClasses {
    private static final List<Consumer<BaseClassRegistration>> REGISTRATIONS = new ArrayList<>();

    private ExtraBaseClasses() {
    }

    public static synchronized void add(Consumer<BaseClassRegistration> registration) {
        REGISTRATIONS.add(registration);
    }

    static synchronized void register(BaseClassRegistration registration) {
        REGISTRATIONS.forEach(extra -> extra.accept(registration));
    }
}
