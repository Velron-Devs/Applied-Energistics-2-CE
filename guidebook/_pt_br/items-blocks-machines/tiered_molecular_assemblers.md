---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Montadores Moleculares por Níveis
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

# Montadores Moleculares por Níveis

<Row>
  <BlockImage id="dense_molecular_assembler" scale="4" />
  <BlockImage id="hyperdense_molecular_assembler" scale="4" />
  <BlockImage id="quantum_molecular_assembler" scale="4" />
  <BlockImage id="interstellar_molecular_assembler" scale="4" />
</Row>

Como o <ItemLink id="molecular_assembler" />, mas cada bloco faz muitos trabalhos de fabricação ao mesmo tempo.

| Montador | Trabalhos ao mesmo tempo |
| ------------ | ------------ |
| Denso        | 10           |
| Hiperdenso   | 40           |
| Quântico     | 70           |
| Interestelar | 200          |

Precisa de energia da rede e de um <ItemLink id="pattern_provider" /> (de qualquer tipo) ao lado, que envia o padrão e os
ingredientes. O resultado volta pelo mesmo lado. Não é possível inserir um padrão à mão.

Aceita até 5 <ItemLink id="speed_card" />, com a mesma velocidade e o mesmo custo de energia por trabalho que o montador
normal. A tela mostra um trabalho por vez: troque com as setas ou com a roda do mouse (de 10 em 10 com Shift), e use o
terceiro botão para ir ao próximo trabalho em andamento. Ao ser quebrado, ele solta os ingredientes e resultados que tinha.

## Receitas

Cada nível é fabricado a partir do anterior; o Dense, do montador normal.

<RecipeFor id="dense_molecular_assembler" />

<RecipeFor id="hyperdense_molecular_assembler" />

<RecipeFor id="quantum_molecular_assembler" />

<RecipeFor id="interstellar_molecular_assembler" />
