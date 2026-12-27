---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Almas
  icon: soul_storage_cell_1k
  position: 413
categories:
- tools
item_ids:
- ae2:soul_collector
- ae2:soul_broadcast
- ae2:broadcast_connect_tool
- ae2:range_card
- ae2:soul_card
- ae2:ender_star
---

# Almas

Con Industrial Foregoing Souls, la red puede guardar almas y usarlas para acelerar máquinas. Solo está en la versión de
NeoForge.

Las almas aparecen en las terminales, y las mueven el <ItemLink id="import_bus" />, el <ItemLink id="export_bus" />, el
<ItemLink id="storage_bus" /> y la <ItemLink id="interface" />. Sus [discos](resource_cells.md) guardan 10 almas por byte. Para
filtrar por almas, haz clic en una ranura de filtro con una carcasa de celda de almas.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_cell_housing" />

  <RecipeFor id="soul_storage_cell_1k" />
</OptionalSection>

## Recolector de almas

Mete en la red las almas de todas las bases láser de almas de su chunk, sin tuberías. Cada tarjeta de alcance añade un
anillo de chunks a su alrededor: 3×3 chunks con una, 5×5 con dos. Solo alcanza chunks cargados y necesita un canal.

Un <ItemLink id="import_bus" /> encima de una base láser de almas también saca sus almas. Fíltralo por almas, o puede sacar
también la lente.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_collector" />

  <RecipeFor id="range_card" />
</OptionalSection>

## Difusor de almas

Acelera cada máquina enlazada como lo harían seis Soul Surges, por las almas de uno: un alma cada 15 segundos por cada
máquina. Las máquinas pueden estar a hasta 8 bloques en horizontal, y 16 más con cada tarjeta de alcance (hasta 40), a
cualquier altura y en la misma dimensión. Necesita un canal.

Las máquinas se enlazan con la herramienta de enlace del difusor:
- Haz clic derecho en un difusor de almas para seleccionarlo, y otra vez para quitar la selección.
- Haz clic derecho en una máquina para enlazarla o desenlazarla.
- Haz Shift + clic derecho al aire para quitar la selección.

Mientras la tienes en la mano, el difusor seleccionado se resalta en verde, sus máquinas en amarillo y las de otros difusores
en rojo. La pantalla del difusor muestra la lista de sus máquinas: haz clic en una para resaltarla.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_broadcast" />

  <RecipeFor id="broadcast_connect_tool" />

  <RecipeFor id="ender_star" />
</OptionalSection>

## Tarjeta de almas

Una mejora que acelera el bloque que está delante de un <ItemLink id="import_bus" />, un <ItemLink id="export_bus" />, una
<ItemLink id="cable_interface" /> o un <ItemLink id="cable_pattern_provider" />. En un bloque <ItemLink id="pattern_provider" />
acelera todas las máquinas a las que empuja.

Su velocidad va de uno a seis Soul Surges. Haz clic derecho con la tarjeta para subirla, y Shift + clic derecho para bajarla.
Cada máquina cuesta esa cantidad de almas cada 15 segundos.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_card" />
</OptionalSection>

## Conviene saber

- Solo uno acelera cada máquina a la vez: un difusor de almas, una tarjeta de almas o un Soul Surge.
- Las máquinas que muestran que están apagadas, como un horno sin fuego, no cuestan almas.
- Las máquinas de este mod, como el <ItemLink id="molecular_assembler" /> y el <ItemLink id="inscriber" />, también se aceleran, y
  solo cuestan almas mientras trabajan.
- Los bloques con la etiqueta `c:tick_acceleration_disallowed` nunca se aceleran.
