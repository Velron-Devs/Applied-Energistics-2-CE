---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Spirit Machines
  icon: spirit_mill
  position: 418
categories:
- tools
item_ids:
- ae2:spirit_mill
- ae2:spirit_furnace
- ae2:spirit_crystallizer
- ae2:spirit_trader
- ae2:lamp_warden
---

# Spirit Machines

These machines have a spirit of Occultism inside, which does its job for the network: 15 times faster than in the world, and with 8 times
as many items at once. They need a channel, and 5 AE per item.

- **Spirit Mill**: the crushing of Occultism.
- **Spirit Furnace**: everything that is smelted, blasted, smoked or cooked over a campfire.
- **Spirit Crystallizer**: turns dusts back into crystals and stones.
- **Spirit Trader**: the trades of Occultism. It needs a spirit that was summoned as a trader, and does the trades of that one.

<OptionalSection modId="occultism">
  <RecipeFor id="spirit_mill" />

  <RecipeFor id="spirit_furnace" />

  <RecipeFor id="spirit_crystallizer" />

  <RecipeFor id="spirit_trader" />
</OptionalSection>

## The spirit

Right-click a tame Foliot, Djinni, Afrit or Marid of yours with an empty machine to catch it. It drops what it carries. A stronger spirit is
faster and gets more out of the same items, as in the config of Occultism, and some recipes need one.

The machine keeps its spirit when it is broken. Sneak + right-click the placed machine to release the spirit.

## Items

The nine slots at the top are what it takes from the network by itself. With none set, it only processes what hoppers and pipes put in, or
the machines next to it. A button chooses where the results go:
- **Machines, then network**: first to the spirit machines that touch it and can use them, and the rest to the network. An item never goes back
  to a kind of machine that it came through, so a mill and a crystallizer don't pass it on forever.
- **Network only**.
- **Stays here**: for hoppers and pipes to take out.

It takes one of each [Thaumaturgic Card](ritual_chamber.md): Celerity makes it 4 times faster, and Epiphany 8 times. One that needs no more than a
tick for an operation does 16 of them per tick. The memory card copies its settings.

## Lamp Warden

Takes care of the miner lamps in the Dimensional Mineshafts that touch it, with those of the network. It needs a channel.

- It puts a lamp into a mineshaft without one.
- It takes out a lamp that is 90% worn, before it breaks, returns it to the network and puts another one in.
- It orders the same lamp again when the network has none left. With an Afrit or Marid [Ritual Chamber](ritual_chamber.md) in the network, that
  repairs the worn one, which keeps its name and enchantments.

It keeps the kind of lamp of each mineshaft. It does more with [Ascension Seals](ascension_seals.md): that of the Djinni lets it use the best lamp of the network, and
swap the current one when there is a better one, that of the Afrit lets it order lamps, and that of the Marid keeps twice as many spares.

<OptionalSection modId="occultism">
  <RecipeFor id="lamp_warden" />
</OptionalSection>
