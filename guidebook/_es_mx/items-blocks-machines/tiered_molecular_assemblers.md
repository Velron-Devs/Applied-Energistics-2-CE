---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Ensambladores moleculares por niveles
  icon: dense_molecular_assembler
  position: 311
categories:
- machines
item_ids:
- ae2:dense_molecular_assembler
- ae2:hyperdense_molecular_assembler
- ae2:quantum_molecular_assembler
- ae2:interstellar_molecular_assembler
---

# Ensambladores moleculares por niveles

<Row>
  <BlockImage id="dense_molecular_assembler" scale="4" />
  <BlockImage id="hyperdense_molecular_assembler" scale="4" />
  <BlockImage id="quantum_molecular_assembler" scale="4" />
  <BlockImage id="interstellar_molecular_assembler" scale="4" />
</Row>

Como el <ItemLink id="molecular_assembler" />, pero cada bloque hace muchos trabajos de fabricación a la vez.

| Ensamblador  | Trabajos a la vez |
| ------------ | ----------------- |
| Denso        | 10                |
| Hiperdenso   | 40                |
| Cuántico     | 70                |
| Interestelar | 200               |

Necesita energía de la red y un <ItemLink id="pattern_provider" /> (de cualquier tipo) al lado, que le envía el patrón y
los ingredientes. El resultado vuelve por el mismo lado. No se puede meter un patrón a mano.

Admite hasta 5 <ItemLink id="speed_card" />, con la misma velocidad y coste de energía por trabajo que el ensamblador
normal. La pantalla muestra un trabajo cada vez: se cambia con las flechas o la rueda del mouse (con Shift, de 10 en 10)
y el tercer botón salta al siguiente trabajo en curso. Al romperlo suelta los ingredientes y resultados que tenía.

## Recetas

Cada nivel se fabrica a partir del anterior; el denso, del ensamblador normal.

<RecipeFor id="dense_molecular_assembler" />

<RecipeFor id="hyperdense_molecular_assembler" />

<RecipeFor id="quantum_molecular_assembler" />

<RecipeFor id="interstellar_molecular_assembler" />
