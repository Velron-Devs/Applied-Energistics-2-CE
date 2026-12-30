---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Automatización agrícola
  icon: molecular_assembler
  position: 312
categories:
- machines
item_ids:
- ae2:crop_assembly_chamber
- ae2:biomaterial_synthesis_chamber
- ae2:amplification_card
- ae2:yield_synthesis_card
- ae2:milk_protein
- ae2:fungus_mixture
---

# Automatización agrícola

Con Mystical Agriculture instalado, dos máquinas cultivan y fabrican materiales biológicos dentro de la red. El objeto
de su ranura es solo una plantilla: nunca se gasta. En Fabric hace falta el port no oficial
de Mystical Agriculture.

Cada ciclo cuesta 200 AE y dura 10 segundos, o 1 segundo con dos <ItemLink id="speed_card" />. La energía puede venir
de la red o de cables FE, que llenan una reserva interna que la máquina usa primero.

## Cámara de ensamblaje de cultivos

Se hace con seis <ItemLink id="energy_cell" /> alrededor de un <ItemLink id="molecular_assembler" />, con un
acelerador de crecimiento arriba y otro abajo.

Da lo que soltaría el cultivo completamente crecido al romperlo, semillas incluidas. No se planta nada en el mundo.
Acepta todo lo que crece por edad, incluidas las semillas de Mystical Agriculture, sin necesitar tierra de cultivo ni el
bloque que pide su cultivo. Las flores dan 3 iguales y la flor de chorus se da a sí misma y una fruta de chorus.

Además necesita 1 cubo de agua por ciclo. Su depósito guarda 200 cubos, se puede llenar con tuberías y se usa antes que
el agua de la red.

La Tarjeta de amplificación triplica la producción. Caben hasta 6 y se hace con cuatro de estas cámaras, cuatro
coprocesadores de fabricación y una tarjeta avanzada.

## Cámara de síntesis de biomateriales

Se hace con un <ItemLink id="molecular_assembler" /> rodeado de ocho <ItemLink id="fluix_crystal" />.

| Plantilla | Productos |
| --- | --- |
| Huevo generador de gallina | Huevo |
| Huevo generador de oveja | Lana blanca |
| Huevo generador de vaca | Proteína de leche |
| Huevo generador de champiñaca | Proteína de leche y Mezcla de hongos |
| Brote | 5 troncos y el brote, más una manzana con el roble |
| Champiñón u hongo del Nether | 3 iguales |

Con Industrial Foregoing, los brotes dan además látex, los huevos generadores dan el fluido de su receta del taladro
láser de fluidos y las demás criaturas dan baba rosa y carne líquida. Los discos de monstruos también sirven como
plantilla: cada ciclo da lo de todas sus criaturas formadas.

La Tarjeta de rendimiento de síntesis triplica la producción. Caben hasta 6 y se hace como la de amplificación, con
estas cámaras.

## Salida

El botón de la izquierda elige adónde van los productos: a la red, o solo a los contenedores de los lados elegidos. En
el segundo modo, o sin una red que funcione, lo que no quepa se pierde. Vigila el espacio.

La Proteína de leche quita los efectos como la leche y con un cubo de agua hace un cubo de leche. La Mezcla de hongos se
come como el estofado de champiñones, se hace con dos champiñones y con un cuenco da estofado.
