---
navigation:
  parent: example-setups/example-setups-index.md
  title: Automação do Carregador
  icon: charger
---

# Automação do Carregador

Observe que, como isto usa um <ItemLink id="pattern_provider" />, a ideia é integrá-lo à sua montagem de [fabricação
automática](../ae2-mechanics/autocrafting.md). Se você só quer automatizar um <ItemLink id="charger" /> isolado, use
funis, baús e afins.

A automação de um <ItemLink id="charger" /> é bem simples. Um <ItemLink id="pattern_provider" /> envia o ingrediente ao
carregador, e então uma [sub-rede de tubo](pipe-subnet.md) ou outro tubo de itens leva o resultado de volta ao provedor.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/charger_automation.snbt" />

<BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (1) Provedor de Padrões: Na configuração padrão, com os padrões de processamento relevantes. Também fornece
        energia ao carregador.

        ![Padrão do carregador](../assets/diagrams/charger_pattern_small.png)
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="0 1 0" max="1 1.3 1">
        (2) Ponto de Importação: Na configuração padrão.
  </BoxAnnotation>

<BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (3) Ponto de Armazenamento: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O <ItemLink id="pattern_provider" /> (1) está na configuração padrão, com cada <ItemLink id="processing_pattern" />
  necessário. Ele também fornece [energia](../ae2-mechanics/energy.md) ao <ItemLink id="charger" />, porque age como um
  [cabo](../items-blocks-machines/cables.md).
  
    ![Padrão do carregador](../assets/diagrams/charger_pattern.png)

* O <ItemLink id="import_bus" /> (2) está na configuração padrão.
* O <ItemLink id="storage_bus" /> (3) está na configuração padrão.

## Como funciona

1. O <ItemLink id="pattern_provider" /> envia os ingredientes para o <ItemLink id="charger" />.
2. O carregador faz o seu trabalho de carregar.
3. O <ItemLink id="import_bus" /> na sub-rede verde puxa o resultado para fora do carregador e tenta guardá-lo no
   [armazenamento da rede](../ae2-mechanics/import-export-storage.md).
4. O único armazenamento na sub-rede verde é o <ItemLink id="storage_bus" />, que guarda os itens resultantes no
   provedor de padrões, devolvendo-os à rede principal.
