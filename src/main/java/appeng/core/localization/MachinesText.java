package appeng.core.localization;

import java.util.function.BiConsumer;

/** English texts of the extra machines. */
public final class MachinesText {
    private MachinesText() {
    }

    public static void addTo(BiConsumer<String, String> add) {
        add.accept("gui.ae2.machines.output_configuration", "Output Configuration");
        add.accept("gui.ae2.machines.return", "Back");
        add.accept("gui.ae2.machines.progress", "Progress: %s%%");
        add.accept("gui.ae2.machines.available_upgrades", "Available Upgrades:");
        add.accept("gui.ae2.machines.upgrade_limit", "%s (%s)");
        add.accept("gui.ae2.machines.output_side.front", "Front");
        add.accept("gui.ae2.machines.output_side.back", "Back");
        add.accept("gui.ae2.machines.output_side.left", "Left");
        add.accept("gui.ae2.machines.output_side.right", "Right");
        add.accept("gui.ae2.machines.output_side.top", "Top");
        add.accept("gui.ae2.machines.output_side.bottom", "Bottom");
        add.accept("gui.ae2.machines.enchanting.confirm_short", "OK");
        add.accept("gui.ae2.machines.enchanting.confirm", "Confirm enchantments");
        add.accept("gui.ae2.machines.enchanting.decrease", "Decrease target level");
        add.accept("gui.ae2.machines.enchanting.increase", "Increase target level");
        add.accept("gui.ae2.machines.enchanting.minimum", "Set to minimum new level");
        add.accept("gui.ae2.machines.enchanting.maximum", "Set to maximum level");
        add.accept("gui.ae2.machines.enchanting.level", "Level");
        add.accept("gui.ae2.machines.enchanting.empty", "Insert an item");
        add.accept("gui.ae2.machines.enchanting.no_enchantments", "No enchantments");
        add.accept("gui.ae2.machines.enchanting.target", "Target: %s; existing: %s");
        add.accept("gui.ae2.machines.enchanting.range", "New target range: %s–%s");
        add.accept("gui.ae2.machines.enchanting.max_level", "Maximum level: %s");
        add.accept("gui.ae2.machines.enchanting.row_cost", "Added levels: %s AE");
        add.accept("gui.ae2.machines.enchanting.total_cost", "Total cost: %s AE");
        add.accept("gui.ae2.machines.enchanting.stored_energy", "Stored: %s AE");
        add.accept("gui.ae2.machines.enchanting.paid_energy", "Paid: %s / %s AE");
        add.accept("gui.ae2.machines.enchanting.per_level", "%s AE per added level; existing levels are free.");
        add.accept("gui.ae2.machines.enchanting.input_hint", "Insert one item or a normal book. Enchanted books are not accepted.");
        add.accept("gui.ae2.machines.enchanting.input_locked", "Payment in progress; the item and selection are locked.");
        add.accept("gui.ae2.machines.enchanting.working", "Processing; level selection is locked.");
        add.accept("gui.ae2.machines.enchanting.conflict", "Conflicts with an existing or selected enchantment.");
        add.accept("gui.ae2.machines.enchanting.already_max", "This enchantment is already at its maximum level.");
        add.accept("gui.ae2.machines.enchanting.toggle_hint", "Click to select or cancel; use the arrows to adjust the level.");
        add.accept("gui.ae2.machines.enchanting.focus_hint", "Select an enchantment row first.");
        add.accept("gui.ae2.machines.enchanting.select_hint", "Select at least one valid added level.");
        add.accept("gui.ae2.machines.enchanting.shift_hint", "Hold Shift: left sets the minimum new level; right sets the maximum.");
        add.accept("gui.ae2.machines.enchanting.no_channel", "An active ME network channel is required.");
        add.accept("gui.ae2.machines.enchanting.rules_changed", "Enchantment rules changed. Work is paused; the item and paid energy are retained.");
        add.accept("gui.ae2.machines.fish.mode.1", "Fish only");
        add.accept("gui.ae2.machines.fish.mode.2", "Treasure only");
        add.accept("gui.ae2.machines.fish.mode.3", "Modded catches only");
        add.accept("gui.ae2.machines.fish.block_unstackable", "Block unstackable items");
        add.accept("gui.ae2.machines.brewing.sealed_water", "Sealed tank: no filling or draining; water is not consumed");
        add.accept("gui.ae2.machines.container_protection.apply", "Apply");
        add.accept("gui.ae2.machines.container_protection.protect", "Protect");
        add.accept("gui.ae2.machines.container_protection.threshold", "Container item threshold");
    }
}
