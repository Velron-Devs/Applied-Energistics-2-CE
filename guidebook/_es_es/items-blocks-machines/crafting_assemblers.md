---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ensambladores de otros mods
  icon: molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:assembler_sculk_table
- ae2:assembler_nether_table
- ae2:assembler_end_table
- ae2:assembler_extreme_table
- ae2:assembler_neutron_compressor
- ae2:assembler_basic_table
- ae2:assembler_advanced_table
- ae2:assembler_elite_table
- ae2:assembler_ultimate_table
- ae2:assembler_ender_crafter
- ae2:assembler_flux_crafter
- ae2:assembler_quantum_compressor
- ae2:assembler_combination_crafter
---

# Ensambladores de otros mods

Con Re:Avaritia o Extended Crafting instalados, sus mesas y compresores tienen una versión de ensamblador molecular que
ocupa un solo bloque y autofabrica con patrones. En Fabric solo están los de
Extended Crafting, con su port no oficial.

| Re:Avaritia | Extended Crafting |
| --- | --- |
| Mesas de sculk, del Nether, del End y extrema | Mesas básica, avanzada, élite y definitiva |
| Compresor de neutrones | Fabricador de Ender y fabricador de flujo |
| | Compresor cuántico y núcleo de combinación |

Cada uno se hace con el bloque original, un <ItemLink id="molecular_assembler" />, un <ItemLink id="formation_core" />
y un <ItemLink id="annihilation_core" />.

## Uso

1. Pon un <ItemLink id="pattern_provider" /> pegado al ensamblador y conecta ambos a la red.
2. Codifica un **patrón de procesamiento** con todos los ingredientes (en cualquier orden) y el resultado. La máquina
   comprueba que la receta exista; si no, no acepta el trabajo.
3. Pide la fabricación desde una terminal.

Las cantidades deben ser exactamente las de una fabricación. En los compresores, pon en el patrón todo el material. El botón
"+" del visor de recetas en la terminal de codificación de patrones ya lo hace así y deja fuera el catalizador.

Hace un trabajo cada vez. Las recetas que gastan energía la toman de la red (2 FE son 1 AE). El fabricador de Ender no
necesita alternadores y el núcleo de combinación no necesita pedestales.

**Compresor cuántico:** pon el catalizador en su ranura de arriba. No se gasta y no forma parte del patrón.

Al romper el bloque se suelta lo que tuviera dentro.

## Mejoras

Estos ensambladores admiten las siguientes [mejoras](upgrade_cards.md):

*   <ItemLink id="speed_card" />
