---
navigation:
  parent: occultae-index.md
  title: Spirit Mill
  icon: ae2:spirit_mill
  position: 55
item_ids:
- ae2:spirit_mill
---

# Spirit Mill

<BlockImage id="spirit_mill" scale="4" />

A glass cage with an Occultism spirit bound inside: you can watch it work. It crushes with Occultism's **crushing
recipes** (ore into dust and the like), with the yield of the crusher spirit of its tier (Foliot, Djinni, Afrit or
Marid), read from Occultism's own configuration, but **much faster** (15× by default) and up to 8 items of a stack at a
time.

**It only works on an ME network**: it needs a cable with a channel and energy. Offline, it neither crushes nor
accepts items from outside. Each item crushed costs 5 AE.

* **Upgrades.** Two slots at the side of the window take [Thaumaturgic Cards](ritual-chamber.md), one of each, and
  they combine: **Celerity** makes it 4× faster, **Epiphany** 8×, both together 32×. At one tick or less the Mill is
  *instant* and crushes several times per tick: the Marid gets there with Celerity alone, the Afrit with Epiphany, the
  Djinni and the Foliot with both. Enough for a Dimensional Miner with Time in a Bottle.

* **Catching the spirit.** The Mill is born empty. Summon and tame a spirit with Occultism's rituals, then **click it
  with the Mill in hand**: the spirit goes into the block and the Mill takes its tier. Shift + right-click the placed
  Mill with an empty hand to release it; broken, the Mill keeps the spirit in the item.
* **Input.** The window has a **filter** of nine slots: click a slot with an item in hand (or drag from JEI) and the
  Mill asks the network for that item, 16 at a time, as long as it has a recipe at its tier. With an **empty filter it
  asks for nothing**, so you can feed it with a hopper or a pipe (Pipez, for instance); those only see the input
  slots, and are refused while the Mill is offline, empty or when the item has no recipe.
* **Output.** By default to the neighbor machines that can use it and then the network (see below). The output button also has *network only* and *external*, which leaves it in the output slots, which a pipe
  or hopper can empty. A full output holds the Mill.

## Chaining machines

Put one machine against another and they link up. **One cable** touching the chain is enough (the machines connect to each
other), and **each machine costs one channel**. The Mill, the [Furnace](spirit-furnace.md) and the
[Crystallizer](spirit-crystallizer.md) hand each other what they make:

* By default (*Output: machines, then network*), what a machine makes goes **instantly**, in the same tick, into the input
  of a neighbor that can use it (the Mill's dust into the Furnace, gem dust into the Crystallizer); only the rest goes to
  the network. The Crystallizer is preferred over the Furnace, and the Furnace over the Mill.
* *Output: network* does not feed the neighbors, and *Output: external* leaves everything in the output slots.
* An item never goes back to a machine of the kind it already went through, so a loop between machines (ingot to dust to
  ingot) neither spins forever nor multiplies the item.

<RecipeFor id="spirit_mill" />
