---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Monitores
  icon: storage_monitor
  position: 210
categories:
- devices
item_ids:
- ae2:storage_monitor
- ae2:conversion_monitor
---

# Monitores

<GameScene zoom="8" background="transparent">
<ImportStructure src="../assets/assemblies/monitors.snbt" />
<IsometricCamera yaw="195" pitch="30" />
</GameScene>

Os monitores permitem visualização e interação com um único item ou tipo de fluido, sem abrir uma interface gráfica.

Os monitores herdam a cor do [cabo](cables.md) em que estão montados.

Se o monitor estiver no chão ou no teto, você pode girá-lo com uma <ItemLink id="certus_quartz_wrench" />.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

# Monitor de Armazenamento

Mostrará um item ou fluido e sua quantidade. Coloque-os ao lado das suas fazendas ou sei lá...

*Não* requer um [canal](../ae2-mechanics/channels.md).

Controles:

*   Clique com o botão direito com um item, ou clique duas vezes com o botão direito com um recipiente de fluido, para
    definir o monitor para esse item/fluido.
*   Clique com o botão direito com a mão vazia para limpar o monitor.
*   Shift + clique direito com a mão vazia para travar o monitor.

## Receita

<RecipeFor id="storage_monitor" />

# Monitor de Conversão

O Monitor de Conversão é semelhante a um monitor de armazenamento, mas permite inserir ou extrair o item configurado.

Se o item configurado puder ser [fabricado automaticamente](../ae2-mechanics/autocrafting.md) e não houver nenhum no
armazenamento, tentar pegar o item abre uma interface para você informar a quantidade a ser fabricada.

*Requer* um [canal](../ae2-mechanics/channels.md).

Controles adicionais:

*   Clique com o botão esquerdo para retirar uma pilha do item configurado (ou, se não houver nenhum armazenado, para
    requisitar a fabricação desse item).
*   Clique com o botão direito com qualquer item para inserir esse item.
*   Clique com o botão direito com a mão vazia para inserir todas as unidades do item configurado que estão no seu
    inventário.

## Receita

<RecipeFor id="conversion_monitor" />
