---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Emissor de Nível
  icon: level_emitter
  position: 220
categories:
- devices
item_ids:
- ae2:level_emitter
- ae2:energy_level_emitter
---

# O Emissor de Nível

<GameScene zoom="8" background="transparent">
  <ImportStructure src="../assets/blocks/level_emitter.snbt" />
</GameScene>

O Emissor de Nível emite um sinal de redstone dependendo da quantidade de um item no [armazenamento da
rede](../ae2-mechanics/import-export-storage.md).

Há também uma versão que emite um sinal de redstone dependendo da [energia](../ae2-mechanics/energy.md) armazenada na
sua rede.

Itens e fluidos podem ser arrastados do JEI/REI para o espaço, mesmo que você não tenha nenhum deles.

Clique com o botão direito com um recipiente de fluido (como um balde ou tanque de fluido) para definir esse fluido como
filtro, em vez do item balde ou tanque.

Eles são [subpartes de cabos](../ae2-mechanics/cable-subparts.md).

Ao contrário de outros [dispositivos](../ae2-mechanics/devices.md), os emissores de nível *não* precisam de um
[canal](../ae2-mechanics/channels.md).

## Confirgurações

*   O Emissor de Nível pode ser definido no modo "maior ou igual a" ou no modo "menor que"
*   Quando um <ItemLink id="crafting_card" /> é inserido, ele pode ser definido como "Emite sinal enquanto o item está
    sendo fabricado" ou "Emite sinal de Redstone para fabricar um item"

## Melhorias

O emissor de nível aceita as seguintes [melhorias](upgrade_cards.md):

*   <ItemLink id="fuzzy_card" /> permite que o emissor filtre por nível de dano e/ou ignore o NBT dos itens
*   <ItemLink id="crafting_card" /> habilita a funcionalidade de fabricação

## Funcionalidade de Fabricação

Se um <ItemLink id="crafting_card" /> for inserido, o emissor será alternado para o modo de fabricação.

Isso libera duas opções:

A primeira opção, "Emite sinal enquanto o item está sendo fabricado", faz o emissor emitir um sinal de redstone enquanto
a sua [fabricação automática](../ae2-mechanics/autocrafting.md) estiver fabricando um item específico por meio de
<ItemLink id="pattern_provider" />. Isso é útil para ligar montagens de automação específicas que gastam muita energia
somente enquanto elas estão realmente sendo usadas.

A segunda opção, "Emite sinal de Redstone para fabricar um item", é extremamente útil em casos específicos, como
fazendas infinitas e montagens de automação que têm apenas uma chance de gerar um resultado, em vez de um resultado
garantido. Essa configuração cria um [padrão](patterns.md) virtual para a [fabricação
automática](../ae2-mechanics/autocrafting.md) usar, para qualquer item que esteja no espaço de filtro do emissor. (Para
funcionar corretamente, um padrão real para o mesmo item **não deve existir** em nenhum
<ItemLink id="pattern_provider" />)

Este "padrão" não define os ingredientes, nem se importa com eles. Tudo o que ele diz é "Se você emitir redstone deste
emissor de nível, o sistema ME receberá este item em algum momento do futuro próximo ou distante". Isso geralmente é
usado para ligar e desligar fazendas infinitas que não precisam de ingredientes de entrada, ou para ativar [um sistema
que lida com receitas recursivas](../example-setups/recursive-crafting-setup.md) (que a fabricação automática comum não
entende) como, por exemplo, "1 pedregulho = 2 pedregulho", se você tiver uma máquina que duplica pedregulho.

## Receita

<RecipeFor id="level_emitter" />

<RecipeFor id="energy_level_emitter" />
