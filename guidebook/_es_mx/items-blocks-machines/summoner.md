---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Invocador
  icon: summoner
  position: 416
categories:
- tools
item_ids:
- ae2:summoner
- ae2:summon_anchor
- ae2:soul_emitter
- ae2:ritual_terminal
---

# Invocador

El Invocador trae al mundo las criaturas de los rituales de Occultism, o las de las [almas de criaturas](mob_souls.md). Necesita un canal,
y se puede conectar por todos los lados menos por arriba. Las criaturas aparecen justo encima.

<OptionalSection modId="occultism">
  <RecipeFor id="summoner" />
</OptionalSection>

## Qué invoca

- **Almas**: cualquier criatura cuya alma esté en la red, por un alma, 200 AE y 10 AE más por cada punto de su vida máxima. No suelta
  botín ni experiencia, pero su alma se puede volver a recoger: solo una, sin importar las tarjetas del altar. Los slimes salen pequeños.
- **Rituales**: los de los pentáculos de las líneas Invocación y Resurrección de una [Cámara de rituales](ritual_chamber.md) de la misma
  red. Duran lo mismo que en el mundo, y cuestan tanta energía como en la cámara. El objeto que un ritual pide usar cerca
  tiene que estar en la red, y se devuelve.

Los rituales del Afrit y el Marid desatados los invocan como en el mundo: no están domados. Las criaturas de los rituales sí tienen botín.

## Su pantalla

Elige a la izquierda qué invocar, y a la derecha un número:
- **Invocar**: esa cantidad, hasta 64, uno tras otro. Un pulso de redstone repite lo último que se pidió.
- **Mantener**: invoca otra criatura cada vez que haya menos de las suyas que este número a menos de 16 bloques. Hasta 4.
- **Detener**: devuelve los ingredientes de la invocación en curso, y olvida todo lo demás. La energía se pierde.

Si falta algo, la petición se descarta y se muestra el motivo. Si falta energía, la espera.

Las terminales también pueden pedir invocaciones, como parte de la [fabricación automática](../ae2-mechanics/autocrafting.md) de la red, que entonces
fabrica los ingredientes que falten. Los rituales que invocan una criatura domada solo están en la pantalla del Invocador, porque necesitan saber de quién es.

Admite las tarjetas taumatúrgicas de la cámara: Celeridad lo hace 4 veces más rápido, y Epifanía, instantáneo.

Los [sellos de ascensión](ascension_seals.md) suben de 4 a 32 lo que puede mantener y poner en cola. Cada ritual necesita el sello de su espíritu; solo los de Foliot no necesitan ninguno.

## Ancla de invocación

Con el sello del Afrit, las criaturas pueden aparecer encima de un ancla. No necesita cable. Haz Shift + clic derecho en el Invocador con el
[designador de almas](mob_souls.md), y después en el ancla. Hazlo otra vez para dejar de usarla. Un Invocador puede tener 16 anclas en su
dimensión, y un botón de su pantalla elige entre ellas. El ancla tiene que estar cargada.

<OptionalSection modId="occultism">
  <RecipeFor id="summon_anchor" />
</OptionalSection>

## Emisor de almas

Un <ItemLink id="level_emitter" /> para almas, en forma de bloque. Da una señal de redstone mientras la red tenga al menos esa cantidad
de almas de una criatura, o menos. Pon en su ranura un alma, un huevo generador o una gema de alma llena, o haz clic derecho en él con uno de estos dos.
La tarjeta de memoria copia su configuración. Necesita un canal.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_emitter" />
</OptionalSection>

## Terminal de rituales

Muestra lo que hace cada Cámara de rituales e Invocador de la red, y puede detener los invocadores. Necesita un canal.

<OptionalSection modId="occultism">
  <RecipeFor id="ritual_terminal" />
</OptionalSection>
