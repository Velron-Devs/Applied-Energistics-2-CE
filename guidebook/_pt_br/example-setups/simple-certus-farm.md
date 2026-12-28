---
navigation:
  parent: example-setups/example-setups-index.md
  title: Fazenda Simples de Certus
  icon: certus_quartz_crystal
  position: 110
---

# Fazenda Simples de Certus

Como mencionado em [Crescimento do Certus](../ae2-mechanics/certus-growth.md), a automação da colheita de
<ItemLink id="certus_quartz_crystal" /> envolve <ItemLink id="annihilation_plane" /> e <ItemLink id="storage_bus" />. O
<ItemLink id="growth_accelerator" /> é usado para acelerar muito o crescimento dos brotos de quartzo certus, e depois os
planos quebram o <ItemLink id="quartz_cluster" /> totalmente crescido. Eles são filtrados aproveitando a característica
suspeitamente conveniente de que os brotos de certus que ainda não cresceram por completo soltam
<ItemLink id="certus_quartz_dust" /> em vez de não soltar nada.

Esta fazenda funciona de forma totalmente automática com <ItemLink id="flawless_budding_quartz" />, mas com drusas de
quartzo certus imperfeitas, baratas e danificadas você terá que repor a drusa manualmente. Ou, como descrito em [Fazenda
Semiautomática de Certus](semiauto-certus-farm.md) e [Fazenda Avançada de Certus](advanced-certus-farm.md),
automaticamente.

Veja [Crescimento de Certus](../ae2-mechanics/certus-growth.md) para as velocidades estimadas.

<GameScene zoom="6" interactive={true}>
  <ImportStructure src="../assets/assemblies/simple_certus_farm.snbt" />

  <BoxAnnotation color="#dddddd" min="3.7 1 1" max="4 2 2">
        (1) Plano de Aniquilação: Sem GUI para configurar, mas pode ser encantado com Fortuna.
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 1" max="3.3 2 2">
        (2) Ponto de Armazenamento #1: Filtrado para Cristal de Quartzo Certus.
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

  <BoxAnnotation color="#dddddd" min="3 1 .7" max="2 2 1">
        (3) Ponto de Armazenamento #2: Filtrado para Cristal de Quartzo Certus. Com prioridade maior que a do
        armazenamento principal.
        <ItemImage id="certus_quartz_crystal" scale="2" />
  </BoxAnnotation>

<DiamondAnnotation pos="1 0.5 0.5" color="#00ff00">
        Para a Rede Principal
    </DiamondAnnotation>

  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

## Configurações

* O primeiro <ItemLink id="annihilation_plane" /> (1) não tem interface e não pode ser configurado, mas pode ser
  encantado com fortuna.
* O primeiro <ItemLink id="storage_bus" /> (2) é filtrado para <ItemLink id="certus_quartz_crystal" />.
* O segundo <ItemLink id="storage_bus" /> (3) está filtrado para <ItemLink id="certus_quartz_crystal" /> e tem a
  [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) definida acima da do armazenamento
  principal.

## Como funciona

1. O <ItemLink id="annihilation_plane" /> tenta quebrar o que está à sua frente, mas só consegue quebrar
   <ItemLink id="quartz_cluster" /> porque o único armazenamento da sub-rede é o <ItemLink id="storage_bus" />, filtrado
   para <ItemLink id="certus_quartz_crystal" />.
4. O primeiro <ItemLink id="storage_bus" /> armazena os cristais de quartzo certus no barril.
5. O segundo <ItemLink id="storage_bus" /> dá à rede principal acesso a todos os cristais de quartzo certus no barril.
   Ele tem [prioridade](../ae2-mechanics/import-export-storage.md#prioridade-de-armazenamento) alta, para que os
   cristais de quartzo certus voltem de preferência para o barril, e não para o seu armazenamento principal.
