---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Drive and Filter Terminals
  icon: drive_terminal
  position: 211
categories:
- devices
item_ids:
- ae2:drive_terminal
- ae2:filter_terminal
---

# Drive and Filter Terminals

Both are [cable subparts](../ae2-mechanics/cable-subparts.md) that manage other devices of the network from one place,
and both use a [channel](../ae2-mechanics/channels.md). They also come as [wireless terminals](wireless_terminals.md).

## ME Drive Terminal

<ItemImage id="drive_terminal" scale="4" />

Lists every <ItemLink id="drive" /> on the network with its name, position, priority and cells. Cells can be taken out,
put in and swapped without walking to the drive. Shift-click a cell in your inventory to put it in the first free slot.
The search field matches drive names, positions and cell names.

<RecipeFor id="drive_terminal" />

## ME Filter Terminal

<ItemImage id="filter_terminal" scale="4" />

Lists the filters of all <ItemLink id="storage_bus" />ses, <ItemLink id="import_bus" />ses,
<ItemLink id="export_bus" />ses and <ItemLink id="formation_plane" />s on the network, along with the block each one
points at.

* Click a filter slot while holding something to filter for it, right-click with a filled container to filter for its
  content
* Click with an empty hand or shift-click to clear a slot
* Click the star to keep a device at the top of the list

<RecipeFor id="filter_terminal" />
