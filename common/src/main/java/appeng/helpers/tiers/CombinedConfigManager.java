package appeng.helpers.tiers;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;

import appeng.api.config.Setting;
import appeng.api.util.IConfigManager;

public record CombinedConfigManager(IConfigManager first, IConfigManager second) implements IConfigManager {
    @Override
    public Set<Setting<?>> getSettings() {
        Set<Setting<?>> settings = new HashSet<>(first.getSettings());
        settings.addAll(second.getSettings());
        return settings;
    }

    private IConfigManager owner(Setting<?> setting) {
        return first.hasSetting(setting) ? first : second;
    }

    @Override
    public <T extends Enum<T>> T getSetting(Setting<T> setting) {
        return owner(setting).getSetting(setting);
    }

    @Override
    public <T extends Enum<T>> void putSetting(Setting<T> setting, T newValue) {
        owner(setting).putSetting(setting, newValue);
    }

    @Override
    public void writeToNBT(CompoundTag destination, HolderLookup.Provider registries) {
        first.writeToNBT(destination, registries);
        second.writeToNBT(destination, registries);
    }

    @Override
    public boolean readFromNBT(CompoundTag src, HolderLookup.Provider registries) {
        boolean readFirst = first.readFromNBT(src, registries);
        return second.readFromNBT(src, registries) || readFirst;
    }

    @Override
    public boolean importSettings(Map<String, String> settings) {
        boolean importedFirst = first.importSettings(settings);
        return second.importSettings(settings) || importedFirst;
    }

    @Override
    public Map<String, String> exportSettings() {
        Map<String, String> settings = new HashMap<>(first.exportSettings());
        settings.putAll(second.exportSettings());
        return settings;
    }
}
