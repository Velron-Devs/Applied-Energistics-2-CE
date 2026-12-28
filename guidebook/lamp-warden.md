---
navigation:
  parent: occultae-index.md
  title: Lamp Warden
  icon: ae2:lamp_warden
  position: 60
item_ids:
- ae2:lamp_warden
---

# Lamp Warden

<BlockImage id="lamp_warden" scale="4" />

Takes care of the lamps of the Dimensional Mineshafts **touching it** (up to 6).

* **Empty Mineshaft:** installs the best ready lamp from the network.
* **Worn lamp** (90% by default): removes it before it breaks, returns it to the network and installs another.
* **Restocking** (Afrit Warden or above): when fewer ready lamps of a type are left than configured, it asks AE2
  for one. With an Afrit tier [Ritual Chamber](ritual-chamber.md) in the network, AE2 uses the repair pattern: worn lamp + 3 otherworld essence +
  spirit attuned gem → the same lamp, as new.
* **Modes** (shift + right-click with an empty hand): *best available* (Djinni Warden or above; upgrades by
  itself when a better lamp shows up) or *same type*.

<RecipeFor id="lamp_warden" />

It climbs tiers with the [Ascension Seals](ascension.md).
