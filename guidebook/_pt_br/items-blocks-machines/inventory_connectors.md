---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Conectores ME para mods de armazenamento
  icon: storage_bus
  position: 221
categories:
- devices
item_ids:
- ae2:me_toms_storage_connector
- ae2:me_sophisticated_storage_connector
- ae2:me_sophisticated_backpack_connector
- ae2:me_functional_storage_connector
---

# Conectores ME para mods de armazenamento

Um único bloco que coloca uma parede inteira de armazenamento na rede, em vez de um <ItemLink id="storage_bus" /> por
inventário. Conecte um cabo ME a ele; usa um canal. Cada conector só existe se o mod dele estiver instalado.

| Conector | O que monta |
| --- | --- |
| Tom's Storage | Qualquer inventário, ligado por outros inventários e pelos acabamentos do Tom's |
| Sophisticated Storage | Os baús, barris, caixas de shulker e controladores dele |
| Sophisticated Backpacks | As mochilas colocadas no chão |
| Functional Storage | As gavetas, controladores e pontos de acesso do controlador |

## Busca de inventários

A busca começa ao lado do conector e se espalha pelos inventários e blocos do mod dele, até 16 blocos de distância. Um
controlador traz todos os armazenamentos vinculados a ele, mesmo que a busca não tenha chegado até eles.

Um armazenamento nunca é contado duas vezes: só um conector o monta, e os que estão atrás de um controlador conectado
não são montados de novo separadamente. Os blocos de uma rede ME são ignorados.

Clique com o botão direito no conector para ver os espaços usados, os inventários e os tipos de itens. Isso também refaz
a busca, o que é útil depois de vincular um armazenamento ou de mudar blocos sem atualizações de bloco.

Os conectores não trabalham a cada tick: só leem um inventário de novo depois que ele muda. Não coloque também um
barramento de armazenamento nos mesmos armazenamentos, pois o conteúdo seria contado duas vezes.

No Fabric, os conectores funcionam com as versões não oficiais do Sophisticated Storage, do Sophisticated Backpacks e do
Functional Storage.

## Gavetas compactadoras

Uma gaveta compactadora, do Storage Drawers ou do Functional Storage, mostra o conteúdo como pepitas, barras e blocos ao
mesmo tempo. A fabricação automática sabe que são o mesmo estoque, também por um barramento de armazenamento, e nunca
conta com ele duas vezes.

## Receita

Barras de ferro, dois barramentos de armazenamento ME, um processador de engenharia e dois de: um conector de inventário
do Tom's, um controlador do Sophisticated Storage, uma mochila ou um controlador do Functional Storage.

<RecipeFor id="me_toms_storage_connector" />

<RecipeFor id="me_sophisticated_storage_connector" />

<RecipeFor id="me_sophisticated_backpack_connector" />

<RecipeFor id="me_functional_storage_connector" />

## Configurações

O alcance, o limite da busca, o consumo, se só os acabamentos ligam e uma lista de blocos excluídos são as opções
`connector` de `config/ae2-common.toml`. As etiquetas de bloco `ae2:inventory_connector_trims` e
`ae2:inventory_connector_skip` definem o que a busca atravessa e o que ela nunca usa.
