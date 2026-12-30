---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Montadores para Outros Mods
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

# Montadores para Outros Mods

Com Re:Avaritia ou Extended Crafting instalados, suas mesas e compressores ganham uma versão de montador molecular que
ocupa um só bloco e fabrica automaticamente com padrões. No Fabric, só existem os de Extended
Crafting, com o port não oficial dele.

| Re:Avaritia | Extended Crafting |
| --- | --- |
| Mesas de sculk, do Nether, do End e extrema | Mesas básica, avançada, de elite e suprema |
| Compressor de nêutrons | Fabricador de Ender e fabricador de fluxo |
| | Compressor quântico e núcleo de combinação |

Cada um é feito com o bloco original, um <ItemLink id="molecular_assembler" />, um <ItemLink id="formation_core" />
e um <ItemLink id="annihilation_core" />.

## Uso

1. Coloque um <ItemLink id="pattern_provider" /> ao lado do montador e conecte os dois à rede.
2. Codifique um **padrão de processamento** com todos os ingredientes (em qualquer ordem) e o resultado. A máquina
   verifica se a receita existe; se não existir, ela não aceita o trabalho.
3. Peça a fabricação em um terminal.

As quantidades devem ser exatamente as de uma fabricação. Nos compressores, coloque no padrão todo o material. O botão
"+" do visualizador de receitas no terminal de codificação de padrões já faz isso e deixa o catalisador de fora.

Ele faz um trabalho por vez. As receitas que gastam energia a tiram da rede (2 FE são 1 AE). O fabricador de Ender não
precisa de alternadores e o núcleo de combinação não precisa de pedestais.

**Compressor quântico:** coloque o catalisador no espaço de cima. Ele não é gasto e não faz parte do padrão.

Ao quebrar o bloco, ele solta o que tinha dentro.

## Melhorias

Estes montadores aceitam as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="speed_card" />
