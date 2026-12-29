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

## Receitas Personalizadas

Pacotes de dados podem adicionar outros produtos. O botão ao lado da saída alterna entre eles, e o botão `>` mostra a lista
completa. Uma receita fica em `data/<namespace>/recipe/<nome>.json`:

```json
{
  "type": "ae2:condenser",
  "result": {
    "id": "minecraft:nether_star",
    "count": 1
  },
  "required_power": 131072,
  "catalyst": [
    { "item": "minecraft:diamond" },
    { "tag": "c:storage_blocks/gold" }
  ]
}
```

*   `result`: o item que ela faz, com a quantidade e, se necessário, os componentes.
*   `required_power`: quanta matéria um resultado custa, contada em itens ou baldes.
*   `catalyst` (opcional): itens ou tags. Um deles precisa estar no espaço de cima, e não é gasto. Sem ele, é preciso um
    componente de armazenamento em que caiba `required_power`, como nas bolas de matéria.

A mesma receita com KubeJS, que só existe para NeoForge:

```js
ServerEvents.recipes(event => {
  event.recipes.ae2.condenser("minecraft:nether_star", 131072, ["minecraft:diamond"])
})
```

As bolas de matéria e as singularidades são as receitas `ae2:condenser/matter_ball` e `ae2:condenser/singularity`, então
pacotes de dados também podem alterá-las ou removê-las. Elas não têm `required_power` e usam os valores da configuração do
AE2. Se a receita escolhida for removida, o condensador não aceita nada até você escolher outro produto.

Todas as receitas também funcionam nos [condensadores Mk1 a Mk8](tiered_condensers.md).

## Receita

<RecipeFor id="condenser" />
