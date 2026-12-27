---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminal and Crafting Extras
  icon: crafting_terminal
  position: 417
categories:
- tools
---

# Search

The terminal remembers recent searches (down arrow) and completes what you type (Tab). `@` searches by mod, `#` by tag,
`*` by item id and `$` in tooltips.

# Pins and Favorites

Point at an entry and press F, or Alt + click it, to pin it to the top of the terminal; do it again to unpin it. Items that you
autocraft are pinned on their own. `manualPinRows` (0 to 9; 3 by default) is the most rows that your own pins can take, and
`pinAutoCraftedItems` turns off the automatic ones. Both are client settings.

Below the pinned entries, terminals have rows for your [favorites](favorites_and_craft_tags.md) (Ctrl + right-click adds, Ctrl + left-click removes). The number of
rows is the `favoriteRows` client setting (0 to 20; 1 by default).

# Dark Mode

The button in the side bar of a terminal switches between the light and the dark theme.

# Universal Terminal

One button shows the current terminal; it opens a list of the installed ones to pick from.

# Autocrafting

* Amounts accept calculations, `k`, `m`, `g`, factorials and scientific notation.
* The confirmation screen shows how much of your stock a job uses.
* Hold Shift on **Force** to start a job with missing ingredients; the CPU waits for them.
* **Export** saves the crafting tree as an image.
* A message tells you when a job you requested finishes.
* When a machine of yours can't start a job because ingredients are missing, a message tells you which ones.

# Full Cells

A chat message tells you when a cell in a drive runs out of bytes or types, and where it is.
