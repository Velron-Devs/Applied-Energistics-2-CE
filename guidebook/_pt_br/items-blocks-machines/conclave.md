---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Conclave
  icon: conclave_throne
  position: 420
categories:
- tools
item_ids:
- ae2:conclave_throne
- ae2:conclave_stone
- ae2:conclave_pillar
- ae2:sigil_paimon
- ae2:sigil_belial
- ae2:sigil_zagan
- ae2:sigil_bune
- ae2:sigil_glasya_labolas
- ae2:sigil_marbas
---

# Conclave

O Conclave chama um demônio da Goetia, que serve a toda a rede em troca de um sacrifício e de um tributo regular de
[almas de criaturas](mob_souls.md).

## O altar

O <ItemLink id="conclave_throne" /> fica no centro, conectado à rede por um lado ou por cima. Ele precisa de energia, mas de nenhum canal. O piso fica um bloco abaixo,
feito de <ItemLink id="conclave_stone" />, e as colunas são de <ItemLink id="conclave_pillar" /> com uma vela de qualquer cor em cima:
- **Duques e presidentes**: um piso de 5x5, e uma coluna de 2 pilares em cada canto.
- **Reis**: um piso de 7x7, e colunas de 3 pilares em cada canto e no meio de cada lado.

<OptionalSection modId="occultism">
  <RecipeFor id="conclave_stone" />

  <RecipeFor id="conclave_pillar" />

  <RecipeFor id="conclave_throne" />
</OptionalSection>

## O pacto

Clique no trono com o botão direito segurando um sigilo para escolher o demônio. Sua tela mostra o sacrifício que precisa estar na rede, e o que falta.

A cada minuto, o demônio toma 8 almas, ou 32 se for um rei. Cada vez ele escolhe uma criatura, que aparece na tela. Se a rede
não tiver essas almas, ele toma o dobro das outras criaturas de que gosta. Se também não houver o bastante, ele vai embora. Ele também vai embora se
o altar for quebrado ou o sigilo for tirado. Para chamá-lo de novo é preciso todo o sacrifício.

Uma rede pode ter ao mesmo tempo um rei e dois duques ou presidentes, e cada demônio só uma vez. O pacto espera enquanto a rede não tem energia.

| Demônio | O que faz |
|---|---|
| <ItemLink id="sigil_paimon" /> | Rei. Qualquer receita da bancada pode ser pedida sem padrão. Os seus padrões vêm primeiro. Se uma receita aceita vários tipos de um item, o que falta só é fabricado do primeiro, como as tábuas de carvalho |
| <ItemLink id="sigil_belial" /> | Rei. A rede tem canais infinitos |
| <ItemLink id="sigil_zagan" /> | Rei. Os minérios brutos e os blocos de minério que entram na rede são fundidos e rendem o dobro |
| <ItemLink id="sigil_bune" /> | Duque. Um cofre para qualquer quantidade de qualquer coisa, sem células. Só pode ser usado enquanto o demônio está lá. O trono o guarda, mesmo ao ser quebrado |
| <ItemLink id="sigil_glasya_labolas" /> | Presidente. Os Altares de Almas alcançam 4 blocos a mais, dão o dobro de almas e não gastam energia |
| <ItemLink id="sigil_marbas" /> | Presidente. As máquinas ao lado dos provedores de padrões trabalham duas vezes mais rápido. Não as da tag de blocos `ae2:marbas_ignores`, como os geradores de monstros |

<OptionalSection modId="occultism">
  <RecipeFor id="sigil_paimon" />

  <RecipeFor id="sigil_belial" />

  <RecipeFor id="sigil_zagan" />

  <RecipeFor id="sigil_bune" />

  <RecipeFor id="sigil_glasya_labolas" />

  <RecipeFor id="sigil_marbas" />
</OptionalSection>
