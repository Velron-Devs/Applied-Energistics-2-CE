---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Generador ME
  icon: me_spawner
  position: 312
categories:
- machines
item_ids:
- ae2:me_spawner
- ae2:spawner_controller
- ae2:experience_liquefier
- ae2:experience_crystal
- ae2:experience_crystal_block
- ae2:experience_conversion_card
- ae2:experience_differentiation_card
- ae2:probability_card
- ae2:looting_card
- ae2:compressed_looting_card
- ae2:ultimate_looting_card
- ae2:spawner_cell_1k
- ae2:spawner_cell_4k
- ae2:spawner_cell_16k
- ae2:spawner_cell_64k
- ae2:spawner_cell_256k
- ae2:monster_disk_1k
- ae2:monster_disk_4k
- ae2:monster_disk_16k
- ae2:monster_disk_64k
- ae2:monster_disk_256k
---

# Generador ME

<Row>
  <BlockImage id="me_spawner" scale="4" />
  <BlockImage id="spawner_controller" scale="4" />
  <BlockImage id="experience_liquefier" scale="4" />
</Row>

Portado de [ME Spawner](https://github.com/CreativeEVW/ME-Spawner), de CreativeEVW.

## Generador ME

El <ItemLink id="me_spawner" /> produce el botín de una criatura sin hacerla aparecer. Coloca un huevo generador o un
<ItemLink id="monster_disk_1k" /> en la primera ranura. La espada o herramienta de la segunda ranura se usa para "matar" a
la criatura, así que sus encantamientos se aplican.

* Trabaja cada 10 segundos. Cada <ItemLink id="speed_card" /> reduce ese tiempo a la mitad, hasta 4 tarjetas.
* Cada criatura cuesta 100.000 AE por ciclo (`spawnerEnergyCost` en la configuración). Necesita un
  [canal](../ae2-mechanics/channels.md) y tiene su propia reserva de 2.000.000 AE, que también acepta FE (2 FE = 1 AE).
* Los productos van a la red, o solo a los contenedores adyacentes habilitados. Lo que no cabe se destruye.
* Los aceleradores de ticks no lo hacen trabajar más de una vez por intervalo. Solo acumulan un multiplicador, de hasta 64x.
* <ItemLink id="probability_card" />: cae todo lo que hay en la tabla de botín con su cantidad máxima, y se recuerdan los
  objetos que salgan en las tiradas normales.
* <ItemLink id="looting_card" /> (x2), <ItemLink id="compressed_looting_card" /> (x6) y
  <ItemLink id="ultimate_looting_card" /> (x9): hasta 3 de cada una, pero solo se multiplican entre sí las 3 mejores.
* Algunas criaturas dan botín extra: las ovejas dan lana, el warden fragmentos de eco, el wither estrellas del Nether, el
  dragón del End su huevo (y el corazón y el polvo de Draconic Evolution), y el guardián dracónico y el piglich de
  Allthemodium sus propios materiales.
* Con Apotheosis, un arma con rareza también produce gemas y materiales de esa rareza, y a veces de una superior.

## Controlador de generadores

Un <ItemLink id="spawner_controller" /> por red gestiona todo lo que los generadores envían a la red. Si hay varios, solo
funciona uno.

* Sin objetos marcados pasa todo. Con marcas, solo pasan los objetos marcados y el resto se destruye.
* La <ItemLink id="inverter_card" /> convierte las marcas en una lista negra.
* La <ItemLink id="experience_conversion_card" /> convierte cada objeto destruido en un <ItemLink id="experience_crystal" />.
* Las tarjetas de botín del controlador multiplican de nuevo los productos.
* La <ItemLink id="capacity_card" /> desbloquea las 7 filas de marcas.

## Discos de monstruos

Haz clic derecho agachado sobre una criatura para añadirla al disco. Clic derecho agachado al aire copia en él tus
estadísticas de muertes, y clic derecho al aire permite verlo. Una criatura queda formada, y funciona en el generador,
cuando sus muertes superan 1000 dividido entre su vida máxima. Fabricar un disco con un huevo generador añade esa criatura
ya formada. Los discos admiten 1, 4, 16, 64 o 256 criaturas.

## Experiencia

Un <ItemLink id="experience_crystal" /> da de 3 a 11 puntos de experiencia al usarlo (la pila entera si vas agachado) y
se convierte en un frasco de experiencia al fabricarlo con un frasco de cristal. El
<ItemLink id="experience_crystal_block" /> da un nivel.

El <ItemLink id="experience_liquefier" /> convierte 9 cristales o 1 bloque de cristal en 1 cubo de experiencia líquida,
por 10.000 AE por ciclo. Un ciclo dura 10 segundos y cada tarjeta de aceleración lo divide entre 4. El fluido va a la red,
o se queda en su tanque y se expulsa por los lados habilitados. Con una
<ItemLink id="experience_differentiation_card" /> puede producir la experiencia líquida de otros mods.

## Recetas

<Row>
  <RecipeFor id="me_spawner" />
  <RecipeFor id="spawner_controller" />
  <RecipeFor id="experience_liquefier" />
</Row>

<Row>
  <RecipeFor id="experience_conversion_card" />
  <RecipeFor id="experience_differentiation_card" />
  <RecipeFor id="probability_card" />
</Row>

<Row>
  <RecipeFor id="looting_card" />
  <RecipeFor id="compressed_looting_card" />
  <RecipeFor id="ultimate_looting_card" />
</Row>

<Row>
  <RecipeFor id="spawner_cell_1k" />
  <RecipeFor id="spawner_cell_4k" />
  <RecipeFor id="monster_disk_1k" />
</Row>

<Row>
  <RecipeFor id="experience_crystal_block" />
</Row>
