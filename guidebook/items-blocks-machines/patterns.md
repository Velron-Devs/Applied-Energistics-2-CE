---
navigation:
  parent: items-blocks-machines/items-blocks-machines-index.md
  title: Patterns
  icon: crafting_pattern
  position: 410
categories:
- tools
item_ids:
- ae2:blank_pattern
- ae2:crafting_pattern
- ae2:processing_pattern
- ae2:smithing_table_pattern
- ae2:stonecutting_pattern
---

# Patterns

<ItemImage id="crafting_pattern" scale="4" />

Patterns are made in a <ItemLink id="pattern_encoding_terminal" /> out of blank patterns, and inserted in <ItemLink id="pattern_provider" />s
or <ItemLink id="molecular_assembler" />s.

There are several different types of pattern for different things:

*   <ItemLink id="crafting_pattern" />s encode recipes made by a crafting table. They can be put directly in a <ItemLink id="molecular_assembler" /> to make it
    craft the result whenever given the ingredients, but their main use is in a <ItemLink id="pattern_provider" /> next to a molecular assembler.
    Pattern providers have special behavior in this case, and will send the relevant pattern along with the ingredients to adjacent assemblers.
    Since assemblers auto-eject the results of crafts to adjacent inventories, an assembler on a pattern provider is all that is needed to automate crafting patterns.

***

*   <ItemLink id="smithing_table_pattern" />s are very similar to crafting patterns, but they encode smithing table recipes. They are also automated by a pattern
    provider and molecular assembler, and function in the exact same way. In fact, crafting, smithing, and stonecutting patterns can be
    used in the same setup.

***

*   <ItemLink id="stonecutting_pattern" />s are very similar to crafting patterns, but they encode stonecutter recipes. They are also automated by a pattern
    provider and molecular assembler, and function in the exact same way. In fact, crafting, smithing, and stonecutting patterns can be
    used in the same setup.

***

*   <ItemLink id="processing_pattern" />s are where a lot of flexibility in autocrafting comes from. They are the most generalized type, simply
    saying "if a pattern provider pushes these ingredients to adjacent inventories, the ME system will receive these items at some point in the
    near or distant future". They are how you will autocraft with almost any modded machine, or furnaces and the like. Because they are so
    general in use and do not care what happens between pushing ingredients and receiving the result, you can do some really funky stuff, like inputting
    the ingredients into an entire complex factory production chain which will sort out stuff, take in other ingredients from infinitely-producing
    farms, print the entirety of the Bee Movie script, the ME system does not care as long as it gets the result the pattern specifies. In fact,
    it doesn't even care if the ingredients are in any way related to the result. You could tell it "1 cherry wood planks = 1 nether star" and have
    your wither farm kill a wither upon receiving a cherry wood planks and it would work.

Multiple <ItemLink id="pattern_provider" />s with identical patterns are supported and work in parallel. Additionally, you can have a pattern say,
for example, 8 cobblestone = 8 stone instead of 1 cobblestone = 1 stone, and the pattern provider will insert 8 cobblestone into
your smelting setup every operation instead of one at a time.

## Uploading to a pattern provider

The small arrow next to the encode button of the <ItemLink id="pattern_encoding_terminal" /> puts the encoded pattern
into a <ItemLink id="pattern_provider" /> of the network, also a [tiered one](tiered_pattern_providers.md), without carrying it there.

*   The list shows the providers that have free slots for that pattern and are visible in the
    <ItemLink id="pattern_access_terminal" />. Those with the same name are listed once, with their free slots and how
    many there are. Right-click an entry to pin it.
*   After encoding a recipe from JEI, REI or EMI, the list already searches for the name of the recipe's category. If
    exactly one provider matches, the pattern is uploaded without asking.
*   If your providers are not named like the category, map the category, or the ID of its recipe type, to the name you use.

While a terminal is open, pressing F over an item of JEI, REI or EMI searches the terminal for it.

## Blank patterns

When the blank pattern slot of the terminal is empty, it is refilled from the network with a whole stack. The small cross
next to an encoded pattern turns it back into a blank one.

All of this can be turned off in the *Pattern Settings* tab of the terminal settings.

## Patterns from the Schematicannon

With Create installed on NeoForge, the Schematicannon can write a <ItemLink id="processing_pattern" /> with the materials of a
schematic. Put a blank pattern, or an already encoded one, in the slot where the book would go.

*   The inputs are the materials still missing. The output is the schematic itself, named after its file.
*   A pattern holds up to 81 different materials. With more than that, the pattern is left empty and says so.
*   A pattern waiting in the output slot is never overwritten: take it out to print the next one.

The configuration can include the materials already gathered, change the output item, or stop naming it.

## Recipe

<RecipeFor id="blank_pattern" />
