---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ritual Chamber
  icon: ritual_chamber_marid
  position: 415
categories:
- tools
item_ids:
- ae2:ritual_chamber
- ae2:ritual_chamber_foliot
- ae2:ritual_chamber_djinni
- ae2:ritual_chamber_afrit
- ae2:ritual_chamber_marid
- ae2:thaumaturgic_card_celerity
- ae2:thaumaturgic_card_epiphany
---

# Ritual Chamber

The Ritual Chamber does the rituals of Occultism by itself, as part of the network's [autocrafting](../ae2-mechanics/autocrafting.md). It needs no
patterns: it offers the network each ritual it knows, and spends its ingredients, book and sacrifice. It needs a channel.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_chamber" />
</OptionalSection>

## Raising it

A new chamber is empty and can't do rituals. Put in it, by hand or with pipes, what builds the pentacle shown on the
right side of its screen: chalk, candles, crystals and bowls. Each glyph wears its chalk by one use. Then press the button. What it
learns is kept when you break it.

The arrows change between its six lines:
- **Crafting**: brings in the spirit of the chamber. Foliot, Djinni, Afrit and Marid, one after the other.
- **Summoning**: rituals for the [Summoner](summoner.md) of the network, not for the chamber itself.
- **Possession**: rituals that would summon a possessed mob give what the mob drops instead.
- **Contact**: rituals of the wild and eldritch spirits.
- **Resurrection**: also for the Summoner.
- **Anima**: rituals of the [anima circles](ritual_infusions.md), but not infusions. The Greater Anima Circle is only a step to the last one.

The levels of the others need a chamber with a spirit strong enough.

## Rituals

Chambers use the co-processors of the network's [crafting CPUs](crafting_cpu_multiblock.md): each ritual takes one, and all chambers share
them. Without any, they do nothing. A chamber does at most 2 rituals at once with a Foliot, 4 with a Djinni, 8 with an Afrit and 16
with a Marid.

A ritual lasts as long as in the world, and costs 1000 AE, times 2, 4 or 8 for those of a Djinni, an Afrit or a Marid.
Sacrifices are paid with the [mob souls](mob_souls.md) stored in the network.

Chambers with a spirit also:
- Turn items in spirit fire, at once, for 50 AE each.
- Repair the worn miner lamps stored in the network, with the repair ritual of Occultism. This needs an Afrit or a Marid.
- Fill empty Soul Gems with the souls of the network, if `ritualChamberSoulGems` is on in the config.

## Cards

It takes one of each:
- **Celerity**: rituals are 4 times faster.
- **Epiphany**: rituals are instant.

<OptionalSection modId="occultism">
  <RecipeFor id="thaumaturgic_card_celerity" />

  <RecipeFor id="thaumaturgic_card_epiphany" />
</OptionalSection>
