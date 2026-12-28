---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Proveedores de patrones por niveles
  icon: dense_pattern_provider
  position: 211
categories:
- devices
item_ids:
- ae2:dense_pattern_provider
- ae2:hyperdense_pattern_provider
- ae2:quantum_pattern_provider
- ae2:interstellar_pattern_provider
- ae2:cable_dense_pattern_provider
- ae2:cable_hyperdense_pattern_provider
- ae2:cable_quantum_pattern_provider
- ae2:cable_interstellar_pattern_provider
- ae2:pattern_package
---

# Proveedores de patrones por niveles

<Row>
  <BlockImage id="dense_pattern_provider" scale="4" />
  <BlockImage id="hyperdense_pattern_provider" scale="4" />
  <BlockImage id="quantum_pattern_provider" scale="4" />
  <BlockImage id="interstellar_pattern_provider" scale="4" />
</Row>

| Proveedor    | Patrones |
| ------------ | -------- |
| Denso        | 1.000    |
| Hiperdenso   | 2.000    |
| Cuántico     | 3.000    |
| Interestelar | 4.000    |

Funcionan como el <ItemLink id="pattern_provider" /> (modo de bloqueo, prioridad, terminal de acceso a patrones, un canal) y
además son una <ItemLink id="interface" />: la pestaña **Interfaz** tiene 9 ranuras de configuración y admite la
<ItemLink id="fuzzy_card" /> y la <ItemLink id="crafting_card" />. Cada uno existe como bloque y como panel de cable.

## Pantalla

* La barra de desplazamiento recorre todas las ranuras y el rótulo cuenta las ocupadas.
* El buscador filtra por lo que producen o usan los patrones. Clic derecho para vaciarlo.
* Shift + clic en un patrón codificado lo manda a la primera ranura libre, aunque no se vea.

## Al romperlo y tarjetas de memoria

Con más de 36 patrones, salen agrupados en paquetes de patrones de hasta 64. Clic derecho en el paquete para sacarlos, o
Shift + clic dentro de un proveedor para cargarlos. La <ItemLink id="memory_card" /> copia los ajustes, y también los
patrones solo si hay 256 o menos.

<ItemImage id="pattern_package" scale="4" />

## Recetas

<RecipeFor id="dense_pattern_provider" />

<RecipeFor id="hyperdense_pattern_provider" />

<RecipeFor id="quantum_pattern_provider" />

<RecipeFor id="interstellar_pattern_provider" />
