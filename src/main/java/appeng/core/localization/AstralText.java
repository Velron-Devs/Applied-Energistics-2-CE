package appeng.core.localization;

import java.util.function.BiConsumer;

/** English texts of the Astral Sorcery support. Ported from AppliedAstralsorcery by Aquariverr (MIT). */
public final class AstralText {
    private AstralText() {
    }

    public static void addTo(BiConsumer<String, String> add) {
        add.accept("item.ae2.starlight_acceleration_card",
                "Starlight Acceleration Card");
        add.accept("tooltip.ae2.astral.acceleration.speed",
                "Doubles machine speed. Up to two cards per machine.");
        add.accept("tooltip.ae2.astral.acceleration.use",
                "Place in an upgrade slot or use on a machine.");
        add.accept("tooltip.ae2.astral.acceleration.layout",
                "Starlight Acceleration Cards %s/%s  ·  ×%s");
        add.accept("tooltip.ae2.astral.acceleration.clear",
                "Empty slots. Pasting removes all Starlight Acceleration Cards.");
        add.accept("gui.ae2.astral.upgrade.slot",
                "Starlight upgrade slot");
        add.accept("gui.ae2.astral.upgrade.insert",
                "Insert a Starlight Acceleration Card");
        add.accept("gui.ae2.astral.upgrade.speed",
                "Current speed ×%s");
        add.accept("gui.ae2.astral.upgrade.title",
                "Starlight acceleration");
        add.accept("item.ae2.starlight_p2p_tunnel",
                "P2P Tunnel - Starlight");
        add.accept("block.ae2.me_tree_beacon",
                "ME Tree Beacon");
        add.accept("block.ae2.me_starlight_infuser",
                "ME Starlight Infuser");
        add.accept("block.ae2.me_lumen_crystallizer",
                "ME Lumen Crystallizer");
        add.accept("item.ae2.me_lumen_crystallizer",
                "ME Lumen Crystallizer");
        add.accept("item.ae2.me_lumen_crystal_collector",
                "ME Lumen Crystal Collection Plane");
        add.accept("message.ae2.astral.crystallizer.supplied",
                "Supplied one %s.");
        add.accept("message.ae2.astral.crystallizer.supply_hint",
                "Right-click again to supply one catalyst.");
        add.accept("message.ae2.astral.crystallizer.marked",
                "Marked %s crystallization with catalyst: %s");
        add.accept("message.ae2.astral.crystallizer.cleared",
                "Crystallization mark cleared. An existing crystal will finish growing.");
        add.accept("message.ae2.astral.crystallizer.catalyst",
                "Marked catalyst: %s. Sneak-right-click empty-handed to clear.");
        add.accept("block.ae2.iridescent_attunement_altar",
                "Iridescent Attunement Altar");
        add.accept("observer_provider.ae2.iridescent_attunement_altar",
                "Iridescent Attunement Altar");
        add.accept("block.ae2.constellation_relay",
                "Constellation Relay");
        add.accept("ae2.astral.configuration.attunementTicks",
                "Constellation Relay Duration");
        add.accept("ae2.astral.configuration.attunementLumenPerCraft",
                "Iridescent Attunement Altar Cost (Lm)");
        add.accept("ae2.astral.configuration.attunementLumenPerCraft.tooltip",
                "Prismatic lumen consumed on completing an attunement that used lumen. Default: 50 Lm. Pauses if insufficient; no cost if constellation and sky requirements are met throughout.");
        add.accept("ae2.astral.configuration.lumenConsumption",
                "Lumen Consumption");
        add.accept("ae2.astral.configuration.lumenConsumption.button",
                "Edit Costs");
        add.accept("ae2.astral.configuration.lumenConsumption.tooltip",
                "Lumen consumed per completed operation or attunement, in Lm.");
        add.accept("ae2.astral.configuration.autoChiselLumenPerCraft",
                "Automatic Starmetal Chisel Cost (Lm)");
        add.accept("ae2.astral.configuration.autoChiselLumenPerCraft.tooltip",
                "Evorsio lumen consumed on completing an operation, in both inventory and dropped-item modes. Default: 25 Lm. Pauses if insufficient.");
        add.accept("ae2.astral.configuration.processing",
                "Machine Processing Times");
        add.accept("ae2.astral.configuration.processing.button",
                "Edit Times");
        add.accept("ae2.astral.configuration.processing.tooltip",
                "Processing time in ticks. 20 ticks = 1 second. Changes apply to ongoing operations after saving.");
        add.accept("ae2.astral.configuration.autoChiselTicks",
                "Automatic Chisel Time (ticks)");
        add.accept("ae2.astral.configuration.autoChiselTicks.tooltip",
                "Time per operation in both inventory and dropped-item modes. Default: 40 ticks (2 seconds).");
        add.accept("ae2.astral.configuration.transmutationFocalTicks",
                "Focal Starlight Time (ticks)");
        add.accept("ae2.astral.configuration.transmutationFocalTicks.tooltip",
                "Transmutation time with unfocused focal-point light, directly or through P2P. Default: 1200 ticks (60 seconds).");
        add.accept("ae2.astral.configuration.transmutationStarlightTicks",
                "Focused Starlight Time (ticks)");
        add.accept("ae2.astral.configuration.transmutationStarlightTicks.tooltip",
                "Transmutation time with focused crystal or lens starlight, including through P2P. Matching focused light takes priority over focal light. Default: 200 ticks (10 seconds).");
        add.accept("ae2.astral.configuration.transmutationOverclockTicks",
                "Lumen Overclock Time (ticks)");
        add.accept("ae2.astral.configuration.transmutationOverclockTicks.tooltip",
                "Transmutation time after paying 5 Lm of Aion for overclocking. Default: 20 ticks (1 second). Insufficient lumen uses the current starlight source's time.");
        add.accept("block.ae2.me_lumen_alchemy_array",
                "ME Lumen Alchemy Array");
        add.accept("gui.ae2.astral.alchemy_array.network_offline",
                "ME offline. Nearby arrays can supply lumen. Provide Liquid Starlight and a catalyst locally.");
        add.accept("block.ae2.me_celestial_gateway",
                "ME Celestial Gateway");
        add.accept("block.ae2.spatial_return_portal",
                "Spatial Return Portal");
        add.accept("gui.ae2.astral.gateway.use_star",
                "Use the gateway's stars to travel");
        add.accept("gui.ae2.astral.gateway.requirements",
                "Insert a Spatial Storage Cell. Every dimension must exceed 5 blocks. Unformatted cells are formatted automatically.");
        add.accept("gui.ae2.astral.gateway.progress",
                "Formatting: %s%%");
        add.accept("gui.ae2.astral.gateway.ready",
                "Gateway active");
        add.accept("gui.ae2.astral.gateway.inactive",
                "Check structure and sky access");
        add.accept("gui.ae2.astral.gateway.size",
                "Cell dimensions: each > 5");
        add.accept("message.ae2.astral.gateway.inactive",
                "Complete the gateway structure and meet its sky requirements first.");
        add.accept("message.ae2.astral.gateway.size",
                "Each spatial dimension must be greater than 5 blocks.");
        add.accept("message.ae2.astral.gateway.formatting",
                "The cell is still being formatted.");
        add.accept("message.ae2.astral.gateway.invalid",
                "This cell has no valid spatial plot. Insert an unformatted cell to format it.");
        add.accept("message.ae2.astral.gateway.blocked",
                "No safe portal landing is available. Leave clear space above a solid floor.");
        add.accept("message.ae2.astral.gateway.no_return",
                "This return portal has no available entrance.");
        add.accept("item.ae2.constellation_core",
                "Constellation Core");
        add.accept("block.ae2.auto_starmetal_chisel",
                "Automatic Starmetal Chisel");
        add.accept("gui.ae2.astral.chisel.configuration",
                "Settings");
        add.accept("gui.ae2.astral.chisel.inventory",
                "Return to item slots");
        add.accept("gui.ae2.astral.chisel.faces",
                "Face settings");
        add.accept("gui.ae2.astral.chisel.face_controls",
                "Left: next · Right: previous");
        add.accept("gui.ae2.astral.chisel.mode.hint",
                "Process materials in the item slots or nearby dropped items.");
        add.accept("gui.ae2.astral.chisel.round_robin.hint",
                "On: switch dropped items after each operation.\nOff: keep processing the same stack.");
        add.accept("gui.ae2.astral.chisel.auto_input.hint",
                "Pull materials from containers beside input faces.\nPipes and hoppers can still insert items when off.");
        add.accept("gui.ae2.astral.chisel.auto_output.hint",
                "Send products to containers beside output faces.\nPipes and hoppers can still extract items when off.");
        add.accept("gui.ae2.astral.chisel.lumen",
                "Evorsio: %s / %s Lm");
        add.accept("gui.ae2.astral.chisel.processing_cost",
                "Per operation: %s seconds, %s Lm Evorsio");
        add.accept("gui.ae2.astral.chisel.face_short.up",
                "U");
        add.accept("gui.ae2.astral.chisel.face_short.down",
                "D");
        add.accept("gui.ae2.astral.chisel.face_short.north",
                "N");
        add.accept("gui.ae2.astral.chisel.face_short.south",
                "S");
        add.accept("gui.ae2.astral.chisel.face_short.east",
                "E");
        add.accept("gui.ae2.astral.chisel.face_short.west",
                "W");
        add.accept("gui.ae2.astral.chisel.side.input_output",
                "Input / Output");
        add.accept("gui.ae2.astral.chisel.side.none",
                "None");
        add.accept("gui.ae2.astral.chisel.auto_input.on",
                "Auto input: On");
        add.accept("gui.ae2.astral.chisel.auto_input.off",
                "Auto input: Off");
        add.accept("gui.ae2.astral.chisel.auto_output.on",
                "Auto output: On");
        add.accept("gui.ae2.astral.chisel.auto_output.off",
                "Auto output: Off");
        add.accept("gui.ae2.astral.chisel.mode.inventory",
                "Mode: Item Slots");
        add.accept("gui.ae2.astral.chisel.mode.drops",
                "Mode: Dropped Items");
        add.accept("gui.ae2.astral.chisel.round_robin.on",
                "Take turns: On");
        add.accept("gui.ae2.astral.chisel.round_robin.off",
                "Take turns: Off");
        add.accept("gui.ae2.astral.chisel.status.no_output",
                "No output face set");
        add.accept("gui.ae2.astral.chisel.status.output_blocked",
                "Output blocked");
        add.accept("gui.ae2.astral.chisel.input",
                "Input");
        add.accept("gui.ae2.astral.chisel.side_label",
                "%s: %s");
        add.accept("gui.ae2.astral.chisel.side.disabled",
                "Off");
        add.accept("gui.ae2.astral.chisel.side.input",
                "Input");
        add.accept("gui.ae2.astral.chisel.side.output",
                "Output");
        add.accept("gui.ae2.astral.chisel.direction.down",
                "Down");
        add.accept("gui.ae2.astral.chisel.direction.up",
                "Up");
        add.accept("gui.ae2.astral.chisel.direction.north",
                "North");
        add.accept("gui.ae2.astral.chisel.direction.south",
                "South");
        add.accept("gui.ae2.astral.chisel.direction.west",
                "West");
        add.accept("gui.ae2.astral.chisel.direction.east",
                "East");
        add.accept("gui.ae2.astral.chisel.status.idle",
                "Waiting for items");
        add.accept("gui.ae2.astral.chisel.status.unsplittable",
                "Cannot split further");
        add.accept("gui.ae2.astral.chisel.status.output_full",
                "Need two empty output slots");
        add.accept("gui.ae2.astral.chisel.status.no_lumen",
                "Not enough Evorsio");
        add.accept("gui.ae2.astral.chisel.status.working",
                "Processing");
        add.accept("item.ae2.non_empty_annihilation_plane",
                "Non-Empty Annihilation Plane");
        add.accept("tooltip.ae2.astral.non_empty_annihilation_plane",
                "Leaves blocks with no drops intact. Otherwise behaves like an Annihilation Plane.");
        add.accept("block.ae2.altar_automation_interface",
                "Altar Automation Interface");
        add.accept("message.ae2.astral.altar.working",
                "Altar job at %s, %s, %s — waiting for crafting conditions or completion");
        add.accept("message.ae2.astral.altar.return_blocked",
                "Output buffered — waiting for space in the pattern provider");
        add.accept("message.ae2.astral.altar.not_found",
                "No loaded altar within %s blocks");
        add.accept("message.ae2.astral.altar.ready",
                "Nearest altar: %s, %s, %s");
        add.accept("gui.ae2.astral.wand.title",
                "ME Resonating Wand");
        add.accept("gui.ae2.astral.wand.linked",
                "ME network linked");
        add.accept("gui.ae2.astral.wand.unlinked",
                "No ME network linked");
        add.accept("gui.ae2.astral.wand.items",
                "Use ME items");
        add.accept("gui.ae2.astral.wand.items_detail",
                "Off: take blocks from your inventory");
        add.accept("gui.ae2.astral.wand.items_hint",
                "When enabled, use ME building blocks first and fill any shortage from your inventory. When disabled, use only your inventory. Fluids and recovered blocks still use the linked ME network.");
        add.accept("gui.ae2.astral.wand.fluids",
                "Build fluid pools");
        add.accept("gui.ae2.astral.wand.fluids_detail",
                "Fixed fluid: Liquid Starlight");
        add.accept("gui.ae2.astral.wand.fluids_hint",
                "Fill missing infuser pools with Liquid Starlight from ME (1,000 mB per source). When disabled, leave the pools unchanged.");
        add.accept("gui.ae2.astral.wand.replace",
                "Replace existing blocks");
        add.accept("gui.ae2.astral.wand.replace_detail",
                "Return replaced blocks to ME");
        add.accept("gui.ae2.astral.wand.replace_hint",
                "Recover replaceable building blocks with silk-touch drops into ME. Stops if ME cannot accept them. Protected or unbreakable blocks, containers, machines and multi-block objects are skipped.");
        add.accept("gui.ae2.astral.wand.on",
                "ON");
        add.accept("gui.ae2.astral.wand.off",
                "OFF");
        add.accept("gui.ae2.astral.wand.toggle",
                "%s: %s");
        add.accept("gui.ae2.astral.wand.saved",
                "Saved automatically · Esc to close");
        add.accept("itemGroup.ae2.astral",
                "AE2: Astral Sorcery");
        add.accept("item.ae2.me_resonating_wand",
                "ME Resonating Wand");
        add.accept("tooltip.ae2.astral.wand.unlinked",
                "No ME network linked");
        add.accept("tooltip.ae2.astral.wand.linked",
                "ME network linked: %s at %s, %s, %s");
        add.accept("tooltip.ae2.astral.wand.bind",
                "Link in a Wireless Access Point, or sneak-right-click it.");
        add.accept("tooltip.ae2.astral.wand.configure",
                "Right-click air to open the configuration screen.");
        add.accept("message.ae2.astral.wand.missing_inventory",
                "Insufficient inventory materials: %s (need %s).");
        add.accept("message.ae2.astral.wand.missing_combined",
                "Insufficient ME and inventory materials: %s (need %s in total).");
        add.accept("message.ae2.astral.wand.recovery_full",
                "ME cannot accept the replaced blocks. Construction stopped.");
        add.accept("message.ae2.astral.wand.recovery_pending",
                "Recovery interrupted. Remaining resources are retained in the wand.");
        add.accept("message.ae2.astral.wand.linked",
                "ME Resonating Wand linked to this network.");
        add.accept("message.ae2.astral.wand.unlinked",
                "Link the wand to a Wireless Access Point first.");
        add.accept("message.ae2.astral.wand.unavailable",
                "The linked access point is missing or unloaded.");
        add.accept("message.ae2.astral.wand.out_of_range",
                "No active Wireless Access Point from this network is in range.");
        add.accept("message.ae2.astral.wand.no_power",
                "The ME network has insufficient power to supply this structure.");
        add.accept("message.ae2.astral.wand.missing",
                "Insufficient ME materials: %s (need %s; fluid amounts are in mB).");
        add.accept("message.ae2.astral.wand.blocked",
                "Cannot build at %s, %s, %s. Clear obstacles and check building permissions.");
        add.accept("message.ae2.astral.wand.invalid_fluid",
                "This fluid cannot form a source block here.");
        add.accept("message.ae2.astral.wand.interrupted",
                "Construction interrupted. Unused materials are returned or retained in the wand.");
        add.accept("message.ae2.astral.wand.complete",
                "This structure is already complete.");
        add.accept("message.ae2.astral.wand.built",
                "Placed %s blocks.");
        add.accept("guide.ae2.astral.liquid_starlight.source",
                "Drop the ingredients into a Liquid Starlight source block.");
        add.accept("guide.ae2.astral.liquid_starlight.form",
                "Consumes the ingredients and liquid to form a new crystal cluster.");
        add.accept("guide.ae2.astral.liquid_starlight.grow",
                "Consumes the liquid for a chance to increase crystal size by 1.");
        add.accept("guide.ae2.astral.liquid_starlight.merge",
                "Consumes the liquid to merge the crystals, keeping some of their attributes.");
        add.accept("guide.ae2.astral.altar.conditions",
                "%s · %s s");
        add.accept("guide.ae2.astral.altar.night",
                "Craft at night");
        add.accept("guide.ae2.astral.altar.any_time",
                "Craft at any time");
        add.accept("guide.ae2.astral.altar.extra",
                "Also needed after starting:");
        add.accept("item.ae2.lumen_cell_housing",
                "Lumen Cell Housing");
        add.accept("item.ae2.lumen_storage_component_1k",
                "1k Lumen Storage Component");
        add.accept("item.ae2.lumen_storage_cell_1k",
                "1k ME Lumen Storage Cell");
        add.accept("keytype.ae2.astral.lumen",
                "Lumen");
        add.accept("storage.ae2.astral.lumen",
                "External Lumen Storage");
        add.accept("block.ae2.me_lumen_filament",
                "ME Lumen Filament");
        add.accept("gui.ae2.astral.filament.current",
                "Request: %s");
        add.accept("gui.ae2.astral.filament.status",
                "Status: %s");
        add.accept("gui.ae2.astral.filament.buffer",
                "Buffer: %s Lm");
        add.accept("gui.ae2.astral.filament.choose",
                "Select a lumen type");
        add.accept("gui.ae2.astral.filament.stop",
                "Stop requests");
        add.accept("gui.ae2.astral.filament.stop_hint",
                "Stop requesting lumen.");
        add.accept("gui.ae2.astral.filament.previous",
                "Previous page");
        add.accept("gui.ae2.astral.filament.next",
                "Next page");
        add.accept("gui.ae2.astral.filament.page",
                "%s / %s");
        add.accept("message.ae2.astral.filament.none",
                "None");
        add.accept("message.ae2.astral.filament.unconfigured",
                "Select a lumen type");
        add.accept("message.ae2.astral.filament.offline",
                "ME offline. Local buffer holds 500 Lm");
        add.accept("message.ae2.astral.filament.full",
                "Waiting for storage space");
        add.accept("message.ae2.astral.filament.no_source",
                "No available path or source");
        add.accept("message.ae2.astral.filament.receiving",
                "Receiving");
        add.accept("message.ae2.astral.filament.waiting",
                "Waiting to request");
        add.accept("item.ae2.lumen_storage_cell_4k",
                "4k ME Lumen Storage Cell");
        add.accept("item.ae2.lumen_storage_component_4k",
                "4k Lumen Storage Component");
        add.accept("item.ae2.lumen_storage_cell_16k",
                "16k ME Lumen Storage Cell");
        add.accept("item.ae2.lumen_storage_component_16k",
                "16k Lumen Storage Component");
        add.accept("item.ae2.lumen_storage_cell_64k",
                "64k ME Lumen Storage Cell");
        add.accept("item.ae2.lumen_storage_component_64k",
                "64k Lumen Storage Component");
        add.accept("item.ae2.lumen_storage_cell_256k",
                "256k ME Lumen Storage Cell");
        add.accept("item.ae2.lumen_storage_component_256k",
                "256k Lumen Storage Component");
        add.accept("tooltip.ae2.astral.lumen_cell.artifact_enhanced",
                "Artifact enhancement: %s/%s");
        add.accept("guide.ae2.astral.altar.fluid",
                "Fluid: %s mB %s");
        add.accept("guide.ae2.astral.altar.lumen",
                "Lumen: %s Lm %s");
        add.accept("gui.ae2.astral.array.network",
                "ME network");
        add.accept("gui.ae2.astral.array.reserve",
                "Reserve");
        add.accept("gui.ae2.astral.array.active",
                "In chamber: %s");
        add.accept("gui.ae2.astral.array.network_online",
                "ME network connected");
        add.accept("gui.ae2.astral.array.network_offline",
                "ME offline. Production can use local Liquid Starlight and catalysts.");
        add.accept("gui.ae2.astral.array.catalyst_hint",
                "Insert a catalyst.");
        add.accept("gui.ae2.astral.array.catalyst_for",
                "Catalyst for %s");
        add.accept("gui.ae2.astral.array.catalyst_marker_hint",
                "Insert the indicated item, or enable automatic supply.");
        add.accept("gui.ae2.astral.array.catalyst_missing",
                "No catalyst recipe found for the selected lumen.");
        add.accept("gui.ae2.astral.array.export_hint",
                "Return surplus lumen to ME.");
        add.accept("gui.ae2.astral.array.lumen_hint",
                "%s / 4000 Lm. Gold marker: reserve of %s Lm.");
        add.accept("gui.ae2.astral.array.off",
                "Off");
        add.accept("gui.ae2.astral.array.apply",
                "Apply");
        add.accept("gui.ae2.astral.array.export",
                "Export");
        add.accept("gui.ae2.astral.array.online",
                "Online");
        add.accept("gui.ae2.astral.array.choose",
                "Choose lumen");
        add.accept("block.ae2.me_lumen_array",
                "ME Lumen Array");
        add.accept("gui.ae2.astral.array.offline",
                "Offline");
        add.accept("gui.ae2.astral.array.filaments",
                "Filaments");
        add.accept("gui.ae2.astral.array.starlight",
                "Starlight %s / 2000 mB");
        add.accept("gui.ae2.astral.array.target",
                "Keep");
        add.accept("gui.ae2.astral.array.stored",
                "Lumen %s / 4000");
        add.accept("gui.ae2.astral.array.on",
                "On");
        add.accept("gui.ae2.astral.array.filaments_hint",
                "Allow ME Lumen Filaments to draw lumen.");
        add.accept("gui.ae2.astral.array.supply_hint",
                "Restock liquid starlight and catalysts from ME.");
        add.accept("gui.ae2.astral.array.target_hint",
                "Set the reserve amount.");
        add.accept("gui.ae2.astral.array.marker_hint",
                "Drag to adjust reserve.");
        add.accept("gui.ae2.astral.array.next",
                "Next lumen.");
        add.accept("gui.ae2.astral.array.previous",
                "Previous lumen.");
        add.accept("gui.ae2.astral.array.apply_hint",
                "Apply reserve.");
        add.accept("gui.ae2.astral.array.toggle",
                "%s: %s");
        add.accept("gui.ae2.astral.array.supply",
                "Resupply");
        add.accept("gui.ae2.astral.array.switching",
                "Waiting");
        add.accept("gui.ae2.astral.array.switch_hint",
                "Waiting for old lumen and catalyst to return to ME.");
        add.accept("block.ae2.me_chalice",
                "ME Chalice");
        add.accept("gui.ae2.astral.chalice.network",
                "Network");
        add.accept("gui.ae2.astral.chalice.reserve",
                "Reserve");
        add.accept("gui.ae2.astral.chalice.active",
                "In chalice: %s");
        add.accept("gui.ae2.astral.chalice.network_online",
                "ME network connected.");
        add.accept("gui.ae2.astral.chalice.network_offline",
                "ME offline. The tank can still supply nearby devices and accept manual transfers.");
        add.accept("gui.ae2.astral.chalice.export_hint",
                "Return surplus fluid to ME.");
        add.accept("gui.ae2.astral.chalice.pull_hint",
                "Refill from ME to the reserve amount.");
        add.accept("gui.ae2.astral.chalice.target_hint",
                "Set the reserve amount.");
        add.accept("gui.ae2.astral.chalice.marker_hint",
                "Drag to adjust reserve.");
        add.accept("gui.ae2.astral.chalice.apply_hint",
                "Apply reserve.");
        add.accept("gui.ae2.astral.chalice.fluid_hint",
                "%s / 64000 mB. Gold marker: reserve of %s mB.");
        add.accept("gui.ae2.astral.chalice.interaction_hint",
                "Right-click with a fluid container to transfer; empty hand to configure.");
        add.accept("gui.ae2.astral.chalice.off",
                "Off");
        add.accept("gui.ae2.astral.chalice.on",
                "On");
        add.accept("gui.ae2.astral.chalice.apply",
                "Apply");
        add.accept("gui.ae2.astral.chalice.export",
                "Export");
        add.accept("gui.ae2.astral.chalice.pull",
                "Pull from ME");
        add.accept("gui.ae2.astral.chalice.online",
                "Online");
        add.accept("gui.ae2.astral.chalice.offline",
                "Offline");
        add.accept("gui.ae2.astral.chalice.choose",
                "Choose fluid");
        add.accept("gui.ae2.astral.chalice.filter_hint",
                "Drop a fluid; right-click with a container to mark; click empty-handed to clear.");
        add.accept("gui.ae2.astral.chalice.empty",
                "Empty");
        add.accept("gui.ae2.astral.chalice.target",
                "Keep");
        add.accept("gui.ae2.astral.chalice.stored",
                "Fluid %s / 64000 mB");
        add.accept("gui.ae2.astral.chalice.toggle",
                "%s: %s");
        add.accept("gui.ae2.astral.chalice.switching",
                "Waiting");
        add.accept("gui.ae2.astral.chalice.switch_hint",
                "Waiting for the old fluid to drain.");
        add.accept("gui.ae2.astral.chalice.previous",
                "Previous fluid");
        add.accept("gui.ae2.astral.chalice.next",
                "Next fluid");
        add.accept("gui.ae2.astral.chalice.clear",
                "Clear fluid selection");
        add.accept("gui.ae2.astral.chalice.clear_hint",
                "Clear the fluid selection.");
        add.accept("item.ae2.astral_fluix_crystal",
                "Aberrant Crystal");
        add.accept("block.ae2.astral_fluix_block",
                "Aberrant Crystal Block");
        add.accept("block.ae2.lumen_crystal_block",
                "Lumen Crystal Block");
        add.accept("block.ae2.astral_fluix_cluster",
                "Aberrant Crystal Cluster");
        add.accept("item.ae2.astral_processor_press",
                "Aberrant Inscriber Press");
        add.accept("item.ae2.printed_astral_processor",
                "Aberrant Circuit Board");
        add.accept("item.ae2.astral_processor",
                "Aberrant Processor");
        add.accept("item.ae2.lumen_processor_press",
                "Lumen Inscriber Press");
        add.accept("item.ae2.printed_lumen_processor",
                "Lumen Circuit Board");
        add.accept("item.ae2.lumen_processor",
                "Lumen Processor");
        add.accept("block.ae2.starlight_mysterious_cube",
                "Starlight Mysterious Cube");
        add.accept("block.ae2.starlight_transmutation_chamber",
                "Starlight Transmutation Chamber");
        add.accept("gui.ae2.astral.transmutation.status.output_blocked",
                "Output slots full");
        add.accept("gui.ae2.astral.transmutation.status.missing_inputs",
                "Incomplete recipe");
        add.accept("gui.ae2.astral.transmutation.status.idle",
                "Waiting for items");
        add.accept("gui.ae2.astral.transmutation.network_offline",
                "ME offline. Local processing continues without automatic ME transfers.");
        add.accept("gui.ae2.astral.transmutation.status.offline",
                "ME network offline");
        add.accept("gui.ae2.astral.transmutation.status.wrong_constellation",
                "Wrong constellation");
        add.accept("gui.ae2.astral.transmutation.status.no_starlight",
                "Waiting for starlight");
        add.accept("gui.ae2.astral.transmutation.progress",
                "%s / %s ticks");
        add.accept("gui.ae2.astral.transmutation.local_output",
                "Local output");
        add.accept("gui.ae2.astral.transmutation.output",
                "Output to ME");
        add.accept("gui.ae2.astral.transmutation.network_online",
                "ME network online");
        add.accept("gui.ae2.astral.transmutation.status.running",
                "Transmuting");
        add.accept("gui.ae2.astral.transmutation.input",
                "Inputs");
        add.accept("gui.ae2.astral.transmutation.markers",
                "Stock config");
        add.accept("gui.ae2.astral.transmutation.auto_pull_on",
                "Auto pull: On");
        add.accept("gui.ae2.astral.transmutation.auto_pull_off",
                "Auto pull: Off");
        add.accept("gui.ae2.astral.transmutation.auto_pull_hint",
                "Pull items from the ME network");
        add.accept("gui.ae2.astral.transmutation.marker_empty",
                "No item configured");
        add.accept("gui.ae2.astral.transmutation.marker_stock",
                "Current: %s / Set: %s");
        add.accept("gui.ae2.astral.transmutation.marker_hint",
                "Left-click with an item to set or increase the amount; right-click to decrease. Left-click with an empty cursor to clear.");
        add.accept("gui.ae2.astral.transmutation.marker_amount_hint",
                "Middle-click to set amount; scroll ±1, Shift + scroll ±10.");
        add.accept("gui.ae2.astral.transmutation.amount_title",
                "Set stock amount");
        add.accept("gui.ae2.astral.transmutation.amount_range",
                "0–%s (0 clears the configuration)");
        add.accept("gui.ae2.astral.transmutation.overclock_on",
                "Overclock: On");
        add.accept("gui.ae2.astral.transmutation.overclock_off",
                "Overclock: Off");
        add.accept("gui.ae2.astral.transmutation.overclock_hint",
                "Use Aion lumen to overclock.");
        add.accept("gui.ae2.astral.array.redstone",
                "Redstone");
        add.accept("gui.ae2.astral.array.redstone_hint",
                "When enabled, production requires a redstone signal; when disabled, redstone is ignored.");
    }
}
