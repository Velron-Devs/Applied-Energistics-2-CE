---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Condensador de Matéria
  icon: condenser
  position: 310
categories:
- machines
item_ids:
- ae2:condenser
---

# O Condensador de Matéria

<BlockImage id="condenser" scale="8" />

O condensador de matéria pode ser usado como lixeira ou para criar unidades de <ItemLink id="matter_ball" /> e
[singularidades](singularities.md). Ele aceita qualquer item, fluido etc. que uma célula de armazenamento possa guardar.

## Configurações/Receitas

*   No modo lixeira, o condensador de matéria simplesmente destrói tudo o que entra nele
*   No modo bola de matéria, o condensador faz unidades de <ItemLink id="matter_ball" /> com tudo o que você colocar
    nele. Esse modo exige que você coloque um componente de armazenamento no espaço de cima do condensador. Cada bola de
    matéria exige 256 itens ou baldes, então um <ItemLink id="cell_component_1k" /> (que fornece 8192 bits de
    capacidade) é mais que suficiente.
*   No modo singularidade de matéria, o condensador faz [singularidades](singularities.md) com tudo o que você colocar
    nele. Esse modo exige que você coloque um componente de armazenamento no espaço de cima do condensador. Cada
    singularidade exige 256.000 itens ou baldes, então um <ItemLink id="cell_component_64k" /> (que fornece 524.288 bits
    de capacidade) é mais que suficiente.

Note que, nos dois últimos modos, em que algum recurso é produzido, o Condensador de Matéria *pode* entupir e não
aceitará mais nada se os buffers de energia e de item de saída estiverem completamente cheios.

## Receita

<RecipeFor id="condenser" />
