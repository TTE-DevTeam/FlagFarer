package de.dertoaster.flagfarer;

import de.dertoaster.modulecore.AbstractModule;
import org.bukkit.Bukkit;

public abstract class AbstractFlagFarerModule extends AbstractModule {

    @Override
    public boolean shouldLoad() {
        return Bukkit.getPluginManager().getPlugin("LuckPerms") != null;
    }
}
