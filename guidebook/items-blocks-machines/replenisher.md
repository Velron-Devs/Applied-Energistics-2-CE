---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: ME Replenisher
  icon: replenisher
  position: 112
categories:
- devices
item_ids:
- ae2:replenisher
---

# The ME Replenisher

<BlockImage id="replenisher" scale="8" />

A large <ItemLink id="interface" /> meant for keeping things in stock: it has 18 slots, and each of them can stock far
more than a normal stack. Middle-click a configured slot to set the amount. It uses a
[channel](../ae2-mechanics/channels.md).

A button decides what happens to items above the configured amount: keep them in the replenisher or return them to the
network.

## Upgrades

*   <ItemLink id="crafting_card" /> requests missing items from [autocrafting](../ae2-mechanics/autocrafting.md). Huge
    amounts are crafted in several smaller jobs.
*   <ItemLink id="fuzzy_card" />

## Removing it

The content stays inside the block item when the replenisher is broken, wrenched or blown up, and comes back when it is
placed again. Only the upgrade cards drop separately. Commands that replace blocks, such as `/setblock`, delete the
content like they do for chests.

<RecipeFor id="replenisher" />
