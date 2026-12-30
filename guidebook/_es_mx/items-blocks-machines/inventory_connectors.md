---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Conectores ME de mods de almacenamiento
  icon: storage_bus
  position: 221
categories:
- devices
item_ids:
- ae2:me_toms_storage_connector
- ae2:me_sophisticated_storage_connector
- ae2:me_sophisticated_backpack_connector
- ae2:me_functional_storage_connector
---

# Conectores ME de mods de almacenamiento

Un solo bloque que mete toda una pared de almacenamiento en la red, en lugar de un <ItemLink id="storage_bus" /> por
inventario. Conéctale un cable ME; usa un canal. Cada conector solo existe si su mod está instalado.

| Conector | Qué monta |
| --- | --- |
| Tom's Storage | Cualquier inventario, unido a través de otros inventarios y de las molduras de Tom's |
| Sophisticated Storage | Sus cofres, barriles, cajas de shulker y controladores |
| Sophisticated Backpacks | Las mochilas colocadas |
| Functional Storage | Sus cajones, controladores y puntos de acceso del controlador |

## Búsqueda de inventarios

El escaneo empieza junto al conector y se extiende por los inventarios y bloques de su mod, hasta 16 bloques.
Un controlador aporta todos los almacenamientos enlazados a él, aunque el escaneo no haya llegado hasta ellos.

Un almacenamiento nunca se cuenta dos veces: solo lo monta un conector, y los que están detrás de un controlador
conectado no se montan otra vez por separado. Los bloques de una red ME se ignoran.

Haz clic derecho en el conector para ver las ranuras usadas, los inventarios y los tipos de objetos. Además vuelve a
escanear, útil después de enlazar un almacenamiento o de cambiar bloques sin actualizaciones de bloque.

Los conectores no hacen ticks: solo vuelven a leer un inventario cuando ha cambiado. No pongas además un bus de
almacenamiento en los mismos almacenamientos, porque su contenido se contaría dos veces.

En Fabric, los conectores funcionan con las versiones no oficiales de Sophisticated Storage, Sophisticated Backpacks y
Functional Storage.

## Cajones compactadores

Un cajón compactador, de Storage Drawers o de Functional Storage, muestra su contenido como pepitas, lingotes y bloques a la
vez. La autofabricación sabe que son las mismas existencias, también a través de un bus de almacenamiento, y nunca cuenta
con ellas dos veces.

## Receta

Lingotes de hierro, dos buses de almacenamiento ME, un procesador de ingeniería y dos de: un conector de inventario de
Tom's, un controlador de Sophisticated Storage, una mochila o un controlador de Functional Storage.

<RecipeFor id="me_toms_storage_connector" />

<RecipeFor id="me_sophisticated_storage_connector" />

<RecipeFor id="me_sophisticated_backpack_connector" />

<RecipeFor id="me_functional_storage_connector" />

## Ajustes

El alcance, el límite de escaneo, el consumo, si solo unen las molduras y una lista de bloques excluidos son las opciones
`connector` de `config/ae2-common.toml`. Las etiquetas de bloque `ae2:inventory_connector_trims` y
`ae2:inventory_connector_skip` deciden qué atraviesa el escaneo y qué no usa nunca.
