---
navigation:
  parent: occultae-index.md
  title: Conclave
  icon: ae2:conclave_throne
  position: 7
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
- ae2:sigil_zagan
---

# Conclave

The top of the ladder. A **Conclave** is an altar that calls one of the demons of the Goetia to serve the ME network,
in exchange for a sacrifice and a soul tribute that never stops.

## The altar

The <ItemLink id="conclave_throne" /> sits in the middle of a <ItemLink id="conclave_stone" /> floor, surrounded by
<ItemLink id="conclave_pillar" /> columns with a candle (any kind) on top. The Throne connects to ME cable.

* **Lesser altar** (Presidents and Dukes): 5×5 floor and 4 columns of 2 Pillars at the corners.
* **Greater altar** (Kings): 7×7 floor and 8 columns of 3 Pillars (corners and the middle of each side).

Click the Throne with a **sigil** to choose who is called. The window shows the sacrifice, what the network already
has and what is missing from the altar.

## The pact

1. **Summon** takes the sacrifice from the network (souls and items) and the demon itself appears over the Throne,
   turning slowly, with its heads following whoever watches.
2. While it lasts, the demon grants its power to the **whole network**.
3. Every minute it takes a **soul tribute** of its theme. Each cycle it has a **whim**, a soul type drawn from the
   theme and shown in the window: it takes the tribute in those souls, or **twice as many** other souls of the theme.
   Miss it and the pact breaks. A one-mob soul farm can't keep a demon.

Taking the sigil, breaking the altar or dismissing the demon also ends the pact, and the sacrifice is not returned. A
network holds **one King** and **two** Dukes or Presidents at once, each demon only once.

## The demons

| Demon | Rank | Power | Sacrifice | Tribute |
|---|---|---|---|---|
| <ItemLink id="sigil_paimon" /> | King | every crafting table recipe becomes a pattern; the Throne makes it on the spot | 32 villager souls, 4 evoker, 2 nether stars, 2 Marid essences, 8 Anima Processors | 32 souls/min |
| <ItemLink id="sigil_belial" /> | King | **infinite channels**: the network ignores the AE2 channel limit (cables and controllerless networks) | 32 blaze souls, 16 wither skeleton, 2 nether stars, 2 Marid essences, 8 Solomonic Brass | 32 souls/min |
| <ItemLink id="sigil_bune" /> | Duke | **Vault of Bune**: storage with no limit on types or amount. If the pact breaks, the vault **locks** until Bune returns | 32 piglin souls, 16 gold blocks, 8 emerald blocks, 4 Solomonic Brass | 8 souls/min |
| <ItemLink id="sigil_zagan" /> | King | raw ore entering the network becomes **twice** the ingots (1 raw iron → 2 iron ingots); a crafting job waiting for raw ore still gets it | 32 cow souls, 16 drowned, 2 nether stars, 2 Marid essences, 8 raw gold blocks, 8 raw iron blocks | 32 souls/min |
| <ItemLink id="sigil_glasya_labolas" /> | President | Altars harvest with no energy, every soul comes out doubled and their radius grows by 4 | 16 pillager souls, 4 vindicator, 4 Solomonic Brass, 1 Marid essence | 8 souls/min |
| <ItemLink id="sigil_marbas" /> | President | every machine a Pattern Provider of the network pushes into works at **double speed** (furnaces, other mods' machines, the Molecular Assembler and the Inscriber) | 8 iron golem souls, 16 zombie, 4 Solomonic Brass, 8 Engineering Processors, 1 Marid essence | 8 souls/min |

Themes: **Paimon** villager, witch, enderman, evoker; **Belial** blaze, wither skeleton, ghast, magma cube; **Zagan** cow, drowned, witch, zombified piglin; **Bune** piglin, zombified piglin, zombie, skeleton; **Glasya-Labolas** pillager, vindicator, spider, hoglin; **Marbas** iron golem, zombie, husk, cave spider.

Each sigil shows the demon as the *Ars Goetia* describes it: **Paimon** comes crowned, preceded by a train of trumpets
and cymbals; **Belial**, as two angels in a chariot of fire; **Bune**, a three-headed dragon (dog, griffin and man);
**Glasya-Labolas**, a dog with a griffin's wings; **Marbas**, a great lion with a brass paw and gears turning on
its back; **Zagan**, a bull with a griffin's wings and gold-tipped horns.

Paimon's patterns have low priority: the ones you encode win. The Vault of Bune is kept in the world; breaking the
Throne carries the vault in the item.

## Making the Conclave

The bottleneck is <ItemLink id="iesnium_alloy_ingot" />: every ingot is a 12-ingredient **Marid** ritual on Solomon's Great Circle (two iesnium
blocks, Anima Alloy, Afrit essence...) with the sacrifice of an Evoker, Vindicator, Ravager or Piglin Brute, and it
makes **one**. By hand it is a martyrdom of bowls; in a Marid [Ritual Chamber](ritual-chamber.md) with the Anima line on the network, the
sacrifice's soul comes from the [Altar](soul-reliquary.md).

With the Brass, the rest is the crafting table: 8 Otherstone around one Brass make 8 Conclave Stones, and two stacked
Stones make 2 Pillars. Only the Throne goes back to the circle, in a full **Marid** ritual. A lesser altar takes
**5 Brass**; a King's altar, **10** (plus 4 for the Throne). See for yourself:

<RecipeFor id="iesnium_alloy_ingot" />

<RecipeFor id="conclave_throne" />

<RecipeFor id="conclave_stone" />

<RecipeFor id="conclave_pillar" />

<RecipeFor id="sigil_paimon" />

<RecipeFor id="sigil_belial" />

<RecipeFor id="sigil_bune" />

<RecipeFor id="sigil_glasya_labolas" />

<RecipeFor id="sigil_marbas" />

<RecipeFor id="sigil_zagan" />
