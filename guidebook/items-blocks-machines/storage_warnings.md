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

When you open a storage terminal, AE2 checks the [storage cells](storage_cells.md) in the <ItemLink id="drive" />s and
<ItemLink id="chest" />s of the network. If at most 10% of the [bytes or types](../ae2-mechanics/bytes-and-types.md) of a
resource type (items, fluids and so on) is still free, a warning is shown before you get to the terminal. Press
*Ignore Warning* to go on. Running out of types is reported before running out of bytes, and storage buses are not
checked.

The warning button on the left of the terminal selects the resource types you want to be warned about, and the terminal
settings turn the warnings off altogether. Servers can change the percentage with `storageWarningThreshold`.

Independently of this, the owner of a drive or ME chest gets a chat message when one of its cells becomes completely
full (`notifyFullStorageCells`).
