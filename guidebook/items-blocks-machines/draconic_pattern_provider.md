---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Draconic Pattern Provider
  icon: pattern_provider
  position: 212
categories:
- devices
item_ids:
- ae2:draconic_pattern_provider
- ae2:cable_draconic_pattern_provider
---

# The ME Draconic Pattern Provider

With Draconic Evolution installed, this pattern provider autocrafts fusion recipes. It comes as a block and as a panel
for cables, and each turns into the other in a crafting grid. The block itself is made by fusion crafting, from a
<ItemLink id="pattern_provider" />, two <ItemLink id="formation_core" />s, two <ItemLink id="annihilation_core" />s and
two draconium ingots, on draconium tier injectors.

## Setup

1. Build a fusion crafting setup: a fusion crafting core with enough powered injectors of the tier the recipes need.
2. Place the provider against the core, or within 8 blocks of it in each direction. A core touching the provider is
   always preferred over one further away.
3. Put an <ItemLink id="import_bus" /> on the core, or use any other way of taking the result back into the network. The
   provider does not pull it out by itself.
4. Encode each recipe as a processing [pattern](patterns.md): the catalyst, with its full amount, and every ingredient
   as inputs, and the result as output.

## How it works

The provider only takes a pattern when the core is idle, its catalyst and output slots are empty and all of its
injectors are empty. It then puts the catalyst into the core and one item into each injector, and starts the craft. If a
fusion recipe cannot start with those items, nothing is moved and they stay in the crafting CPU.

## Limits

* An ingredient that a recipe does not use up stays in its injector, and has to be taken out before the next craft.
* Recipes that carry data over to the result, such as upgrades of charged or modular equipment, produce an item that may
  not match the one in the pattern, so the crafting job never sees it arrive.
* Do not share injectors between two fusion cores.
