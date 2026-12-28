---
navigation:
  parent: occultae-index.md
  title: Altar de almas
  icon: ae2:soul_reliquary
  position: 30
item_ids:
- ae2:soul_reliquary
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
---

# Altar de almas

<BlockImage id="soul_reliquary" scale="4" />

El Altar no daña a nadie. Cuando un mob muere cerca, de cualquier forma, **cosecha su alma** y la envía a la red
pagando energía AE2 (100 AE + 5 por punto de vida). El botín queda donde cayó.

* **Área:** cubo de radio 4 (9×9×9) en Foliot. Cada [Sello](ascension.md) suma 2; en Marid cada alma cuesta la mitad.
* **Ver alcance:** el botón inferior dibuja el cubo con partículas.
* **Mobs atascados:** un mob a 0 de vida que el juego no retira durante 100 ticks es cosechado y retirado. Nunca
  afecta a jugadores, jefes ni al tag sin alma (`altar.cleanStuckMobs` lo desactiva).
* **Varios altares:** la muerte va al más cercano que acepte el alma.
* **Nunca dan alma:** jugadores, jefes, mobs del tag `ae2:soulless` y mobs invocados desde un alma.

También extrae almas de Gemas de alma, Viales y Herramientas de encarcelamiento de Industrial Foregoing llenas.

## Filtro

La rejilla 9×2 es el filtro (lista blanca o negra). Arrastra huevos desde JEI, haz clic con un huevo o una Gema llena,
usa el [Designador](souls.md) o escribe un tag como `#c:cows`. Clic derecho quita.

## Tarjetas

<ItemLink id="reliquary_card_range" />: +2 de radio cada una, máximo 2.

<ItemLink id="reliquary_card_amplifier" />: +1 alma por muerte cada una, máximo 2, pero cada tarjeta multiplica la
energía de cada cosecha (3× por defecto, `altar.amplifierEnergyFactor`).

<RecipeFor id="soul_reliquary" />

<RecipeFor id="reliquary_card_range" />

<RecipeFor id="reliquary_card_amplifier" />

Sube de nivel con los [Sellos de ascensión](ascension.md).
