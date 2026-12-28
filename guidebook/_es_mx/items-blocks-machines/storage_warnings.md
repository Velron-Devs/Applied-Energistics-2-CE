---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Avisos de almacenamiento
  icon: drive
  position: 211
categories:
- devices
---

# Avisos de almacenamiento

Al abrir una terminal, esta revisa las [celdas de almacenamiento](storage_cells.md) de cada <ItemLink id="drive" /> y
<ItemLink id="chest" /> de la red, o la celda portátil que se abrió. Si queda libre como máximo el 10% de los
[bytes o tipos](../ae2-mechanics/bytes-and-types.md) de una clase de recurso (objetos, fluidos, etc.), primero aparece un aviso.
Presione *Ignorar* para seguir a la terminal.

Todas las celdas de la misma clase de recurso cuentan juntas. Hay almacenamiento que no se revisa:

* Las celdas con <ItemLink id="void_card" />, porque su función es estar llenas.
* Los tipos de las [celdas sin tipos](typeless_and_large_cells.md), salvo que el servidor les ponga un límite.
* Las [celdas infinitas](infinity_cells.md), las celdas a granel y lo que haya detrás de un <ItemLink id="storage_bus" />.

# Elegir los avisos

*Elegir avisos*, en el propio aviso, o la pestaña *Avisos de almacenamiento*, en la configuración de la terminal, permite
desactivarlos todos o solo los de algunos recursos. Cada jugador tiene su propia elección.

El porcentaje es `storageWarningThreshold` en la configuración común del servidor.

Aparte de esto, el dueño de una unidad ME o de un cofre ME recibe un mensaje en el chat cuando se llena una de sus celdas. Es la
opción `notifyFullStorageCells`.
