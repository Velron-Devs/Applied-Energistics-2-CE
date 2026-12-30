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

# Draconic Pattern Provider

With Draconic Evolution installed, the <ItemLink id="draconic_pattern_provider" /> autocrafts fusion recipes. It comes as a block and as a
panel for cables, and each turns into the other in the crafting grid. The block is made by fusion crafting, with draconium injectors.

## Setup

1. Build a fusion crafting core with enough powered injectors of the tier that the recipes need.
2. Place the provider against the core, or up to 8 blocks away from it in each direction. A core that touches the provider goes first.
3. Put an <ItemLink id="import_bus" /> on the core, or take the result back into the network in another way. The provider does not do it.
4. Encode each recipe as a processing [pattern](patterns.md). The catalyst, in its full amount, and all ingredients are the inputs.

## How it works

The provider waits until the core and all of its injectors are empty. Then it puts the catalyst into the core and one item into each
injector, and starts the craft. If no fusion recipe can start with those items, they stay in the network.

## Limits

* An ingredient that the recipe does not use up stays in its injector. Take it out before the next craft.
* Some recipes pass data on to the result, such as upgrades of charged or modular gear. The result may then differ from the one in the
  pattern, and the crafting job does not finish.
* Do not share injectors between two cores.
