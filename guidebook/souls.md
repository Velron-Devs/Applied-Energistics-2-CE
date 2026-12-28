---
navigation:
  parent: occultae-index.md
  title: Souls in the ME Network
  icon: ae2:soul_storage_cell_1k
  position: 20
item_ids:
- ae2:soul_storage_cell_1k
- ae2:soul_storage_cell_4k
- ae2:soul_storage_cell_64k
- ae2:soul_storage_cell_16k
- ae2:soul_designator
---

# Souls in the ME Network

A **soul** is a network resource of its own, one per mob type ("Cow Soul ×128"). In the terminal it shows the mob's
egg, and you can filter by entity tag (`#c:cows`).

* **Soul Storage Cells** (1k, 4k, 16k, 64k) go into drives like any other cell.
* Souls come from the [Soul Altar](soul-reliquary.md): it harvests the souls of mobs that die near it and extracts
  souls from filled Soul Gems and Soul Vials.
* Souls pay the **sacrifices** of [Ritual Chamber](ritual-chamber.md) patterns, are spawned by the
  [Summoner](summoner.md).
* With `chamberSoulGemPatterns` on in the config, a Ritual Chamber offers **empty Soul Gem + 1 soul → Soul Gem with
  that mob** (off by default, so the terminal doesn't fill up with Soul Gems).

## Soul Designator

<ItemImage id="soul_designator" scale="2" />

Shift + right-click a Soul Altar to link it. Then right-click a mob to add its type to the Altar's filter, and
shift + right-click to remove it. It even works on villagers (the trade screen does not open).

It also points a [Summoner](summoner.md) at a Summoning Anchor: shift + right-click the Summoner to link it, then
shift + right-click an Anchor (no cable needed). Doing it again on the Anchor in use unlinks it.

<RecipeFor id="soul_storage_cell_1k" />

<RecipeFor id="soul_designator" />
