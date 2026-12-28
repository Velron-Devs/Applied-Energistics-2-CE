---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: World Options
  icon: certus_quartz_ore
  position: 418
categories:
- tools
---

# Colored Controllers

Use a dye or the color applicator on a <ItemLink id="controller" /> to color it.

# Meteorites

The common config can generate meteorites without the chest of presses, without certus blocks, without budding certus
or without a crater, each with its own option.

# Channels

The channel mode can be set from `x2` up to `x20`, or infinite. See [channels](../ae2-mechanics/channels.md).

# Energy Units

The button in the side bar of the screens that show energy, such as the one of the <ItemLink id="network_tool" />, switches between
AE, FE and EU. This only changes what is shown. How much an EU is worth is the `energyUnit` option of the common config.

# Other Options

| Option | Config | What it does |
| --- | --- | --- |
| `typelessCellTypeLimit` | Common | Gives [typeless cells](typeless_and_large_cells.md) a limit of types; 0 is no limit |
| `notifyFullStorageCells` | Common | The message when a cell is full |
| `storageWarningThreshold` | Common | The free percentage of storage at which terminals [warn](storage_warnings.md) |
| `storageWarnings` | Client | Turns those warnings off |
| `notifyMissingCraftingIngredients` | Common | The message when a machine lacks ingredients for a job |
| `spawnFlawlessOnly` | Common | Makes all budding certus in meteorites flawless |
| `chatMessageForFinishedCraftingJobs` | Client | The message when a job you requested finishes |
| `showPlacementPreview` | Client | The [preview](../ae2-mechanics/cable-subparts.md) of parts and facades before placing them |
