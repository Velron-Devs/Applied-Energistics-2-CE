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

# Proveedor de patrones dracónico

Con Draconic Evolution instalado, el <ItemLink id="draconic_pattern_provider" /> hace recetas de fusión con la fabricación automática.
Existe como bloque y como panel para cables, y cada uno se convierte en el otro en la cuadrícula de fabricación. El bloque se hace por
fusión, con inyectores de draconio.

## Montaje

1. Monta un núcleo de fusión con suficientes inyectores, con energía y del nivel que pidan las recetas.
2. Coloca el proveedor pegado al núcleo, o a un máximo de 8 bloques en cada dirección. El núcleo que toca el proveedor va primero.
3. Pon un <ItemLink id="import_bus" /> en el núcleo, o devuelve el resultado a la red de otra forma. El proveedor no lo hace.
4. Codifica cada receta como un [patrón](patterns.md) de procesamiento. El catalizador, en su cantidad completa, y todos los
   ingredientes son las entradas.

## Cómo funciona

El proveedor espera a que el núcleo y todos sus inyectores estén vacíos. Entonces pone el catalizador en el núcleo y un objeto en cada
inyector, y empieza la fusión. Si ninguna receta de fusión puede empezar con esos objetos, se quedan en la red.

## Límites

* Un ingrediente que la receta no consume se queda en su inyector. Sácalo antes de la siguiente fusión.
* Algunas recetas pasan datos al resultado, como las mejoras de equipo cargado o modular. El resultado puede entonces no coincidir con el
  del patrón, y el trabajo de fabricación no termina.
* No compartas inyectores entre dos núcleos.
