package appeng.core;

import net.minecraft.client.KeyMapping;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

import guideme.Guide;

import appeng.api.parts.CableRenderMode;
import appeng.client.EffectType;

public class AppEngClient extends AppEngBase {
    public static KeyMapping PIN_ENTRY;
    public static KeyMapping SEARCH_VIEWER_INGREDIENT;
    public static KeyMapping FAVORITE_ENTRY;

    public Level getClientLevel() {
        throw new AssertionError();
    }

    public void registerHotkey(String id) {
    }

    public static AppEngClient instance() {
        throw new AssertionError();
    }

    public boolean shouldAddParticles(RandomSource r) {
        throw new AssertionError();
    }

    public void spawnEffect(EffectType effect, Level level, double posX, double posY, double posZ, Object o) {
    }

    public CableRenderMode getCableRenderMode() {
        throw new AssertionError();
    }

    public Guide getGuide() {
        throw new AssertionError();
    }
}
