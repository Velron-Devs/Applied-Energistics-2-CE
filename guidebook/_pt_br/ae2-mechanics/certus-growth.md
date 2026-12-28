---
navigation:
  parent: ae2-mechanics/ae2-mechanics-index.md
  title: Crescimento do Certus
  icon: quartz_cluster
---

# Crescimento do Certus

## Basicamente um copiar e colar da página de primeiros passos

<GameScene zoom="6" background="transparent">
<ImportStructure src="../assets/assemblies/budding_certus_1.snbt" />
</GameScene>

Os brotos de quartzo certus nascem das [drusas de quartzo certus](../items-blocks-machines/budding_certus.md), como na
ametista. Se você quebrar um broto que não terminou de crescer, ele solta um <ItemLink id="certus_quartz_dust" />, e a
Fortuna não altera essa quantidade. Se você quebrar um agregado totalmente crescido, ele solta quatro unidades de
<ItemLink id="certus_quartz_crystal" />, e a Fortuna aumenta essa quantidade.

Há 4 níveis de drusa de quartzo certus: Infalível, Imperfeita, Barata e Danificada, e no começo você as encontra em
[meteoritos](../ae2-mechanics/meteorites.md).

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_blocks.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Cada vez que um broto avança mais um estágio, a drusa tem uma chance de se degradar em um nível, até virar um bloco de
quartzo certus comum. Elas podem ser reparadas (e novas drusas criadas) jogando a drusa (ou um bloco de quartzo certus)
na água com uma ou mais unidades de <ItemLink id="charged_certus_quartz_crystal" />.

<RecipeFor id="damaged_budding_quartz" />

As drusas de quartzo certus infalíveis não se degradam e geram certus infinitamente. No entanto, eles não podem ser
fabricados nem movidos com uma picareta, mesmo com Toque Suave. (mas elas *podem* ser movidas com o [armazenamento
espacial](../ae2-mechanics/spatial-io.md))

Sozinhos, os brotos de quartzo certus crescem muito devagar. Felizmente, o <ItemLink id="growth_accelerator" /> acelera
enormemente esse processo quando colocado ao lado da drusa. Sua primeira prioridade deve ser construir alguns deles.

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_certus_2.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Interações complexas fazem com que cada lado coberto de uma drusa reduza a taxa de crescimento total dela, o que acaba
superando o efeito de adicionar mais aceleradores. Testes empíricos mostram o seguinte:

![Itens/min para proporções](../assets/diagrams/certus_farm_speed_chart_1.png)

![montagens comuns](../assets/diagrams/certus_farm_speed_chart_2.png)

Se você não tiver quartzo suficiente para fazer também um <ItemLink id="energy_acceptor" /> ou uma
<ItemLink id="vibration_chamber" />, pode fazer uma <ItemLink id="crank" /> e prendê-la na ponta do seu acelerador.

A coleta automática do certus é [descrita aqui](../example-setups/simple-certus-farm.md).