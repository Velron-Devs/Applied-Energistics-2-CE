---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Controlador
  icon: controller
  position: 110
categories:
- network infrastructure
item_ids:
- ae2:controller
---

# O Controlador

<BlockImage id="controller" p:state="online" scale="8" />

O controlador é o centro de roteamento de uma [rede ME](../ae2-mechanics/me-network-connections.md). Sem ele, uma rede é
"ad-hoc" e só pode ter no máximo 8 [dispositivos](../ae2-mechanics/devices.md) que usam canais no total.

Não é possível ter 2 controladores em uma mesma [rede ME](../ae2-mechanics/me-network-connections.md).

O controlador fornece 32 [canais](../ae2-mechanics/channels.md) por face.

O controlador requer 6 AE/t por bloco de controlador para funcionar. Cada bloco de controlador pode armazenar 8000 AE,
então redes maiores podem precisar de mais armazenamento de energia. Veja [energia](../ae2-mechanics/energy.md) para
mais detalhes.

Controladores multibloco podem ser construídos em formatos bastante livres.

<GameScene zoom="2" background="transparent">
  <ImportStructure src="../assets/assemblies/controllers.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

No entanto, há algumas regras que precisam ser seguidas:

1.  Todos os blocos de controlador em uma [rede ME](../ae2-mechanics/me-network-connections.md) precisam estar
    conectados; caso contrário, os blocos ficarão vermelhos.
2.  O tamanho do controlador precisa caber em 7x7x7; caso contrário, ele ficará vermelho.
3.  Um bloco de controlador pode ter 2 blocos adjacentes em no máximo 1 eixo; se um bloco violar essa regra, ele será
    desativado e ficará vermelho.

<GameScene zoom="2" background="transparent">
  <ImportStructure src="../assets/assemblies/controller_rules.snbt" />
  <IsometricCamera yaw="195" pitch="30" />
</GameScene>

Desde que todas as regras sejam seguidas e haja energia, o controlador deve brilhar e alternar entre cores.

Você pode clicar com o botão direito em um controlador para abrir a mesma interface de
uma <ItemLink id="network_tool" />

## Receita

<RecipeFor id="controller" />
