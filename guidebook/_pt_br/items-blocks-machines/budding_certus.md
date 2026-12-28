---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Drusa de Quartzo Certus
  icon: flawless_budding_quartz
  position: 010
categories:
- misc ingredients blocks
item_ids:
- ae2:flawless_budding_quartz
- ae2:flawed_budding_quartz
- ae2:chipped_budding_quartz
- ae2:damaged_budding_quartz
- ae2:small_quartz_bud
- ae2:medium_quartz_bud
- ae2:large_quartz_bud
- ae2:quartz_cluster
---

# Drusa de Quartzo Certus

(veja também [Crescimento de Certus](../ae2-mechanics/certus-growth.md))

<GameScene zoom="4" background="transparent">
  <ImportStructure src="../assets/assemblies/budding_blocks.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Brotos de quartzo certus nascem das drusas de certus, de forma parecida com a ametista. Elas são encontradas em
[meteoritos](../ae2-mechanics/meteorites.md). Existem 4 níveis de drusas de certus: Infalível, Imperfeita, Barata e
Danificada. Elas podem ser identificadas mais facilmente com um mod como HWYLA, Jade, The One Probe, etc. (ou a tela F3)

No caso das drusas de certus imperfeitas, baratas e danificadas, toda vez que um broto cresce mais um estágio, a drusa
tem uma chance de cair um nível, até virar um <ItemLink id="quartz_block" /> comum.

As drusas de certus infalíveis não se degradam com o crescimento dos brotos e funcionam como uma fonte infinita.

Se quebradas com uma picareta comum, as drusas de certus caem 1 nível. Se forem quebradas com uma picareta encantada com
Toque Suave, elas não se degradam, a menos que fossem infalíveis. **Isso significa que as drusas de quartzo certus
infalíveis não podem ser coletadas e movidas com uma picareta**. Em vez disso, o [Armazenamento
Espacial](../ae2-mechanics/spatial-io.md) pode ser usado para recortar e colar as drusas infalíveis por aí.

## Receitas

Drusas de certus imperfeitas, baratas e danificadas podem ser fabricadas jogando o nível anterior de drusa (ou um
<ItemLink id="quartz_block" />) na água com um ou mais <ItemLink id="charged_certus_quartz_crystal" />.

A drusa de certus infalível pode ser encontrada no mundo ou fabricada a partir de uma drusa de certus imperfeita com uma
estrela do Nether.

<Row>
  <RecipeFor id="damaged_budding_quartz" />

  <RecipeFor id="chipped_budding_quartz" />

  <RecipeFor id="flawed_budding_quartz" />
</Row>

<RecipeFor id="flawless_budding_quartz" />
