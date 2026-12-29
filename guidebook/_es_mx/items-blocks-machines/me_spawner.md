---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Generador de criaturas ME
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

# Generador de criaturas ME

<Row>
  <BlockImage id="me_spawner" scale="4" />
  <BlockImage id="spawner_controller" scale="4" />
  <BlockImage id="experience_liquefier" scale="4" />
</Row>

El <ItemLink id="me_spawner" /> produce el botín de una criatura sin hacerla aparecer. Pon un huevo generador o un
<ItemLink id="monster_disk_1k" /> en la primera ranura. La espada o herramienta de la segunda ranura se usa para "matar" a
la criatura, así que se aplican sus encantamientos y puede salir el botín que necesita un jugador. No se desgasta.
Con Apotheosis, un arma con rareza añade además una gema y un material de fabricación de su nivel por ciclo, a veces mejores.

*   Trabaja cada 10 segundos. Cada <ItemLink id="speed_card" /> reduce ese tiempo a la mitad, hasta 4 tarjetas.
*   Cada criatura cuesta 100,000 AE por ciclo (`spawnerEnergyCost` en la configuración). Necesita un
    [canal](../ae2-mechanics/channels.md) y tiene su propia reserva de 2,000,000 AE para la energía que llega de fuera de la
    red.
*   Los productos van a la red, o solo a los contenedores que tocan sus lados activados. Lo que no cabe se destruye.
*   Los aceleradores de ticks no lo hacen trabajar más a menudo. Solo acumulan un multiplicador, de hasta 64x.
*   <ItemLink id="probability_card" />: sale todo lo que hay en la tabla de botín con su cantidad máxima, y se recuerdan los
    demás objetos que salgan en las tiradas normales.
*   <ItemLink id="looting_card" /> (x2), <ItemLink id="compressed_looting_card" /> (x6) y
    <ItemLink id="ultimate_looting_card" /> (x9): hasta 3 de cada una, pero solo se multiplican entre sí las 3 mejores.
*   Algunas criaturas dan botín extra: las ovejas dan lana, el warden fragmentos de eco, el Wither estrellas del Nether y el
    dragón del End su huevo.

## Controlador de generadores

Un <ItemLink id="spawner_controller" /> por red gestiona todo lo que los generadores envían a la red. Si hay varios, solo
funciona uno.

*   Sin objetos marcados pasa todo. Con marcas, solo pasan los objetos marcados y el resto se destruye.
*   La <ItemLink id="inverter_card" /> convierte las marcas en la lista de lo que se destruye.
*   La <ItemLink id="experience_conversion_card" /> convierte cada objeto destruido en un
    <ItemLink id="experience_crystal" />.
*   Las tarjetas de botín del controlador multiplican otra vez los productos.
*   La <ItemLink id="capacity_card" /> desbloquea las 7 filas de marcas.

## Discos de monstruos

Agáchate y haz clic derecho en una criatura para añadirla a un disco. Agáchate y haz clic derecho al aire para copiar en él
tus estadísticas de muertes, o haz clic derecho al aire sin agacharte para verlo. Una criatura funciona en el generador cuando
sus muertes superan 1000 dividido entre su vida máxima. Si fabricas un disco con un huevo generador, añades esa criatura lista
para funcionar. Los discos admiten 1, 4, 16, 64 o 256 criaturas.

## Experiencia

Un <ItemLink id="experience_crystal" /> da de 3 a 11 puntos de experiencia al usarlo (el montón entero si te agachas) y se
convierte en un frasco con experiencia al fabricarlo con un frasco de vidrio. El
<ItemLink id="experience_crystal_block" /> da un nivel.

El <ItemLink id="experience_liquefier" /> convierte 9 cristales o 1 bloque de cristal en 1 cubeta de experiencia líquida, por
10,000 AE por ciclo. Un ciclo dura 10 segundos y convierte todos los cristales que haya dentro, y cada tarjeta de aceleración
divide ese tiempo entre 4. Los cristales se pueden meter con tuberías por cualquier lado. El fluido va a la red o a los lados
activados, y se queda en el tanque mientras no haya sitio. Con una <ItemLink id="experience_differentiation_card" /> puede
producir la experiencia líquida de otros mods.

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
