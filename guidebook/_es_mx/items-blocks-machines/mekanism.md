---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Químicos de Mekanism
  icon: pattern_provider
  position: 213
categories:
- devices
item_ids:
- ae2:chemical_cell_housing
- ae2:chemical_storage_cell_1k
- ae2:typeless_chemical_storage_cell_1k
- ae2:portable_chemical_cell_1k
- ae2:chemical_storage_cell_4k
- ae2:typeless_chemical_storage_cell_4k
- ae2:portable_chemical_cell_4k
- ae2:chemical_storage_cell_16k
- ae2:typeless_chemical_storage_cell_16k
- ae2:portable_chemical_cell_16k
- ae2:chemical_storage_cell_64k
- ae2:typeless_chemical_storage_cell_64k
- ae2:portable_chemical_cell_64k
- ae2:chemical_storage_cell_256k
- ae2:typeless_chemical_storage_cell_256k
- ae2:portable_chemical_cell_256k
- ae2:chemical_storage_cell_1m
- ae2:typeless_chemical_storage_cell_1m
- ae2:portable_chemical_cell_1m
- ae2:chemical_storage_cell_4m
- ae2:typeless_chemical_storage_cell_4m
- ae2:portable_chemical_cell_4m
- ae2:chemical_storage_cell_16m
- ae2:typeless_chemical_storage_cell_16m
- ae2:portable_chemical_cell_16m
- ae2:chemical_storage_cell_64m
- ae2:typeless_chemical_storage_cell_64m
- ae2:portable_chemical_cell_64m
- ae2:chemical_storage_cell_256m
- ae2:typeless_chemical_storage_cell_256m
- ae2:portable_chemical_cell_256m
- ae2:chemical_storage_cell_1b
- ae2:typeless_chemical_storage_cell_1b
- ae2:portable_chemical_cell_1b
- ae2:chemical_storage_cell_4b
- ae2:typeless_chemical_storage_cell_4b
- ae2:portable_chemical_cell_4b
- ae2:chemical_storage_cell_16b
- ae2:typeless_chemical_storage_cell_16b
- ae2:portable_chemical_cell_16b
- ae2:chemical_storage_cell_64b
- ae2:typeless_chemical_storage_cell_64b
- ae2:portable_chemical_cell_64b
- ae2:chemical_storage_cell_256b
- ae2:typeless_chemical_storage_cell_256b
- ae2:portable_chemical_cell_256b
- ae2:chemical_storage_cell_1t
- ae2:typeless_chemical_storage_cell_1t
- ae2:portable_chemical_cell_1t
- ae2:chemical_storage_cell_4t
- ae2:typeless_chemical_storage_cell_4t
- ae2:portable_chemical_cell_4t
- ae2:chemical_storage_cell_16t
- ae2:typeless_chemical_storage_cell_16t
- ae2:portable_chemical_cell_16t
- ae2:chemical_storage_cell_64t
- ae2:typeless_chemical_storage_cell_64t
- ae2:portable_chemical_cell_64t
- ae2:chemical_storage_cell_256t
- ae2:typeless_chemical_storage_cell_256t
- ae2:portable_chemical_cell_256t
- ae2:chemical_storage_cell_1q
- ae2:typeless_chemical_storage_cell_1q
- ae2:portable_chemical_cell_1q
- ae2:chemical_storage_cell_4q
- ae2:typeless_chemical_storage_cell_4q
- ae2:portable_chemical_cell_4q
- ae2:chemical_storage_cell_16q
- ae2:typeless_chemical_storage_cell_16q
- ae2:portable_chemical_cell_16q
- ae2:chemical_storage_cell_64q
- ae2:typeless_chemical_storage_cell_64q
- ae2:portable_chemical_cell_64q
- ae2:chemical_storage_cell_256q
- ae2:typeless_chemical_storage_cell_256q
- ae2:portable_chemical_cell_256q
- ae2:chemical_p2p_tunnel
- ae2:mekanistic_pattern_provider
- ae2:cable_mekanistic_pattern_provider
---

# Químicos de Mekanism

Con Mekanism (o Modern Mekanism) instalado, la red ME maneja los químicos igual que los objetos y los fluidos. Este
soporte está portado de Applied Mekanistics; si ese mod está instalado, es él quien se encarga de todo.

## Guardar y mover

* Los químicos se guardan en discos de químicos, con tipos, sin tipos o portátiles. Su carcasa se fabrica con osmio.
* Los terminales muestran los químicos de la red. Haz clic en uno con un tanque de químicos para llenarlo, o con un
  tanque lleno para vaciarlo en la red.
* Los buses de importación, exportación y almacenamiento, las interfaces, los proveedores de patrones y los emisores de
  nivel también funcionan con químicos.
* El túnel P2P de químicos transporta químicos. Sintoniza un túnel P2P con un tanque de químicos.
* Un bus de almacenamiento sobre un panel QIO de Mekanism da acceso a los objetos de su frecuencia.

Los químicos radiactivos no se pueden guardar en discos, y el condensador de materia no los acepta.

## Proveedor de patrones mekanístico

Este proveedor inserta cada ingrediente de un patrón de procesamiento por su propia cara de la máquina, para las
máquinas que solo admiten un ingrediente por un lado concreto. Existe como bloque y como panel.

1. En el terminal de codificación de patrones, pulsa la pestaña con el símbolo de radiación.
2. Con el cursor vacío, haz clic izquierdo o derecho en un ingrediente para elegir la cara por la que entra.
3. Codifica el patrón y ponlo en el proveedor.

Los ingredientes sin cara elegida entran por la cara que mira al proveedor.
