---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Máquinas do Oritech
  icon: me_dock
  position: 222
categories:
- devices
item_ids:
- ae2:me_dock
- ae2:me_pattern_provider_addon
- ae2:me_interface_addon
- ae2:me_pattern_core
- ae2:me_interface_core
---

# Máquinas do Oritech

Com o Oritech instalado, suas máquinas podem fazer parte da rede ME. Há duas formas: complementos atrás de uma doca, ou
núcleos de máquina dentro do multibloco.

## Doca ME e complementos

1. Coloque a <ItemLink id="me_dock" /> onde a máquina aceita um complemento e clique com o botão direito na máquina para que
   ela detecte seus complementos.
2. Conecte um cabo ME à doca.
3. Ligue um complemento provedor de padrões ou de interface aos complementos da máquina, ou coloque-o encostado na doca.

Uma doca e todos os seus complementos usam um único canal no total. Os complementos não aceitam cabos.

O <ItemLink id="me_pattern_provider_addon" /> guarda nove padrões de processamento. Os ingredientes só entram nos slots e no
tanque de entrada da máquina.

O <ItemLink id="me_interface_addon" /> mantém na máquina os itens e fluidos configurados. Aceita cartões de fabricação e
difusos.

## Núcleos de máquina ME

O <ItemLink id="me_pattern_core" /> e o <ItemLink id="me_interface_core" /> substituem um núcleo de máquina, com a
qualidade do melhor núcleo do Oritech. Funcionam como os complementos, mas sem doca. Com a máquina formada, conecte um cabo a
qualquer lado do núcleo; cada núcleo usa um canal. Clique com o botão direito nele para abrir sua tela.

## Resultados

Os provedores e as interfaces têm um botão para levar os resultados da máquina de volta para a rede. Ele vem ativado. Um
provedor precisa disso, ou de outra forma de recuperar os resultados, para que os trabalhos de fabricação terminem.

Cada pilha movida custa um pouco da energia da máquina, 20 RF por padrão. É uma das opções `oritech` da configuração do AE2.
