---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Terminales de discos y filtros
  icon: drive_terminal
  position: 211
categories:
- devices
item_ids:
- ae2:drive_terminal
- ae2:filter_terminal
---

# Terminales de discos y filtros

Las dos son [subpartes de cable](../ae2-mechanics/cable-subparts.md) que administran otros dispositivos de la red desde
un solo sitio, y las dos usan un [canal](../ae2-mechanics/channels.md). También existen como
[terminales inalámbricas](wireless_terminals.md).

## Terminal de discos ME

<ItemImage id="drive_terminal" scale="4" />

Muestra cada <ItemLink id="drive" /> de la red con su nombre, posición, prioridad y discos. Se pueden sacar, meter y
cambiar discos sin ir hasta la unidad ME. Con Shift + clic en un disco del inventario se coloca en la primera ranura libre.
El buscador encuentra nombres de unidades ME, posiciones y nombres de discos.

<RecipeFor id="drive_terminal" />

## Terminal de filtros ME

<ItemImage id="filter_terminal" scale="4" />

Muestra los filtros de todos los <ItemLink id="storage_bus" />, <ItemLink id="import_bus" />,
<ItemLink id="export_bus" /> y <ItemLink id="formation_plane" /> de la red, junto con el bloque al que apunta cada uno.

* Haz clic en una ranura de filtro con algo en la mano para filtrarlo, o clic derecho con un recipiente lleno para
  filtrar su contenido
* Haz clic con la mano vacía o Shift + clic para vaciar una ranura
* Haz clic en la estrella para dejar un dispositivo arriba de la lista

<RecipeFor id="filter_terminal" />
