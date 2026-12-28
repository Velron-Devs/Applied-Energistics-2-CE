---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Oritech Machines
  icon: pattern_provider
  position: 222
categories:
- devices
item_ids:
- ae2:me_dock
- ae2:me_pattern_provider_addon
- ae2:me_interface_addon
- ae2:me_pattern_core
- ae2:me_interface_core
---

# Oritech Machines

With Oritech installed, its machines can join the ME network. There are two ways: addons behind a dock, or machine
cores inside the multiblock.

## ME Dock and addons

1. Place the ME Dock at an addon position of the machine and right-click the machine so it detects its addons.
2. Connect an ME cable to the dock.
3. Attach a provider or interface addon to the addon structure, or place it against the dock.

A dock and all of its addons use one channel together. The addons do not accept cables themselves.

The **ME Pattern Provider Addon** holds nine processing patterns. Ingredients only go into the input slots and input
tank of the machine.

The **ME Interface Addon** keeps the configured items and fluids stocked in the machine. It takes crafting and fuzzy
cards.

## ME Machine Cores

The **ME Pattern Core** and **ME Interface Core** replace a machine core, with the quality of the best Oritech core.
They work like the addons without needing a dock. Once the machine is formed, connect a cable to any side of the core;
each core uses one channel. Right-click it to open its screen.

## Results

Providers and interfaces have a button to return the results of the machine to the network. It is on by default. A
provider needs this, or another way to get the results back, for crafting jobs to finish.

Every stack moved costs some energy from the machine (20 RF by default). Settings are in
`config/ae2-oritech-common.toml`.
