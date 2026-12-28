---
navigation:
  parent: example-setups/example-setups-index.md
  title: Fabricação Recursiva
  icon: minecraft:netherite_upgrade_smithing_template
---

# Uma Montagem de Fabricação Recursiva

Como dito em [fabricação automática](../ae2-mechanics/autocrafting.md), o algoritmo de planejamento da fabricação
automática não consegue lidar com receitas em que o resultado principal é um dos ingredientes. Por exemplo, ele não
consegue lidar com a duplicação do item <ItemLink id="minecraft:netherite_upgrade_smithing_template" />.

Uma solução é aproveitar a capacidade do <ItemLink id="level_emitter" /> de fingir ser um
[padrão](../items-blocks-machines/patterns.md).

Isso será usado para ligar uma pequena montagem que executa a fabricação constantemente. Neste caso, vamos ver uma
montagem para duplicar o item <ItemLink id="minecraft:netherite_upgrade_smithing_template" />.

<RecipeFor id="minecraft:netherite_upgrade_smithing_template" />

***

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/recursive_recipe_setup.snbt" />

  <BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1) Interface: configurada para estocar os ingredientes adicionais necessários: diamante e netherrack.
        <Row><ItemImage id="minecraft:diamond" scale="2" /> <ItemImage id="minecraft:netherrack" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.3 1 0.3" max="2.7 1.3 0.7">
        (2) Emissor de Nível: Configurado com "molde de ferraria de netherita", definido como "Emite sinal de Redstone
        para fabricar um item".
        <Row><ItemImage id="minecraft:netherite_upgrade_smithing_template" scale="2" /> <ItemImage id="crafting_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2 0 0" max="2.3 1 1">
        (3) Ponto de Importação #1: Filtrado para os itens que a Interface está estocando. Tem um Cartão de Redstone.
        Modo de redstone definido como "Ativo com sinal".
        <Row>
        <ItemImage id="minecraft:diamond" scale="2" />
        <ItemImage id="minecraft:netherrack" scale="2" />
        <ItemImage id="redstone_card" scale="2" />
        </Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 1" max="4 1.3 2">
        (4) Ponto de Armazenamento #1: Com prioridade maior que a do outro ponto de armazenamento. MUITO IMPORTANTE.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 0 1" max="4 1 2">
        (5) Montador Molecular: Contém o padrão para duplicar um molde de ferraria.

        ![Padrão](../assets/diagrams/smithing_template_pattern_small.png)

        Ele também já tem um molde de ferraria inserido manualmente quando você monta isso pela primeira vez.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="2.7 0 1" max="3 1 2">
        (6) Ponto de Importação #2: Na configuração padrão.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 1" max="2 1 1.3">
        (7) Ponto de Armazenamento #2: Filtrado para "molde de ferraria de netherita". Com prioridade menor que a do
        outro ponto de armazenamento.
        <ItemImage id="minecraft:netherite_upgrade_smithing_template" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="0 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="15" pitch="30" />
</GameScene>

## Configurações

* A <ItemLink id="interface" /> (1) está configurada para estocar os ingredientes adicionais necessários: diamante e
  netherrack.
* O <ItemLink id="level_emitter" /> (2) está configurado com "molde de ferraria de netherita" e definido como "Emite
  sinal de Redstone para fabricar um item".
* O primeiro <ItemLink id="import_bus" /> (3) é filtrado para os itens que a Interface está estocando. Ele tem um Cartão
  de Redstone. O modo de redstone está definido como "Ativo com sinal".
* O primeiro <ItemLink id="storage_bus" /> (4) tem
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) *maior* que a do segundo ponto de
  armazenamento.
* O <ItemLink id="molecular_assembler" /> (5) tem o padrão para duplicar o molde de ferraria e um molde de ferraria já
  inserido manualmente.

  ![Padrão](../assets/diagrams/smithing_template_pattern.png)

* O segundo <ItemLink id="import_bus" /> (6) está na configuração padrão.
* O segundo <ItemLink id="storage_bus" /> (7) é filtrado para "molde de ferraria de netherita". Ele tem
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) *menor* que a do primeiro ponto de
  armazenamento.

## Como funciona

1. O <ItemLink id="level_emitter" /> finge ser um [padrão](../items-blocks-machines/patterns.md) por causa do
   <ItemLink id="crafting_card" /> inserido e por estar definido como "Emite sinal de Redstone para fabricar um item".
   Assim, "molde de ferraria de netherita" aparece nos [terminais](../items-blocks-machines/terminals.md) como algo que
   pode ser [fabricado automaticamente](../ae2-mechanics/autocrafting.md).
2. Ao receber uma requisição para fabricar esse item, seja de um jogador ou do próprio sistema, o emissor de nível liga.
3. O primeiro <ItemLink id="import_bus" /> é ativado pelo emissor de nível e retira os ingredientes estocados na
   <ItemLink id="interface" />.
4. O único <ItemLink id="storage_bus" /> da rede capaz de armazenar esses ingredientes é o que está no montador.
5. O <ItemLink id="molecular_assembler" /> recebe os ingredientes (já com 1 padrão de ferraria dentro) e executa a
   fabricação, produzindo 2 padrões de ferraria.
6. O segundo <ItemLink id="import_bus" /> extrai 1 padrão de ferraria.
7. O primeiro ponto de armazenamento tem prioridade maior, então aquele padrão de ferraria volta para o montador.
8. O segundo <ItemLink id="import_bus" /> extrai 1 padrão de ferraria.
9. O montador não pode receber outro padrão de ferraria, então o segundo padrão de ferraria vai para o ponto de
   armazenamento de prioridade menor, que o coloca na interface.
10. A <ItemLink id="interface" />, como não está configurada para estocar padrões de ferraria, coloca esse padrão na
    rede.