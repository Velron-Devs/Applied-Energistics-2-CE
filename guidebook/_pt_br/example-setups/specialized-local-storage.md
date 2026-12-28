---
navigation:
  parent: example-setups/example-setups-index.md
  title: Armazenamento Local Especializado
  icon: drive
---

# Armazenamento Local Especializado

Usando um dos [comportamentos especiais da Interface](../items-blocks-machines/interface.md#interações-especiais), uma
[sub-rede](../ae2-mechanics/subnetworks.md) pode apresentar o conteúdo do seu armazenamento à rede principal, sem
conseguir ver o armazenamento da rede principal e ocupando apenas 1 [canal](../ae2-mechanics/channels.md).

Isso é útil como armazenamento local em uma fazenda, para que os itens não transbordem para o seu armazenamento
principal.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/local_storage.snbt" />

<BoxAnnotation color="#dddddd" min="4 0 0" max="5 2 1">
        (1) Algum método de importar itens (neste caso, uma interface)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3 0 0" max="4 1 1">
        (2) Gabinete: Tem algumas células dentro. As células devem ser filtradas para o que a fazenda produzir. As
        células podem ter Cartões de Distribuição Igualitária e Cartões de Destruição de Sobras.
        <Row><ItemImage id="item_storage_cell_4k" scale="2" /> <ItemImage id="equal_distribution_card" scale="2" /> <ItemImage id="void_card" scale="2" /></Row>
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="3 1 0" max="4 2 0.3">
        (3) Terminal de Fabricação: Ele vê o conteúdo do Gabinete da sub-rede, mas não o conteúdo do armazenamento da
        sua rede principal.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 0 0" max="2.3 1 1">
        (4) Interface #2: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1.7 0 0" max="2 1 1">
        (5) Ponto de Armazenamento: Com prioridade maior que a do armazenamento principal; pode ser filtrado para o que
        a fazenda produzir.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 2 0.3">
        Terminal de Fabricação: Ele vê tanto o conteúdo do armazenamento da rede principal *quanto* o da sub-rede.
  </BoxAnnotation>

<DiamondAnnotation pos="0 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* A primeira <ItemLink id="interface" /> (1) simplesmente recebe os itens de qualquer fazenda que você tenha e os envia
  para a sub-rede.
* O <ItemLink id="drive" /> (2) tem algumas [células](../items-blocks-machines/storage_cells.md) dentro. As células
  devem ser [particionadas](../items-blocks-machines/cell_workbench.md) para o que a fazenda produzir. As células podem
  ter <ItemLink id="equal_distribution_card" /> e <ItemLink id="void_card" />.
* A segunda <ItemLink id="interface" /> (4) está na configuração padrão.
* O <ItemLink id="storage_bus" /> tem a
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) definida como maior que a do
  armazenamento principal. Ele pode ser filtrado para o que a fazenda produzir.

## Como funciona

* A <ItemLink id="interface" /> da sub-rede mostra ao <ItemLink id="storage_bus" /> da rede principal o conteúdo do
  <ItemLink id="drive" />. Isso significa que o ponto de armazenamento pode retirar itens das células do gabinete e
  colocar itens nelas diretamente.
* O ponto de armazenamento tem [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) alta,
  para que os itens voltem de preferência para a sub-rede, e não para o seu armazenamento principal.
* O importante é que, se as células da sub-rede encherem, os itens não transbordam para a rede principal. Se a fazenda
  for de um tipo que quebra quando a produção acumula, <ItemLink id="void_card" /> pode ser usado para apagar os itens
  excedentes.
* Se a fazenda produzir vários itens, o <ItemLink id="equal_distribution_card" /> pode impedir que um único item encha
  todas as células e não deixe os outros itens serem armazenados.