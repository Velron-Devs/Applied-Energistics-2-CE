package appeng.crafting.pattern;

import appeng.api.crafting.IPatternDetails;

/**
 * An input of one of AE2's own pattern types. This is not part of the API, since it makes guarantees about how the
 * input behaves that other implementations of {@link IPatternDetails.IInput} don't need to make.
 */
public interface AEPatternInput extends IPatternDetails.IInput {
    /**
     * Checks whether this input only accepts the first of its {@linkplain #getPossibleInputs() possible inputs}, and
     * nothing else. If so, {@link #isValid} returns true for exactly that key.
     */
    boolean acceptsOnlyPrimaryInput();
}
