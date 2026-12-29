---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Reponedor ME
  icon: replenisher
  position: 112
categories:
- devices
item_ids:
- ae2:replenisher
---

# El reponedor ME

<BlockImage id="replenisher" scale="8" />

Una <ItemLink id="interface" /> grande pensada para mantener existencias: tiene 18 ranuras y cada una puede guardar
mucho más que un montón normal. Haz clic central en una ranura configurada para indicar la cantidad. Usa un
[canal](../ae2-mechanics/channels.md).

Un botón decide qué pasa con lo que supere la cantidad configurada: se queda en el reponedor o vuelve a la red.

## Mejoras

*   La <ItemLink id="crafting_card" /> pide al [sistema de fabricación automática](../ae2-mechanics/autocrafting.md) lo que falte. Las
    cantidades enormes se fabrican en varios trabajos más pequeños.
*   <ItemLink id="fuzzy_card" />

## Al quitarlo

El contenido se queda dentro del objeto cuando el reponedor se rompe, se desmonta con la llave o explota, y vuelve al
colocarlo de nuevo. Solo las tarjetas de mejora caen aparte. Los comandos que sustituyen bloques, como `/setblock`,
borran el contenido igual que en los cofres.

<RecipeFor id="replenisher" />
