---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Câmara de Vibração
  icon: vibration_chamber
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:vibration_chamber
---

# A Câmara de Vibração

<BlockImage id="vibration_chamber" p:active="true" scale="8" />

Embora o principal método previsto para fornecer [energia](../ae2-mechanics/energy.md) à sua rede seja um
<ItemLink id="energy_acceptor" />, a câmara de vibração pode gerar diretamente quantidades pequenas a médias de AE.

Por padrão (sem [melhorias](upgrade_cards.md) e com as configurações padrão), ela gera 40 AE/t.

Quando o armazenamento de [energia](../ae2-mechanics/energy.md) da rede está cheio, a câmara de vibração reduz o ritmo
para poupar combustível, mas não consegue desligar por completo.

## Confirgurações

*   A câmara de vibração dá acesso à configuração global para ver a energia em AE ou E/FE.

## Melhorias

A câmara de vibração aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="energy_card" /> aumenta a eficiência da câmara em +50%, até o máximo de +150%, ou 250% da eficiência
    base.
*   <ItemLink id="speed_card" /> aumenta a taxa de queima da câmara em +50%, até o máximo de +150%, ou 250% da produção
    de energia base.

## Config.

As propriedades da câmara de vibração podem ser editadas no arquivo common.json da pasta ae2, que fica dentro de config,
na pasta .minecraft\
do jogo.

*   `baseEnergyPerFuelTick` define a eficiência base, sem melhorias, da câmara de vibração.
*   `minEnergyPerGameTick` define a menor geração de energia possível (a câmara sempre gasta um pouco de combustível,
    mesmo que a rede não precise de energia).
*   `maxEnergyPerGameTick` define a produção máxima (e a velocidade) da câmara de vibração sem melhorias.

## Receita

<RecipeFor id="vibration_chamber" />
