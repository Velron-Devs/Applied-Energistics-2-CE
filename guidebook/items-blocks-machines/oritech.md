---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Oritech Machines
  icon: me_dock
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

With Oritech installed, its machines can join the ME network. There are two ways: addons behind a dock, or machine cores
inside the multiblock.

## ME Dock and addons

1. Place the <ItemLink id="me_dock" /> at an addon position of the machine and right-click the machine so that it detects
   its addons.
2. Connect an ME cable to the dock.
3. Attach a provider or interface addon to the addons of the machine, or place it against the dock.

A dock and all of its addons use one channel together. The addons do not accept cables themselves.

The <ItemLink id="me_pattern_provider_addon" /> holds nine processing patterns. Ingredients only go into the input slots and
the input tank of the machine.

The <ItemLink id="me_interface_addon" /> keeps the configured items and fluids stocked in the machine. It takes crafting and
fuzzy cards.

## ME Machine Cores

The <ItemLink id="me_pattern_core" /> and the <ItemLink id="me_interface_core" /> replace a machine core, with the quality
of the best core of Oritech. They work like the addons without needing a dock. Once the machine is formed, connect a cable to
any side of the core; each core uses one channel. Right-click it to open its screen.

## Results

Providers and interfaces have a button to return the results of the machine to the network. It is on by default. A provider
needs this, or another way to get the results back, for crafting jobs to finish.

Every stack moved costs some energy of the machine, 20 RF by default. This is one of the `oritech` options in the config of
AE2.
