---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Storage Warnings
  icon: drive
  position: 211
categories:
- devices
---

# Storage Warnings

When you open a terminal, it looks at the [storage cells](storage_cells.md) in the <ItemLink id="drive" />s and
<ItemLink id="chest" />s of the network, or at the portable cell you opened. If at most 10% of the
[bytes or types](../ae2-mechanics/bytes-and-types.md) for a kind of resource (items, fluids and so on) is free, you see a warning
first. Press *Ignore* to go on to the terminal.

All cells for the same kind of resource count together. Some storage is not looked at:

* Cells with a <ItemLink id="void_card" />, as they are meant to be full.
* The types of [typeless cells](typeless_and_large_cells.md), unless the server gives them a limit.
* [Infinity cells](infinity_cells.md), bulk cells and whatever is behind a <ItemLink id="storage_bus" />.

# Choosing the Warnings

*Choose Warnings* in the warning, or the *Storage Warnings* tab in the settings of the terminal, turns them all off, or only those for
some resources. Each player has their own choice.

The percentage is `storageWarningThreshold` in the common config of the server.

Apart from this, the owner of a drive or ME chest gets a chat message when one of its cells becomes full. That is the
`notifyFullStorageCells` option.
