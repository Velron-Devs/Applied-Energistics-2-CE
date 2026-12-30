---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Cónclave
  icon: conclave_throne
  position: 420
categories:
- tools
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_zagan
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
---

# Cónclave

El Cónclave llama a un demonio de la Goetia, que sirve a toda la red a cambio de un sacrificio y de un tributo regular de
[almas de criaturas](mob_souls.md).

## El altar

El <ItemLink id="conclave_throne" /> va en el centro, conectado a la red por un lado o por arriba. Necesita energía, pero ningún canal. El suelo va un bloque más abajo,
hecho de <ItemLink id="conclave_stone" />, y las columnas son de <ItemLink id="conclave_pillar" /> con una vela de cualquier color encima:
- **Duques y presidentes**: un suelo de 5x5, y una columna de 2 pilares en cada esquina.
- **Reyes**: un suelo de 7x7, y columnas de 3 pilares en cada esquina y en el centro de cada lado.

<OptionalSection modId="occultism">
  <RecipeFor id="conclave_stone" />

  <RecipeFor id="conclave_pillar" />

  <RecipeFor id="conclave_throne" />
</OptionalSection>

## El pacto

Haz clic derecho en el trono con un sigilo para elegir al demonio. Su pantalla muestra el sacrificio que tiene que estar en la red, y lo que falta.

Cada minuto, el demonio toma 8 almas, o 32 si es un rey. Cada vez elige una criatura, que se ve en la pantalla. Si la red
no tiene esas almas, toma el doble de las otras criaturas que le gustan. Si tampoco hay suficientes, se va. También se va si
se rompe el altar o se toma el sigilo. Para volver a llamarlo hace falta todo el sacrificio.

Una red puede tener a la vez un rey y dos duques o presidentes, y a cada demonio una sola vez. El pacto espera mientras la red no tiene energía.

| Demonio | Qué hace |
|---|---|
| <ItemLink id="sigil_paimon" /> | Rey. Se puede pedir cualquier receta de la mesa de trabajo sin patrón. Tus patrones van primero. Si una receta admite varios tipos de un objeto, lo que falta solo se fabrica del primero, como los tablones de roble |
| <ItemLink id="sigil_belial" /> | Rey. La red tiene canales infinitos |
| <ItemLink id="sigil_zagan" /> | Rey. Los minerales y las menas que entran en la red se funden y dan el doble |
| <ItemLink id="sigil_bune" /> | Duque. Una bóveda para cualquier cantidad de cualquier cosa, sin celdas. Solo se puede usar mientras el demonio está ahí. El trono la guarda, incluso al romperlo |
| <ItemLink id="sigil_glasya_labolas" /> | Presidente. Los Altares de almas llegan 4 bloques más lejos, dan el doble de almas y no gastan energía |
| <ItemLink id="sigil_marbas" /> | Presidente. Las máquinas junto a los proveedores de patrones trabajan el doble de rápido. No las de la etiqueta de bloques `ae2:marbas_ignores`, como los generadores de monstruos |

<OptionalSection modId="occultism">
  <RecipeFor id="sigil_paimon" />

  <RecipeFor id="sigil_belial" />

  <RecipeFor id="sigil_zagan" />

  <RecipeFor id="sigil_bune" />

  <RecipeFor id="sigil_glasya_labolas" />

  <RecipeFor id="sigil_marbas" />
</OptionalSection>
