---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas espirituales
  icon: spirit_mill
  position: 418
categories:
- tools
item_ids:
- ae2:spirit_mill
- ae2:spirit_furnace
- ae2:spirit_crystallizer
- ae2:spirit_trader
- ae2:lamp_warden
---

# Máquinas espirituales

Estas máquinas llevan dentro un espíritu de Occultism, que hace su trabajo para la red: 15 veces más rápido que en el mundo, y con 8 veces
más objetos a la vez. Necesitan un canal, y 5 AE por objeto.

- **Molino espiritual**: la trituración de Occultism.
- **Horno espiritual**: todo lo que se funde, se ahúma o se cocina en un horno, un alto horno, un ahumador o una fogata.
- **Cristalizador espiritual**: convierte los polvos otra vez en cristales y piedras.
- **Comerciante espiritual**: los intercambios de Occultism. Necesita un espíritu invocado como comerciante, y hace los intercambios de ese.

<OptionalSection modId="occultism">
  <RecipeFor id="spirit_mill" />

  <RecipeFor id="spirit_furnace" />

  <RecipeFor id="spirit_crystallizer" />

  <RecipeFor id="spirit_trader" />
</OptionalSection>

## El espíritu

Haz clic derecho con una máquina vacía en un Foliot, Djinni, Afrit o Marid domado por ti para atraparlo. Suelta lo que lleve encima. Un espíritu
más fuerte es más rápido y saca más de los mismos objetos, como en la configuración de Occultism, y algunas recetas necesitan uno.

La máquina conserva su espíritu al romperla. Haz Shift + clic derecho en la máquina colocada para liberarlo.

## Objetos

Las nueve ranuras de arriba son lo que toma de la red por sí sola. Si están vacías, solo procesa lo que metan las tolvas y tuberías, o
las máquinas de al lado. Un botón elige adónde va lo que hace:
- **Máquinas, luego red**: primero a las máquinas espirituales que la tocan y lo pueden usar, y el resto a la red. Un objeto nunca vuelve a un
  tipo de máquina por el que ya pasó, así que un molino y un cristalizador no se lo pasan para siempre.
- **Solo a la red**.
- **Se queda aquí**: para que lo saquen las tolvas y tuberías.

Admite una de cada [tarjeta taumatúrgica](ritual_chamber.md): Celeridad la hace 4 veces más rápida, y Epifanía, 8 veces. Si no necesita más de un
tick por operación, hace 16 por tick. La tarjeta de memoria copia su configuración.

## Guardián de lámparas

Cuida las lámparas mineras de las minas dimensionales que toca, con las de la red. Necesita un canal.

- Pone una lámpara en las minas que no tienen.
- Saca las lámparas con un 90 % de desgaste, antes de que se rompan, las devuelve a la red y pone otra.
- Pide otra vez la misma lámpara cuando ya no quedan en la red. Con una [Cámara de rituales](ritual_chamber.md) de Afrit o Marid en la red, eso
  repara la gastada, que conserva su nombre y sus encantamientos.

Conserva el tipo de lámpara de cada mina. Con los [sellos de ascensión](ascension_seals.md) hace más: el del Djinni le permite usar la mejor lámpara de la red, y
cambiar la actual cuando hay una mejor; el del Afrit, pedir lámparas; y el del Marid guarda el doble de repuestos.

<OptionalSection modId="occultism">
  <RecipeFor id="lamp_warden" />
</OptionalSection>
