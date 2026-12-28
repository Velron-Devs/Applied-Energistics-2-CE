---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Multiplicador de cristales
  icon: certus_quartz_crystal
  position: 318
categories:
- machines
item_ids:
- ae2:crystal_multiplier
- ae2:crystal_multiplier_advanced
- ae2:crystal_multiplier_elite
- ae2:crystal_multiplier_ultimate
- ae2:crystal_processing_machine
- ae2:crystal_processing_machine_advanced
- ae2:crystal_processing_machine_elite
- ae2:crystal_processing_machine_ultimate
- ae2:crystal_crafting_machine
---

# Multiplicador de cristales

Con Mekanism instalado se añaden tres máquinas. Sus recetas usan materiales de Mekanism, y los instaladores de nivel de
Mekanism mejoran un multiplicador o una procesadora ya colocados al siguiente nivel sin perder su contenido.

## Multiplicador de cristales

Pon cristales de cuarzo certus, de cuarzo certus cargado o de fluix en sus ranuras de semilla. Nunca se consumen. Cada
16 cristales forman una línea, y cada línea añade 2 cristales a cada lote, hasta 64 líneas. Todas las ranuras de semilla
usan el mismo tipo de cristal.

| Nivel | Velocidad | Ranuras de semilla | Ranuras de salida |
| --- | --- | --- | --- |
| Básico | 1x | 1 | 3 |
| Avanzado | 2x | 2 | 6 |
| De élite | 4x | 4 | 9 |
| Definitivo | 8x | 8 | 12 |

Un nivel más alto también gasta más energía por tick. Cada <ItemLink id="speed_card" /> añade líneas (10 veces más con
cuatro) y cada <ItemLink id="energy_card" /> reduce el consumo (a una décima parte con cuatro).

## Procesadora de cristales

Convierte un objeto en otro en 3, 5, 7 o 9 columnas independientes. Fabrica los circuitos impresos y el silicio del
<ItemLink id="inscriber" /> sin prensa. Cada tarjeta de aceleración reduce el tiempo a la mitad y duplica la energía por
tick, y las tarjetas de energía reducen el consumo.

## Máquina de fabricación de cristales

Fabrica sin energía la receta de su cuadrícula de 3x3, tomando un objeto de cada casilla usada. Los botones de la
izquierda bloquean la receta, traen de los inventarios adyacentes los ingredientes que faltan y limitan cuántos objetos
caben en cada casilla (1, 4, 16 o 64). El resultado va a un inventario en su lado derecho, visto de frente.

## Energía y salida

El multiplicador y la procesadora toman energía de la red o de cables de FE. Los productos van a la red ME; el botón de
la izquierda los expulsa a los inventarios adyacentes, lo que también ocurre sin red. Lo que no cabe en ningún sitio se
queda en las ranuras de salida y la máquina se detiene cuando se llenan. Una tarjeta de redstone añade control por
redstone.

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
