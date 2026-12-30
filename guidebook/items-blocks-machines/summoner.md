---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Summoner
  icon: summoner
  position: 416
categories:
- tools
item_ids:
- ae2:summoner
- ae2:summon_anchor
- ae2:soul_emitter
- ae2:ritual_terminal
---

# Summoner

The Summoner brings mobs of Occultism's rituals, or of [mob souls](mob_souls.md), into the world. It needs a channel, and can be
connected from any side but the top. Mobs appear right above it.

<OptionalSection modId="occultism">
  <RecipeFor id="summoner" />
</OptionalSection>

## What it summons

- **Souls**: any mob whose soul is in the network, for one soul, 200 AE and 10 AE more per point of its maximum health. It drops
  no loot nor experience, but its soul can be harvested again: only one, whatever the cards of the altar. Slimes come out small.
- **Rituals**: those of the pentacles of the Summoning and Resurrection lines of a [Ritual Chamber](ritual_chamber.md) in the same
  network. They take as long as in the world, and cost as much energy as in the chamber. The item that a ritual has you use nearby
  has to be in the network, and is given back.

The rituals of the unbound Afrit and Marid summon them as in the world: they are not tame. Mobs of rituals do have loot.

## Its screen

Choose what to summon on the left, and a number on the right:
- **Summon**: that many, up to 64, one after the other. A redstone pulse repeats the last request.
- **Keep**: summons another whenever fewer of its own mobs than this are within 16 blocks. Up to 4.
- **Stop**: gives back the ingredients of the current summon, and forgets everything else. The energy is lost.

If something is missing, the request is dropped and the reason is shown. If there is no energy, it waits for it.

Terminals can order summons too, as part of the [autocrafting](../ae2-mechanics/autocrafting.md) of the network, which then crafts the
missing ingredients. Rituals that summon a tamed mob are only on the Summoner's screen, as they need to know whose it is.

It takes the Thaumaturgic Cards of the chamber: Celerity makes it 4 times faster, and Epiphany instant.

[Ascension Seals](ascension_seals.md) raise what it can keep and queue from 4 to 32. Each ritual needs the seal of its spirit, and only one of a Foliot needs none.

## Summoning Anchor

With the seal of the Afrit, mobs can appear above an anchor instead. It needs no cable. Sneak + right-click the Summoner with the
[Soul Designator](mob_souls.md), and then the anchor. Do the same again to stop using it. A Summoner can have 16 anchors in its
dimension, and a button on its screen chooses among them. The anchor has to be loaded.

<OptionalSection modId="occultism">
  <RecipeFor id="summon_anchor" />
</OptionalSection>

## Soul Emitter

A <ItemLink id="level_emitter" /> for souls, as a block. It gives a redstone signal while the network has at least that many
souls of a mob, or fewer. Put a soul, a spawn egg or a filled Soul Gem in its slot, or right-click it with one of those two.
The memory card copies its settings. It needs a channel.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_emitter" />
</OptionalSection>

## Ritual Terminal

Shows what every Ritual Chamber and Summoner of the network is doing, and can stop the summoners. It needs a channel.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_terminal" />
</OptionalSection>
