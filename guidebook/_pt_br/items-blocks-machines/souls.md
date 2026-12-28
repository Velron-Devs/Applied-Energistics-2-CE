---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Almas
  icon: soul_storage_cell_1k
  position: 413
categories:
- tools
item_ids:
- ae2:soul_collector
- ae2:soul_broadcast
- ae2:broadcast_connect_tool
- ae2:range_card
- ae2:soul_card
- ae2:ender_star
---

# Almas

Com o Industrial Foregoing Souls, a rede pode guardar almas e usá-las para acelerar máquinas. Isto só existe na versão
para NeoForge.

As almas aparecem nos terminais, e <ItemLink id="import_bus" />, <ItemLink id="export_bus" />,
<ItemLink id="storage_bus" /> e <ItemLink id="interface" /> as movem. Suas [células](resource_cells.md) guardam 10 almas
por byte. Para filtrar por almas, clique em um espaço de filtro com uma Soul Cell Housing.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_cell_housing" />

  <RecipeFor id="soul_storage_cell_1k" />
</OptionalSection>

## Soul Collector

Move para a rede, sem tubos, as almas de cada Soul Laser Base no chunk dele. Cada Range Card adiciona um anel de chunks
ao redor: 3×3 chunks com um, 5×5 com dois. Ele só alcança chunks carregados e precisa de um canal.

Um <ItemLink id="import_bus" /> em cima de uma Soul Laser Base também pega as almas dela. Filtre-o para almas, ou ele
pode pegar também a lente.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_collector" />

  <RecipeFor id="range_card" />
</OptionalSection>

## Soul Broadcast

Acelera cada máquina ligada a ele como seis Soul Surges, pelo preço de um: uma alma a cada 15 segundos por máquina. As
máquinas podem estar a até 8 blocos na horizontal, e mais 16 com cada Range Card (até 40), em qualquer altura da mesma
dimensão. Precisa de um canal.

As máquinas são ligadas com a Broadcast Connect Tool:
- Clique com o botão direito em um Soul Broadcast para selecioná-lo, e de novo para limpar a seleção.
- Clique com o botão direito em uma máquina para ligá-la ou desligá-la.
- Agache + botão direito no ar para limpar a seleção.

Enquanto você a segura, o Soul Broadcast selecionado é destacado em verde, suas máquinas em amarelo e as máquinas de
outros em vermelho. A tela do Soul Broadcast lista as máquinas dele: clique em uma para destacá-la.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_broadcast" />

  <RecipeFor id="broadcast_connect_tool" />

  <RecipeFor id="ender_star" />
</OptionalSection>

## Soul Card

Uma melhoria que acelera o bloco à frente de um <ItemLink id="import_bus" />, <ItemLink id="export_bus" />,
<ItemLink id="cable_interface" /> ou <ItemLink id="cable_pattern_provider" />. Em um bloco de
<ItemLink id="pattern_provider" />, ela acelera todas as máquinas para as quais o provedor envia.

Sua velocidade vai de um a seis Soul Surges. Clique com o botão direito com o cartão para aumentá-la, e agache + botão
direito para diminuí-la. Cada máquina custa essa quantidade de almas a cada 15 segundos.

<OptionalSection modId="industrialforegoingsouls">
  <RecipeFor id="soul_card" />
</OptionalSection>

## Bom saber

- Só um deles acelera uma máquina por vez: um Soul Broadcast, um Soul Card ou um Soul Surge.
- Máquinas que mostram que estão desligadas, como uma fornalha sem fogo, não custam almas.
- As máquinas deste mod, como o <ItemLink id="molecular_assembler" /> e o <ItemLink id="inscriber" />, também são
  aceleradas, e só custam almas enquanto trabalham.
- Blocos com a tag `c:tick_acceleration_disallowed` nunca são acelerados.
