---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Wireless Terminals
  icon: wireless_crafting_terminal
  position: 410
categories:
- tools
item_ids:
- ae2:wireless_terminal
- ae2:wireless_crafting_terminal
- ae2:wireless_pattern_encoding_terminal
- ae2:wireless_pattern_access_terminal
- ae2:wireless_filter_terminal
- ae2:wireless_drive_terminal
- ae2:wireless_universal_terminal
- ae2:quantum_bridge_card
- ae2:magnet_card
- ae2:feeding_card
---

# Wireless Terminals

<Row>
  <ItemImage id="wireless_terminal" scale="4" />

  <ItemImage id="wireless_crafting_terminal" scale="4" />
</Row>

Wireless terminals are portable versions of the regular wired [terminals](terminals.md). They have the exact same UIs as their
wired counterparts, except instead of slots for <ItemLink id="view_cell" />s, they have slots for [upgrade cards](upgrade_cards.md)

In order to pair them with a network, insert the terminal in the top-right slot of a <ItemLink id="wireless_access_point" />
connected to that network. (The slot with a picture of a wireless terminal on it and an arrow below it)

They must be within range of a <ItemLink id="wireless_access_point" /> to function.

Their energy can be recharged in a <ItemLink id="charger" />.

# Wireless Terminal

<ItemImage id="wireless_terminal" scale="4" />

Your basic terminal, now portable! View and access the contents of your [network's storage](../ae2-mechanics/import-export-storage.md)
and request things from your [autocrafting](../ae2-mechanics/autocrafting.md) setup from anywhere within the range of a
<ItemLink id="wireless_access_point" />.

## The UI

See [terminals](terminals.md)

## Upgrades

The Wireless Terminal supports the following [upgrades](upgrade_cards.md):

*   <ItemLink id="energy_card" /> in order to increase the battery capacity

## Recipe

<RecipeFor id="wireless_terminal" />

# Wireless Crafting Terminal

<ItemImage id="wireless_crafting_terminal" scale="4" />

The Wireless Crafting Terminal is similar to a regular wireless terminal, with all the same settings and sections, but with an added crafting grid that will be automatically
refilled from [network storage](../ae2-mechanics/import-export-storage.md). Be careful when shift-clicking the output!

## The UI

See [terminals](terminals.md)

## Upgrades

The Wireless Crafting Terminal supports the following [upgrades](upgrade_cards.md):

*   <ItemLink id="energy_card" /> in order to increase the battery capacity

## Recipe

<RecipeFor id="wireless_crafting_terminal" />


# Other Wireless Terminals

<Row>
  <ItemImage id="wireless_pattern_encoding_terminal" scale="4" />

  <ItemImage id="wireless_pattern_access_terminal" scale="4" />

  <ItemImage id="wireless_filter_terminal" scale="4" />

  <ItemImage id="wireless_drive_terminal" scale="4" />
</Row>

There are also wireless versions of the pattern encoding, pattern access, [filter and drive](management_terminals.md)
terminals.

<RecipeFor id="wireless_filter_terminal" />

<RecipeFor id="wireless_drive_terminal" />

# Universal Wireless Terminal

<ItemImage id="wireless_universal_terminal" scale="4" />

Craft two wireless terminals of different kinds together to get one terminal that switches between them, with a button that
opens the list of installed terminals or with Shift + mouse wheel while holding it. More terminals can be added the same way.

# Wireless Cards

All wireless terminals accept these cards:

*   <ItemLink id="quantum_bridge_card" /> keeps the terminal connected anywhere through a
    [quantum bridge](../ae2-mechanics/quantum-bridge.md), using an entangled singularity put next to the upgrade slots
*   <ItemLink id="magnet_card" /> pulls in nearby items, to your inventory or to the network
*   [Import and export cards](transfer_cards.md) move things between your inventory and the network
*   <ItemLink id="feeding_card" /> feeds you from the network

# Restock

With restock enabled in the terminal settings, or with its hotkey, stacks you use up are refilled from the network.
The hotbar shows how much of each item is left in the network.

# Pick Block

Using "pick block" (usually middle-click) on a block that you don't have in your inventory takes a stack of it out of the
network and puts it in your hotbar. The terminal has to be connected; it does not have to be in your hand.

This is on by default. The wireless settings, a button in the side bar of the terminal, can turn it off, and also have
**Craft if missing**: when the network has none left but can craft it, it asks how many to craft.

# Magnet Modes

With a <ItemLink id="magnet_card" /> installed, its hotkey goes through these modes:

| Mode | Nearby items | Items you pick up |
| --- | --- | --- |
| Off | Stay where they are | Go to your inventory |
| Pickup to inventory | Are pulled in | Go to your inventory |
| Pickup to network | Are pulled in | Go to the network |
| Magnet off, pickup to network | Stay where they are | Go to the network |

The magnet filter, in the wireless settings, chooses which items are pulled in and which go to the network.

# Feeding Card

<ItemImage id="feeding_card" scale="4" />

With a <ItemLink id="feeding_card" /> installed, you eat from the network when you are hungry, without touching the terminal.
It picks the most filling food that is not wasted. Once you are missing 3 drumsticks, it also takes food that is partly
wasted.

It never uses food with effects, good or bad, such as golden apples or rotten flesh, nor suspicious stews and chorus fruits.
Empty bowls go back to the network. The wireless settings can turn it off.

<RecipeFor id="feeding_card" />

# Color and Name

Craft a wireless terminal together with dyes to color its screen and the tip of its antenna. Colors mix like on leather armor, and
a cauldron with water washes them off. Its screens get a lighter shade of the same color.

At the bottom of the wireless settings you can rename the terminal, without an anvil. Leave the name empty to get the original one
back.

Once a terminal has been dyed with all 16 dyes, not necessarily at the same time, the Rainbow option of the wireless settings makes
it go through all colors. So does naming it jeb_.

# Hotkeys

These are in the game's controls, under Applied Energistics 2. They have no key until you choose one:

*   Open each wireless terminal, or a portable cell, without holding it
*   Turn restock on or off
*   Change the mode of the magnet
*   Stow the stack in your hand in the network

# Wearing Terminals

Wireless terminals and portable cells can also be worn, and keep working there: with Curios on NeoForge, and with Curios
Fabric, Trinkets or Accessories on Fabric. The hotkeys above open them from there too.
