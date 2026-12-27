package appeng.resourcecells.compat.soul;

import appeng.core.localization.LocalizationEnum;

public enum SoulText implements LocalizationEnum {
    BroadcastTarget("Soul Broadcast: %s, %s, %s"),
    BroadcastDimension("Dimension: %s"),
    BroadcastSelected("Selected the Soul Broadcast at %s, %s, %s"),
    BroadcastCleared("Soul Broadcast selection cleared"),
    BroadcastNeeded("Select a Soul Broadcast first: right-click it with this tool"),
    BroadcastMissing("The selected Soul Broadcast is gone"),
    BroadcastOtherDimension("The selected Soul Broadcast is in another dimension"),
    MachineConnected("Linked to the Soul Broadcast"),
    MachineDisconnected("Unlinked from the Soul Broadcast"),
    MachineTaken("Already accelerated by another Soul Broadcast or Soul Card"),
    MachineOutOfRange("Out of range: at most %s blocks away"),
    MachineCannotAccelerate("This block cannot be accelerated"),
    BroadcastLinkedMachines("Machines: %s working of %s"),
    BroadcastRange("Range: %s blocks"),
    BroadcastSoulCost("Souls/min: %s (max %s)"),
    BroadcastMachineList("Machines"),
    BroadcastMachineUnloaded("Not loaded"),
    BroadcastMachineDistance("%s blocks away"),
    BroadcastMachineHighlightHint("Click to highlight it in the world"),
    BroadcastMachineUnlinkHint("Click to unlink it"),
    CollectorLasers("Laser Bases: %s"),
    CollectorRange("Range: %s×%s chunks"),
    CollectorCollected("Last minute: %s souls"),
    SoulCardMultiplier("Speed: %s Soul Surges"),
    SoulCardHint("Right-click to raise it, sneak + right-click to lower it");

    private final String englishText;

    SoulText(String englishText) {
        this.englishText = englishText;
    }

    @Override
    public String getEnglishText() {
        return englishText;
    }

    @Override
    public String getTranslationKey() {
        return "gui.ae2.soul." + name();
    }
}
