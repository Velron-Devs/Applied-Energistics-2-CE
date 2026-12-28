---
navigation:
  parent: example-setups/example-setups-index.md
  title: Estoque Automático com Emissor de Nível
  icon: level_emitter
---

# Estoque Automático com Emissor de Nível

Alguém pode perguntar: "Como eu mantenho uma certa quantidade de um item em estoque, fabricando mais conforme
necessário?"

Uma solução é usar um <ItemLink id="export_bus" />, um <ItemLink id="level_emitter" /> e um
<ItemLink id="crafting_card" /> para solicitar automaticamente novos itens à [fabricação
automática](../ae2-mechanics/autocrafting.md) da sua rede. Esta montagem serve para manter uma grande quantidade de um
único item.

É claro que você pode fazer sua rede fabricar continuamente, omitindo o emissor de nível e o cartão de redstone.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/level_emitter_autostocking.snbt" />

  <BoxAnnotation color="#dddddd" min="1 1 0" max="2 1.3 1">
        (1) Ponto de Exportação: Filtrado para o item desejado. Tem um Cartão de Redstone e um Cartão de Fabricação.
        Modo de redstone definido como "Ativo com sinal", comportamento de fabricação definido como "Não usa itens
        guardados".
        <Row><ItemImage id="redstone_card" scale="2" /> <ItemImage id="crafting_card" scale="2" /></Row>
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="0.7 1 0" max="1 2 1">
        (2) Emissor de Nível: Configurado com o item e a quantidade desejados, definido como "Emitir quando os níveis
        estiverem abaixo do limite".
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="1 0 0" max="2 1 1">
        (3) Interface: Na configuração padrão.
  </BoxAnnotation>

<DiamondAnnotation pos="4 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O <ItemLink id="export_bus" /> (1) está filtrado para o item desejado. Ele tem um <ItemLink id="redstone_card" /> e um
  <ItemLink id="crafting_card" />. O "Modo de Redstone" está definido como "Ativo com sinal", e o "Comportamento de
  Fabricação" está definido como "Não usa itens guardados".
* O <ItemLink id="level_emitter" /> (2) está configurado com o item e a quantidade desejados e definido como "Emitir
  quando os níveis estiverem abaixo do limite".
* A <ItemLink id="interface" /> (3) está na configuração padrão.

## Como funciona

1. Se a quantidade do item desejado no [armazenamento da rede](../ae2-mechanics/import-export-storage.md) estiver abaixo
   da quantidade especificada no <ItemLink id="level_emitter" />, ele emitirá um sinal de redstone.
2. Ao receber um sinal de redstone (e por causa do <ItemLink id="crafting_card" /> e de estar configurado para não usar
   itens guardados), o <ItemLink id="export_bus" /> vai pedir que a [fabricação
   automática](../ae2-mechanics/autocrafting.md) da rede fabrique mais do item desejado, e então o exportará.
3. Quando um item é enviado para dentro dela (e ela não está configurada para ter nada no inventário interno), a
   <ItemLink id="interface" /> envia esse item para o armazenamento da rede.