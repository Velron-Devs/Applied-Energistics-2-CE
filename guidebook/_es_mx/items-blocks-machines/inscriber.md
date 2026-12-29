---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Prensador
  icon: inscriber
  position: 310
categories:
- machines
item_ids:
- ae2:inscriber
- ae2:inscriber_x8
- ae2:inscriber_x16
- ae2:advanced_inscriber
- ae2:advanced_inscriber_x8
- ae2:advanced_inscriber_x16
---

# El prensador

<BlockImage id="inscriber" scale="8" />

El prensador se usa para inscribir circuitos y [procesadores](processors.md) con [prensas](presses.md), y para triturar
varios objetos y convertirlos en polvo. Acepta tanto la energía de AE2 (AE) como Fabric/Forge Energy (E/FE). Puede
funcionar por lados, de modo que los objetos vayan a distintas ranuras de su inventario según el lado por el que se
inserten. Para facilitarlo, se puede girar con una <ItemLink id="certus_quartz_wrench" />. También se puede configurar
para que empuje los resultados a los inventarios adyacentes.

El tamaño de la reserva de entrada se puede ajustar. Por ejemplo, si quieres alimentar desde un inventario un gran
conjunto de prensadores, te conviene una reserva pequeña para que los materiales se repartan mejor entre ellos (en vez
de que el primero se llene hasta 64 y los demás queden vacíos).

Las 4 prensas de circuitos se usan para fabricar [procesadores](processors.md)

<Row>
  <ItemImage id="silicon_press" scale="4" />

  <ItemImage id="logic_processor_press" scale="4" />

  <ItemImage id="calculation_processor_press" scale="4" />

  <ItemImage id="engineering_processor_press" scale="4" />
</Row>

La prensa de nombre, en cambio, se puede usar para nombrar bloques como en un yunque, lo que resulta útil para etiquetar
cosas en una <ItemLink id="pattern_access_terminal" />.

<ItemImage id="name_press" scale="4" />

## Ajustes

* El prensador se puede configurar para que funcione por lados (como se explica más abajo) o para que admita entradas en
  cualquier ranura desde cualquier lado, con un filtro interno que decide qué va en cada sitio. En el modo sin lados, no
  se pueden extraer objetos de las ranuras superior e inferior.
* El prensador se puede configurar para que empuje objetos a los inventarios adyacentes.
* El tamaño de la reserva de entrada se puede ajustar: la opción grande es para un prensador independiente que alimentas
  a mano, y la pequeña hace más viables los montajes grandes en paralelo.
* Cada prensa tiene un candado. La automatización no puede sacar una prensa bloqueada. En los prensadores normales empiezan
    desbloqueadas, y en los avanzados, bloqueadas.

## La interfaz gráfica y los lados

En el modo por lados, el prensador filtra qué va en cada sitio según el lado por el que insertas o extraes.

![Interfaz gráfica del prensador](../assets/diagrams/inscriber_gui.png)
![Lados del prensador](../assets/diagrams/inscriber_sides.png)

A. **Entrada superior**, a la que se accede por la parte de arriba del prensador (se pueden meter objetos en esta ranura
y también sacarlos)

B. **Entrada central**, en la que se inserta por los lados izquierdo, derecho, delantero y trasero del prensador (en
esta ranura solo se pueden meter objetos, no sacarlos)

C. **Entrada inferior**, a la que se accede por la parte de abajo del prensador (se pueden meter objetos en esta ranura
y también sacarlos)

D. **Salida**, de la que se extrae por los lados izquierdo, derecho, delantero y trasero del prensador (de esta ranura
solo se pueden sacar objetos, no meterlos)

## Automatización simple

Por ejemplo, como tienen lados y se pueden girar, puedes semiautomatizar los prensadores así:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/inscriber_hopper_automation.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

O simplemente meter y sacar cosas del prensador con tuberías en el modo sin lados.

## Mejoras

El prensador admite las siguientes [mejoras](upgrade_cards.md):

*   <ItemLink id="speed_card" />

## Receta

<RecipeFor id="inscriber" />

# Prensadores grandes y avanzados

<Row>
  <BlockImage id="inscriber_x8" scale="3" />

  <BlockImage id="inscriber_x16" scale="3" />

  <BlockImage id="advanced_inscriber" scale="3" />

  <BlockImage id="advanced_inscriber_x8" scale="3" />

  <BlockImage id="advanced_inscriber_x16" scale="3" />
</Row>

Hay prensadores que hacen más a la vez y otros que trabajan más rápido:

*   El <ItemLink id="inscriber_x8" /> y el <ItemLink id="inscriber_x16" /> hacen hasta 8 o 16 operaciones de la misma receta a la vez,
    con el tiempo y la energía de una. Todas tienen que caber en la ranura de salida.
*   El <ItemLink id="advanced_inscriber" /> trabaja más rápido y admite hasta 5 <ItemLink id="speed_card" />. El
    <ItemLink id="advanced_inscriber_x8" /> y el <ItemLink id="advanced_inscriber_x16" /> hacen además hasta 8 o 16 operaciones a la vez.

<RecipeFor id="inscriber_x8" />

<RecipeFor id="inscriber_x16" />

<RecipeFor id="advanced_inscriber" />

<RecipeFor id="advanced_inscriber_x8" />

<RecipeFor id="advanced_inscriber_x16" />
