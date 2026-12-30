---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Almas de criaturas
  icon: mob_soul_storage_cell_1k
  position: 414
categories:
- tools
item_ids:
- ae2:soul_reliquary
- ae2:soul_designator
- ae2:reliquary_card_range
- ae2:reliquary_card_amplifier
- ae2:mob_soul_storage_cell_1k
- ae2:mob_soul_storage_cell_4k
- ae2:mob_soul_storage_cell_16k
- ae2:mob_soul_storage_cell_64k
- ae2:spirit_quartz
- ae2:spirit_geode
- ae2:small_spirit_quartz_bud
- ae2:medium_spirit_quartz_bud
- ae2:large_spirit_quartz_bud
- ae2:spirit_quartz_cluster
- ae2:chalk_anima
- ae2:chalk_anima_impure
- ae2:anima_alloy_ingot
- ae2:anima_press
- ae2:printed_anima_circuit
- ae2:anima_processor
---

# Almas de criaturas

Con Occultism, la red puede guardar las almas de las criaturas, cada tipo por separado.
No tienen que ver con las [almas](souls.md) de Industrial Foregoing Souls.

Las almas aparecen en las terminales con la forma de su criatura. Sus celdas guardan 8 almas por byte y hasta 63 tipos de
criaturas. Se pueden particionar, y admiten una Tarjeta inversora, una de distribución equitativa y una de destrucción de
desbordamiento.

Para filtrar por un alma, haz clic derecho en una ranura de filtro con una Soul Gem llena. En una terminal, haz clic derecho
con ella para guardar el alma y quedarte con la gema. Una [Cámara de rituales](ritual_chamber.md)
puede devolver las almas a las gemas, si `ritualChamberSoulGems` está activado en la configuración.

<OptionalSection modId="occultism">
  <RecipeFor id="mob_soul_storage_cell_1k" />

  <RecipeFor id="mob_soul_storage_cell_4k" />

  <RecipeFor id="mob_soul_storage_cell_16k" />

  <RecipeFor id="mob_soul_storage_cell_64k" />
</OptionalSection>

## Altar de almas

Mete en la red las almas de las criaturas que mueren a su alrededor, las mate lo que las mate. Siguen soltando sus objetos.
Alcanza 4 bloques a cada lado, hacia arriba y hacia abajo, y el botón de la izquierda de su pantalla marca esa área en el
mundo. Necesita un canal, y se conecta por cualquier lado menos por arriba.

Cada criatura cuesta 100 AE, y 5 AE más por cada punto de su salud máxima. Sin esa energía, o sin espacio para el alma, el
altar no recoge nada. Los jugadores, los soportes para armadura y los jefes no dan alma.

Tiene 2 ranuras para tarjetas:
- **Tarjeta de alcance**: 2 bloques más en cada dirección.
- **Tarjeta amplificadora**: 1 alma más por criatura, por 3 veces la energía. Con dos, 3 almas por 9 veces la energía.

El filtro admite huevos generadores y Soul Gems llenas, y el campo de encima filtra las criaturas por sus etiquetas, como en
el <ItemLink id="export_bus" />. El botón de la izquierda elige entre recoger solo esas criaturas o todas las demás. Con el
filtro vacío las recoge todas.

Haz clic derecho en él con una Soul Gem, Trinity Gem o Fragile Soul Gem llena para guardar su criatura como alma. Las tolvas
y tuberías también pueden meterlas, y la gema vacía va a la red. También sirven los Soul Vials de Ender IO y la herramienta de
Industrial Foregoing para capturar criaturas.

Las criaturas que se quedan 5 segundos en el área sin salud, por algún error, se eliminan.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_reliquary" />

  <RecipeFor id="reliquary_card_range" />

  <RecipeFor id="reliquary_card_amplifier" />
</OptionalSection>

## Designador de almas

Cambia a distancia el filtro de un altar de almas. Agáchate y haz clic derecho en el altar para enlazarlo, y luego haz clic
derecho en una criatura para añadirla al filtro o quitarla.

<OptionalSection modId="occultism">
  <RecipeFor id="soul_designator" />
</OptionalSection>

También enlaza [anclas de invocación](summoner.md) con un Invocador.

## Materiales

- **Cuarzo espiritual**: lanza <ItemLink id="charged_certus_quartz_crystal" /> al fuego espiritual.
- **Geoda espiritual**: mientras arda fuego espiritual a 3 bloques o menos, crece cuarzo espiritual en sus lados libres,
  como en la amatista en brote.
- **Tiza de ánima**: lanza tiza de ánima impura al fuego espiritual. Dibuja los glifos del círculo de ánima, un pentáculo del
  Diccionario de espíritus.
- **Aleación de ánima**: un ritual en el círculo de ánima con el libro vinculado de un djinn, 2 lingotes de hierro y 2 de
  cuarzo espiritual, en el que se sacrifica una criatura común. Da 2.
- **Prensa de inscripción de ánima**: otro ritual en el mismo círculo, con un bloque de hierro, 2 de aleación de ánima, uno de
  cuarzo espiritual y 2 de Otherstone. El <ItemLink id="inscriber" /> la copia con un bloque de hierro.

<OptionalSection modId="occultism">
  <RecipeFor id="chalk_anima_impure" />

  <RecipeFor id="printed_anima_circuit" />

  <RecipeFor id="anima_processor" />
</OptionalSection>
