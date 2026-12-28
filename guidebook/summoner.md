---
navigation:
  parent: occultae-index.md
  title: Summoner
  icon: ae2:summoner
  position: 40
item_ids:
- ae2:summoner
- ae2:summon_anchor
- ae2:ritual_terminal
---

# Summoner

<BlockImage id="summoner" scale="4" />

Spawns mobs **in the world, right above it**. Click to open.

* **Left:** the souls in the network (with amounts) and the unlocked summoning rituals (✦), which come from the
  pentacles of the [Ritual Chambers](ritual-chamber.md) of the same network.
* **Right:** the selected entry, its ingredients (✖ marks what is missing), the amount and **Summon**. Requests go
  into a queue of up to 4 (8, 16 or 32 with the [Ascension Seals](ascension.md)).
* **Souls** spawn the mob with **no drops and no XP** (otherwise a soul would turn into drops).
* **Rituals:** possessions, wild hordes, spirits with jobs, familiars. The Occultism ritual itself runs, so the Up to the spirit of the
  Summoner's tier (a Foliot Summoner only runs Foliot rituals).
  spirit gets the right job and familiars belong to whoever requested them.
* **Keep N alive:** the `Request`/`Keep` button switches modes. In "Keep", the Summoner counts its own mobs nearby
  every 2 seconds and summons another when there are fewer than N. Next to a
  [Soul Altar](soul-reliquary.md), that is a farm without redstone.
* **Redstone:** a pulse repeats the last request.
* **Cancel:** the `X` button cancels the summon in progress and returns the soul or ingredients to the network (the
  energy spent is not refunded).
* **Summoning Anchor** (Afrit Summoner or above): <ItemLink id="summon_anchor" /> makes the mob appear on top of it instead. It needs no cable: link it with the
  [Soul Designator](souls.md), then pick among the linked Anchors with the
  `A` button or with the [Soul Designator](souls.md). A blocked, unloaded or removed Anchor cancels the request and
  returns the resources.
* **From any ME terminal:** the Summoner offers a request for each soul in the network ("Summon: Cow") and for each ritual a
  Chamber unlocks. Pick it in the terminal's crafting list and AE2 sends it to the Summoner's queue. If the soul or an
  ingredient is missing, the job waits. The request is virtual and is never stored.
* **Ritual Terminal:** <ItemLink id="ritual_terminal" /> lists the Chambers and Summoners of the network and cancels
  summons remotely.
* **Energy:** per soul, 200 AE + 10 per point of the mob's health (cow 300, warden 5200); per ritual, 1000 AE
  times the spirit tier.
* **Thaumaturgic Cards:** right-click the Summoner with the card in hand to install it.

<RecipeFor id="summoner" />

It climbs tiers with the [Ascension Seals](ascension.md).
