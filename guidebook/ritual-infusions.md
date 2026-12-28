---
navigation:
  parent: occultae-index.md
  title: Ritual Infusions
  icon: ae2:chalk_anima
  position: 65
---

# Ritual Infusions

A ritual of Occultism, done by hand: draw the tier's anima circle, put the piece of gear in the **golden bowl** and the
ingredients in the sacrificial bowls, and start it like any other ritual. The item comes back **the same**, with its
enchantments and durability, plus one infusion. It works with gear from any mod (through the tags
`ae2:infusable/...`). One infusion per item.

| Infusion | Pentacle | Goes on | Ingredients |
|---|---|---|---|
| **Third Eye Helm** | Lesser Anima Circle (Foliot) | helmets | 2 datura, otherworld essence, <ItemLink id="spirit_quartz" /> |
| **Bound Tool** | Anima Circle (Djinni) | pickaxes, shovels, axes, hoes | 2 fluix pearls, <ItemLink id="anima_alloy_ingot" />, ender pearl |
| **Reaping Blade** | Greater Anima Circle (Afrit) | swords and axes | Afrit essence, soul gem, 2 <ItemLink id="anima_alloy_ingot" />; sacrifice a common mob |
| **Soul Aegis** | Solomon's Great Circle (Marid) | chestplates | Marid essence, totem of undying, <ItemLink id="anima_processor" />, 2 <ItemLink id="iesnium_alloy_ingot" /> |
| **Ethereal Boots** | Lesser Anima Circle (Foliot) | boots | 2 feathers, phantom membrane, <ItemLink id="spirit_quartz" /> |
| **Anima Bow** | Anima Circle (Djinni) | bows | 2 fluix crystals, <ItemLink id="anima_alloy_ingot" />, spectral arrow |
| **Igneous Tool** | Greater Anima Circle (Afrit) | pickaxes, shovels, axes, hoes | Afrit essence, 2 blaze rods, <ItemLink id="anima_alloy_ingot" /> |
| **Gathering Greaves** | Solomon's Great Circle (Marid) | leggings | Marid essence, eye of ender, <ItemLink id="anima_processor" />, 2 <ItemLink id="iesnium_alloy_ingot" /> |

* **Third Eye Helm:** while worn, you have Occultism's Third Eye and see Otherworld blocks, without the purple
  filter or the effect icon (the Third Eye from datura still shows both).
* **Bound Tool:** the drops of every block you break go straight into the linked ME network (paying AE2 energy);
  whatever doesn't fit drops as usual.
* **Reaping Blade:** a mob it kills sends its soul to the linked network, for the energy the Soul Altar pays per soul.
  Players, bosses, `ae2:soulless` mobs and mobs summoned from a soul give nothing.
* **Soul Aegis:** when you would die, it spends 16 souls from the linked network (the most plentiful first) and saves you
  like a totem, then rests for 5 minutes. It doesn't save you from the void or `/kill`.
* **Ethereal Boots:** while worn, falls deal no damage.
* **Anima Bow:** with no arrows in your inventory, each shot takes a plain arrow from the linked network (paying AE2
  energy). With arrows of your own it uses them; Infinity and creative spend none.
* **Igneous Tool:** what the broken block drops comes out smelted, as from a furnace (ore into ingots, sand into
  glass). It needs no link.
* **Gathering Greaves:** what you pick up goes straight into the linked network (paying AE2 energy); whatever doesn't
  fit goes to your inventory. Sneak to pick up normally.

## Anima Chalk and the anima circles

The mod's rituals (crafting and infusion) use pentacles of their own, the **anima circles**, drawn with
<ItemLink id="chalk_anima" /> and Occultism chalks: impure white chalk, two <ItemLink id="spirit_quartz" /> and soul
sand (or soil) make the impure chalk, which **Spirit Fire** purifies. It works like Occultism's chalks (one glyph per
click, wears out with use); rainbow and void chalk count too.

<RecipeFor id="chalk_anima_impure" />

Each tier repeats the previous circle in the center and adds a ring that alternates Anima Chalk with the tier's color,
with another color at the cardinal points:

* **Lesser Anima Circle** (Foliot, 9×9): anima and purple, foundation points (white, gray or black), four candles.
* **Anima Circle** (Djinni, 13×13): a ring of anima and lime, non-white foundation points, four skulls.
* **Greater Anima Circle** (Afrit, 17×17): a ring of anima and orange, **red** points (Afrit essence), four spirit
  attuned crystals and four more candles.
* **Solomon's Great Circle** (Marid, 21×21): a ring of anima and **blue** (Marid essence), black points, four wither
  skeleton skulls and four more crystals.

Each drawing, with the button to preview it in the world, is in the Dictionary of Spirits, in the **Pentacles** tab
(and its shortcut in the **Occult AE** tab). In the [Ritual Chamber](ritual-chamber.md), the **Anima** line embeds the
circles (Djinni to Marid) and runs the mod's crafting rituals; infusions stay by hand.

## Linking

The Bound Tool, the Anima Bow, the Reaping Blade, the Soul Aegis and the Gathering Greaves need a network: **shift + right-click any Occult AE machine** (a
Altar, a Lamp Warden, a Chamber...) with the item in hand. The machine must be in the same dimension, loaded and
online; otherwise the item behaves like a plain one. The tooltip shows where it is linked.
