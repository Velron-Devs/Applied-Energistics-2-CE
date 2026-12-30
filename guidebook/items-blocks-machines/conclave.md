---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Conclave
  icon: conclave_throne
  position: 420
categories:
- tools
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_zagan
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
---

# Conclave

The Conclave calls a demon of the Goetia, which serves the whole network in exchange for a sacrifice and a regular tribute of
[mob souls](mob_souls.md).

## The altar

The <ItemLink id="conclave_throne" /> stands in the middle, connected to the network by a side or the top. It needs energy, but no channel. Its floor is one block below it,
made of <ItemLink id="conclave_stone" />, and the columns are <ItemLink id="conclave_pillar" /> with a candle of any color on top:
- **Dukes and presidents**: a floor of 5x5, and a column of 2 pillars in each corner.
- **Kings**: a floor of 7x7, and columns of 3 pillars in each corner and in the middle of each side.

<OptionalSection modId="occultism">
  <RecipeFor id="conclave_stone" />

  <RecipeFor id="conclave_pillar" />

  <RecipeFor id="conclave_throne" />
</OptionalSection>

## The pact

Right-click the throne with a sigil to choose the demon. Its screen shows the sacrifice that has to be in the network, and what is missing.

Each minute the demon takes 8 souls, or 32 if it is a king. It chooses a mob each time, which the screen shows. If the network
doesn't have those, it takes twice as many souls of the other mobs that it likes. If there are not enough of those either, it leaves. It also leaves when
the altar is broken or the sigil is taken. Calling it again needs the whole sacrifice.

A network can have one king and two dukes or presidents at once, and each demon only once. A pact waits while the network has no energy.

| Demon | What it does |
|---|---|
| <ItemLink id="sigil_paimon" /> | King. Every recipe of the crafting table can be ordered without a pattern. Your own patterns go first. Where a recipe takes several kinds of an item, what is missing is only crafted of the first, such as oak planks |
| <ItemLink id="sigil_belial" /> | King. The network has infinite channels |
| <ItemLink id="sigil_zagan" /> | King. Raw materials and ores that enter the network are smelted, and give twice as much |
| <ItemLink id="sigil_bune" /> | Duke. A vault for any amount of anything, without cells. It can only be used while the demon is there. The throne keeps it, even when it is broken |
| <ItemLink id="sigil_glasya_labolas" /> | President. Soul Altars reach 4 blocks farther, give twice the souls and use no energy |
| <ItemLink id="sigil_marbas" /> | President. Machines next to Pattern Providers work twice as fast. Not those in the block tag `ae2:marbas_ignores`, such as spawners |

<OptionalSection modId="occultism">
  <RecipeFor id="sigil_paimon" />

  <RecipeFor id="sigil_belial" />

  <RecipeFor id="sigil_zagan" />

  <RecipeFor id="sigil_bune" />

  <RecipeFor id="sigil_glasya_labolas" />

  <RecipeFor id="sigil_marbas" />
</OptionalSection>
