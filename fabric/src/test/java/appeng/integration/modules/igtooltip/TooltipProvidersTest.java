package appeng.integration.modules.igtooltip;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import appeng.blockentity.AEBaseBlockEntity;
import appeng.blockentity.misc.ChargerBlockEntity;
import appeng.blockentity.misc.InscriberBlockEntity;

class TooltipProvidersTest {
    /** Jade refuses ids with more than one dot, and then shows nothing of AE2 at all. */
    @Test
    void idsOfOtherBaseClassesHaveNoDots() {
        var id = TooltipProviders.uniqueId(TooltipIds.DEBUG, ChargerBlockEntity.class);

        assertEquals(-1, id.getPath().indexOf('.'));
        assertNotEquals(TooltipIds.DEBUG, id);
        assertNotEquals(TooltipProviders.uniqueId(TooltipIds.DEBUG, InscriberBlockEntity.class), id);
    }

    @Test
    void mainBaseClassKeepsItsId() {
        assertEquals(TooltipIds.DEBUG, TooltipProviders.uniqueId(TooltipIds.DEBUG, AEBaseBlockEntity.class));
    }
}
