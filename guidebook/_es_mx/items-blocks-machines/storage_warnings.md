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

Al abrir un terminal de almacenamiento, AE2 revisa las [celdas de almacenamiento](storage_cells.md) de las
<ItemLink id="drive" /> y los <ItemLink id="chest" /> de la red. Si queda libre como máximo un 10% de los
[bytes o tipos](../ae2-mechanics/bytes-and-types.md) de una clase de recurso (objetos, fluidos, etc.), aparece un aviso
antes de llegar al terminal. Pulsa *Ignorar aviso* para continuar. La falta de tipos se avisa antes que la de bytes, y
los buses de almacenamiento no se revisan.

El botón de aviso a la izquierda del terminal permite elegir de qué clases de recurso quieres avisos, y en los ajustes
del terminal se pueden desactivar por completo. Los servidores pueden cambiar el porcentaje con
`storageWarningThreshold`.

Además, el propietario de una unidad de almacenamiento o de un cofre ME recibe un mensaje en el chat cuando una de sus
celdas se llena por completo (`notifyFullStorageCells`).
