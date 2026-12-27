---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Souls
  icon: soul_storage_cell_1k
  position: 413
categories:
- tools
item_ids:
- ae2:soul_collector
- ae2:soul_broadcast
- ae2:broadcast_connect_tool
- ae2:range_card
- ae2:soul_card
- ae2:ender_star
---

# Souls

With Industrial Foregoing Souls, the network can store souls and use them to speed up machines. This is only in the
NeoForge version.

Souls show up in terminals, and <ItemLink id="import_bus" />es, <ItemLink id="export_bus" />es,
<ItemLink id="storage_bus" />es and <ItemLink id="interface" />s move them. Their [cells](resource_cells.md) hold 10 souls
per byte. To filter for souls, click a filter slot with a Soul Cell Housing.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_cell_housing" />

  <RecipeFor id="soul_storage_cell_1k" />
</OptionalSection>

## Soul Collector

Moves the souls of every Soul Laser Base in its chunk into the network, without pipes. Each Range Card adds one ring of
chunks around it: 3×3 chunks with one, 5×5 with two. It only reaches loaded chunks, and needs a channel.

An <ItemLink id="import_bus" /> on top of a Soul Laser Base takes its souls too. Filter it for souls, or it may also take the
lens.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_collector" />

  <RecipeFor id="range_card" />
</OptionalSection>

## Soul Broadcast

Speeds up every machine linked to it like six Soul Surges, for the souls of one: a soul every 15 seconds for each machine.
Machines can be up to 8 blocks away horizontally, and 16 more with each Range Card (up to 40), at any height in the same
dimension. It needs a channel.

Machines are linked with the Broadcast Connect Tool:
- Right-click a Soul Broadcast to select it, and again to clear the selection.
- Right-click a machine to link or unlink it.
- Sneak + right-click the air to clear the selection.

While you hold it, the selected Soul Broadcast is highlighted in green, its machines in yellow, and the machines of others in
red. The screen of the Soul Broadcast lists its machines: click one to highlight it.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_broadcast" />

  <RecipeFor id="broadcast_connect_tool" />

  <RecipeFor id="ender_star" />
</OptionalSection>

## Soul Card

An upgrade that speeds up the block in front of an <ItemLink id="import_bus" />, <ItemLink id="export_bus" />,
<ItemLink id="cable_interface" /> or <ItemLink id="cable_pattern_provider" />. In a <ItemLink id="pattern_provider" /> block it
speeds up every machine that the provider pushes to.

Its speed goes from one to six Soul Surges. Right-click with the card to raise it, sneak + right-click to lower it. Each machine
costs that many souls every 15 seconds.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_card" />
</OptionalSection>

## Good to know

- Only one of them speeds up a machine at a time: a Soul Broadcast, a Soul Card or a Soul Surge.
- Machines that show that they are off, like a furnace without fire, cost no souls.
- The machines of this mod, like the <ItemLink id="molecular_assembler" /> and <ItemLink id="inscriber" />, are sped up too, and only
  cost souls while they work.
- Blocks with the tag `c:tick_acceleration_disallowed` are never sped up.
