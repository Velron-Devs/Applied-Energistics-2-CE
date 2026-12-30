package appeng.core.localization;

public enum TierText implements LocalizationEnum {
    DenseAssembler("Dense Assembler"),
    HyperdenseAssembler("Hyperdense Assembler"),
    QuantumAssembler("Quantum Assembler"),
    InterstellarAssembler("Interstellar Assembler"),
    Job("Job %s of %s"),
    Busy("Busy: %s of %s"),
    PreviousJob("Previous job (Shift: 10)"),
    NextJob("Next job (Shift: 10)"),
    NextBusyJob("Next busy job"),
    Patterns("Patterns (%s/%s)"),
    Page("Page %s of %s"),
    PreviousPage("Previous page"),
    NextPage("Next page"),
    OpenInterface("Interface"),
    OpenPatterns("Patterns"),
    LockedWhileLow("Locked: no signal"),
    LockedWhileHigh("Locked: powered"),
    LockedUntilPulse("Locked: awaiting pulse"),
    LockedUntilResult("Locked: awaiting result"),
    PackageCount("Patterns: %s"),
    PackageHint("Right-click to unpack, or shift-click it into a provider"),
    CondenserMultiplier("Each condensed item counts as %s");

    private final String englishText;

    TierText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.tiers." + name();
    }
}
