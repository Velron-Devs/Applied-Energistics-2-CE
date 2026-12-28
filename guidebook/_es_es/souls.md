---
navigation:
  parent: occultae-index.md
  title: Almas en la red ME
  icon: ae2:soul_storage_cell_1k
  position: 20
item_ids:
- ae2:soul_storage_cell_1k
- ae2:soul_storage_cell_4k
- ae2:soul_storage_cell_64k
- ae2:soul_storage_cell_16k
- ae2:soul_designator
---

# Almas en la red ME

El **alma** es un recurso propio de la red, uno por tipo de mob ("Alma de vaca ×128"). En la terminal se ve el huevo
del mob y se puede filtrar por tag de entidad (`#c:cows`).

* Las **celdas de almas** (1k, 4k, 16k, 64k) van en unidades como cualquier celda.
* Las almas salen del [Altar de almas](soul-reliquary.md): cosecha las de los mobs que mueren cerca y las extrae de
  Gemas y Viales de alma llenos.
* Pagan los **sacrificios** de los patrones de la [Cámara ritual](ritual-chamber.md) y las invoca el
  [Invocador](summoner.md).
* Con `chamberSoulGemPatterns` activado, la Cámara ofrece **Gema de alma vacía + 1 alma → Gema con ese mob**
  (desactivado por defecto).

## Designador de almas

<ItemImage id="soul_designator" scale="2" />

Shift + clic derecho en un Altar para enlazarlo. Luego clic derecho en un mob para añadirlo al filtro y shift + clic
derecho para quitarlo. Funciona incluso con aldeanos.

También apunta un [Invocador](summoner.md) a un Ancla de invocación: shift + clic derecho en el Invocador y luego en
el Ancla. Repetirlo sobre el Ancla en uso la desenlaza.

<RecipeFor id="soul_storage_cell_1k" />

<RecipeFor id="soul_designator" />
