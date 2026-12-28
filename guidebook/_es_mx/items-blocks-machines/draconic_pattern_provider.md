---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Proveedor de patrones dracónico
  icon: pattern_provider
  position: 212
categories:
- devices
item_ids:
- ae2:draconic_pattern_provider
- ae2:cable_draconic_pattern_provider
---

# El proveedor de patrones ME dracónico

Con Draconic Evolution instalado, este proveedor de patrones autofabrica las recetas de fusión. Viene como bloque y como
panel para cables, y cada uno se convierte en el otro en una mesa de trabajo. El bloque se fabrica por fusión, a partir
de un <ItemLink id="pattern_provider" />, dos <ItemLink id="formation_core" />, dos <ItemLink id="annihilation_core" />
y dos lingotes de draconio, en inyectores de nivel dracónico (draconium).

## Montaje

1. Monta la fabricación por fusión: un núcleo de fusión con suficientes inyectores, con energía y del nivel que pidan las
   recetas.
2. Pon el proveedor pegado al núcleo o a un máximo de 8 bloques en cada dirección. Un núcleo que toque el proveedor
   siempre tiene preferencia sobre uno más lejano.
3. Pon un <ItemLink id="import_bus" /> en el núcleo, o usa cualquier otra forma de devolver el resultado a la red. El
   proveedor no lo extrae por sí mismo.
4. Codifica cada receta como un [patrón](patterns.md) de procesado: el catalizador, con su cantidad completa, y todos los
   ingredientes como entradas, y el resultado como salida.

## Cómo funciona

El proveedor solo acepta un patrón cuando el núcleo está parado, sus ranuras de catalizador y de salida están vacías y
todos sus inyectores también. Entonces pone el catalizador en el núcleo y un objeto en cada inyector, y empieza la
fusión. Si ninguna receta de fusión puede empezar con esos objetos, no se mueve nada y se quedan en la CPU de fabricación.

## Límites

* Un ingrediente que la receta no consume se queda en su inyector, y hay que sacarlo antes de la siguiente fusión.
* Las recetas que traspasan datos al resultado, como las mejoras de equipo cargado o modular, dan un objeto que puede no
  coincidir con el del patrón, así que el trabajo de fabricación nunca lo ve llegar.
* No compartas inyectores entre dos núcleos de fusión.
