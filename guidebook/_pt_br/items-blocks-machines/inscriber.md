---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Inscritor
  icon: inscriber
  position: 310
categories:
- machines
item_ids:
- ae2:inscriber
- ae2:inscriber_x8
- ae2:inscriber_x64
- ae2:advanced_inscriber
- ae2:advanced_inscriber_x8
- ae2:advanced_inscriber_x64
---

# O Inscritor

<BlockImage id="inscriber" scale="8" />

O inscritor é usado para gravar circuitos e [processadores](processors.md) usando [prensas](presses.md), e para triturar
vários itens em pó. Ele aceita tanto a energia do AE2 (AE) quanto a Fabric/Forge Energy (E/FE). Ele pode diferenciar os
lados, de modo que inserir itens por lados diferentes os coloca em espaços diferentes do seu inventário. Para facilitar
isso, ele pode ser girado com uma <ItemLink id="certus_quartz_wrench" />. Ele também pode ser configurado para enviar os
resultados das fabricações aos inventários adjacentes.

O tamanho do buffer de entrada pode ser ajustado. Por exemplo, se você quiser abastecer um grande conjunto de
inscritores a partir de um único inventário, convém usar um buffer pequeno para que os materiais sejam distribuídos
melhor entre os inscritores (em vez de o primeiro inscritor encher até 64 e os demais ficarem vazios).

As 4 prensas de circuito são usadas para fabricar [processadores](processors.md)

<Row>
  <ItemImage id="silicon_press" scale="4" />

  <ItemImage id="logic_processor_press" scale="4" />

  <ItemImage id="calculation_processor_press" scale="4" />

  <ItemImage id="engineering_processor_press" scale="4" />
</Row>

Já a prensa de nome pode ser usada para dar nome a blocos, como em uma bigorna, o que é útil para identificar coisas em
um <ItemLink id="pattern_access_terminal" />.

<ItemImage id="name_press" scale="4" />

## Confirgurações

* O inscritor pode ser configurado para diferenciar os lados (como explicado abaixo) ou para aceitar entradas em
  qualquer espaço por qualquer lado, com um filtro interno decidindo o que vai para onde. No modo sem diferenciação de
  lados, não é possível extrair itens dos espaços de cima e de baixo.
* O inscritor pode ser configurado para enviar itens aos inventários adjacentes.
* O tamanho do buffer de entrada pode ser ajustado: a opção grande é para um inscritor isolado que você alimenta
  manualmente, e a opção pequena serve para tornar mais viáveis as grandes montagens em paralelo.
* Cada prensa tem uma trava. A automação não pode retirar uma prensa travada. Nos inscritores normais elas começam destravadas, e nos
    avançados, travadas.

## A Interface e os Lados

No modo com diferenciação de lados, o inscritor filtra o que vai para onde de acordo com o lado por onde você insere ou
extrai.

![Interface do Inscritor](../assets/diagrams/inscriber_gui.png)
![Lados do Inscritor](../assets/diagrams/inscriber_sides.png)

A. **Entrada Superior** acessada pela face de cima do inscritor (é possível tanto colocar quanto retirar itens deste
espaço)

B. **Entrada Central** acessada pelas faces esquerda, direita, frontal e traseira do inscritor (só é possível colocar
itens neste espaço, não retirar)

C. **Entrada Inferior** acessada pela face de baixo do inscritor (é possível tanto colocar quanto retirar itens deste
espaço)

D **Saída** retirada pelas faces esquerda, direita, frontal e traseira do inscritor (só é possível retirar itens deste
espaço, não colocar)

## Automação Simples

Por exemplo, como os lados fazem diferença e dá para girar, você pode semiautomatizar os inscritores assim:

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/inscriber_hopper_automation.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Ou apenas ligue tubos de entrada e saída ao inscritor quando ele estiver no modo sem diferenciação de lados.

## Melhorias

O inscritor aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="speed_card" />

## Receita

<RecipeFor id="inscriber" />

# Inscritores maiores e avançados

<Row>
  <BlockImage id="inscriber_x8" scale="3" />

  <BlockImage id="inscriber_x64" scale="3" />

  <BlockImage id="advanced_inscriber" scale="3" />

  <BlockImage id="advanced_inscriber_x8" scale="3" />

  <BlockImage id="advanced_inscriber_x64" scale="3" />
</Row>

Há inscritores que fazem mais ao mesmo tempo e outros que trabalham mais rápido:

*   O <ItemLink id="inscriber_x8" /> e o <ItemLink id="inscriber_x64" /> fazem até 8 ou 64 operações da mesma receita ao mesmo tempo,
    com o tempo e a energia de uma. Todas precisam caber no espaço de saída.
*   O <ItemLink id="advanced_inscriber" /> trabalha mais rápido e aceita até 5 <ItemLink id="speed_card" />. O
    <ItemLink id="advanced_inscriber_x8" /> e o <ItemLink id="advanced_inscriber_x64" /> também fazem até 8 ou 64 operações ao mesmo tempo.

<RecipeFor id="inscriber_x8" />

<RecipeFor id="inscriber_x64" />

<RecipeFor id="advanced_inscriber" />

<RecipeFor id="advanced_inscriber_x8" />

<RecipeFor id="advanced_inscriber_x64" />
