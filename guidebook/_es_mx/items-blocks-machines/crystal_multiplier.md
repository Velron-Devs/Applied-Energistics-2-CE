---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas de cristales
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

# Máquinas de cristales

Con Mekanism instalado hay tres máquinas más para los cristales. Se construyen con materiales de Mekanism. Los instaladores de nivel
de Mekanism suben al siguiente nivel un multiplicador o una procesadora ya colocados, que conservan su contenido.

## Multiplicador de cristales

Pon cristales de cuarzo certus, de cuarzo certus cargado o de fluix en los huecos de semilla del
<ItemLink id="crystal_multiplier" />. Nunca se consumen. Cada 16 cristales forman una línea, y cada línea añade 2 cristales a cada
lote, hasta 64 líneas. Todos los huecos de semilla llevan el mismo tipo de cristal.

| Nivel | Velocidad | Huecos de semilla | Huecos de salida |
| --- | --- | --- | --- |
| Básico | 1x | 1 | 3 |
| Avanzado | 2x | 2 | 6 |
| De élite | 4x | 4 | 9 |
| Definitivo | 8x | 8 | 12 |

Un nivel más alto también gasta más energía por tick. Cada <ItemLink id="speed_card" /> añade líneas, 10 veces más con cuatro, y
cada <ItemLink id="energy_card" /> reduce el consumo, a una décima parte con cuatro.

## Procesadora de cristales

La <ItemLink id="crystal_processing_machine" /> tiene 3, 5, 7 o 9 columnas, cada una por su cuenta. Hace los circuitos impresos y el
silicio impreso del <ItemLink id="inscriber" /> sin prensas. Cada tarjeta de aceleración reduce el tiempo a la mitad y duplica la
energía por tick. Las tarjetas de energía reducen el consumo.

## Fabricadora de cristales

La <ItemLink id="crystal_crafting_machine" /> craftea sin energía la receta de su cuadrícula de 3x3. Los botones de su izquierda
bloquean la receta, toman de los inventarios de al lado los ingredientes que faltan y limitan cuántos objetos caben en cada hueco:
1, 4, 16 o 64. El resultado va al inventario de su lado derecho, vista de frente.

## Energía y salida

El multiplicador y la procesadora toman energía de la red o de cables de FE. Sus productos van a la red ME. Un botón de la izquierda
los manda a los inventarios de al lado, lo que también ocurre sin red. Cuando los huecos de salida se llenan, la máquina se detiene.
Con una <ItemLink id="redstone_card" />, la redstone la controla.

<Row>
<BlockImage id="crystal_multiplier" scale="4" />
<BlockImage id="crystal_processing_machine" scale="4" />
<BlockImage id="crystal_crafting_machine" scale="4" />
</Row>
