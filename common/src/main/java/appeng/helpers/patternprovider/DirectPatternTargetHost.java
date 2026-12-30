package appeng.helpers.patternprovider;

import org.jetbrains.annotations.Nullable;

/**
 * A pattern provider host which does not push into an adjacent block, for providers which are part of the machine they
 * supply.
 */
public interface DirectPatternTargetHost {
    @Nullable
    PatternProviderTarget directPatternTarget();
}
