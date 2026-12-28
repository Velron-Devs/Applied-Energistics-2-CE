---
navigation:
  parent: occultae-index.md
  title: Soul Altar
  icon: ae2:soul_reliquary
  position: 30
item_ids:
- ae2:soul_reliquary
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
---

# Soul Altar

<BlockImage id="soul_reliquary" scale="4" />

The Altar hurts no one. When a mob dies near it, in any way (sword, mob farm, lava, fall), it **harvests the soul**
and sends it to the ME network, paying AE2 energy (100 AE + 5 per point of the mob's health). The drops stay where
they fell: the Altar only takes the soul.

* **Area:** a cube around the block, radius 4 (9×9×9) at Foliot. Each [Ascension Seal](ascension.md) adds 2 to the
  radius, and at Marid each soul costs half the energy.
* **Show range:** the button at the bottom of the interface draws the cube's edges in the world with cyan
  particles.
* **Stuck mobs:** a mob at 0 HP that the game never removes (its death was cancelled by another mod) ignores every
  damage, even `/kill`. After 100 ticks like that inside the area, the Altar harvests its soul and takes it out of
  the world. Players, bosses and the soulless tag are never touched; `altar.cleanStuckMobs` turns it off.
* **Several Altars:** the death goes to the nearest one that accepts the soul.
* **Never give a soul:** players, bosses, mobs in the `ae2:soulless` tag and mobs summoned from a soul (otherwise
  soul → Summoner → Altar would be a loop). A soul taken by the [Reaping Blade](ritual-infusions.md) isn't harvested
  again either.

It also extracts the soul from full Soul Gems, Soul Vials and Industrial Foregoing Mob Imprisonment Tools (click, hopper or export bus).

## Filter

Click to open. The 9×2 grid is the filter (whitelist or blacklist). Drag eggs from JEI, click with an egg or a full
Soul Gem, use the [Soul Designator](souls.md) or type a mob tag such as `#c:cows` in the field below the grid. Right
click removes.

## Cards

<ItemLink id="reliquary_card_range" />: +2 radius each, up to 2.

<ItemLink id="reliquary_card_amplifier" />: +1 soul per kill each, up to 2, but each card multiplies the energy of every harvest (3× by default, `altar.amplifierEnergyFactor`): one card gives 2 souls for 3× the energy, two give 3 souls for 9×. The Altar has two card slots, so the Amplifier competes with the Range card. Worth it for rare mobs, where each kill matters.

<RecipeFor id="soul_reliquary" />

<RecipeFor id="reliquary_card_range" />

<RecipeFor id="reliquary_card_amplifier" />

Tiers up with the [Ascension Seals](ascension.md).
