---
navigation:
  parent: example-setups/example-setups-index.md
  title: Esvaziador ou Enchedor de Células
  icon: io_port
---

# Esvaziador ou Enchedor de Células

Alguém pode perguntar: "Como esvazio rapidamente uma célula em um baú, em um conjunto de gavetas ou em uma mochila ou,
ao contrário, encho uma célula a partir deles?"

A resposta é usar um <ItemLink id="io_port" /> e um pouco de sub-redes para restringir onde ele pode colocar os itens ou
de onde pode retirá-los.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/cell_dumper_filler.snbt" />

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 2 1">
        (1) Porto de Entrada/Saída: Pode ser definido como "Transferir dados à rede" ou "Transferir dados à Célula de
        Armazenamento" usando o botão de seta no meio da interface. Tem 3 Cartões de Aceleração.
        <ItemImage id="speed_card" scale="2" />
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 0.7 0" max="1 1 1">
        (2) Ponto de Armazenamento: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#33dd33" min="0 1 0" max="1 2 1">
        Coloque aqui o que você quiser encher ou esvaziar.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="2 0.35 0.35" max="2.3 0.65 0.65">
        Fibra de Quartzo: só é necessária se a fonte de energia for outra rede.
  </BoxAnnotation>

<DiamondAnnotation pos="3 0.5 0.5" color="#00ff00">
        Para alguma fonte de energia, como outra rede, ou para um aceitador de energia.
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O <ItemLink id="io_port" /> (1) pode ser configurado para "Transferir dados à rede" ou "Transferir dados à Célula de
  Armazenamento" usando o botão de seta no meio da interface. Ele tem 3 cartões de aceleração para velocidade máxima.
* O <ItemLink id="storage_bus" /> (2) está na configuração padrão.

## Como funciona

### No modo "Transferir para a rede"

1. O <ItemLink id="io_port" /> tenta despejar o conteúdo da [célula de
   armazenamento](../items-blocks-machines/storage_cells.md) inserida. no [armazenamento da
   rede](../ae2-mechanics/import-export-storage.md).
2. O único armazenamento da sub-rede é o <ItemLink id="storage_bus" />, que guarda os itens, fluidos etc. no que você
   colocar na frente dele.
* A <ItemLink id="energy_cell" /> oferece um buffer de [energia](../ae2-mechanics/energy.md) grande o bastante para que
  a rede não fique sem energia com o consumo de transferir tantos itens por tick do jogo.

### No modo "Transferir para a Célula de Armazenamento"

1. O <ItemLink id="io_port" /> tenta despejar o conteúdo do [armazenamento da
   rede](../ae2-mechanics/import-export-storage.md) na [célula de
   armazenamento](../items-blocks-machines/storage_cells.md) inserida.
2. O único armazenamento da sub-rede é o <ItemLink id="storage_bus" />, que retira os itens, fluidos etc. do que você
   colocar na frente dele.
* A <ItemLink id="energy_cell" /> oferece um buffer de [energia](../ae2-mechanics/energy.md) grande o bastante para que
  a rede não fique sem energia com o consumo de transferir tantos itens por tick do jogo.