package de.dertoaster.flagfarer;

import de.dertoaster.modulecore.AbstractModularPlugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class FlagFarer extends AbstractModularPlugin<AbstractFlagFarerModule> {

    // Initialize INSTANCE field
    {
        INSTANCE = this;
    }

    private static JavaPlugin INSTANCE;

    public static JavaPlugin getInstance() {
        return INSTANCE;
    }

    @Override
    protected Class<AbstractFlagFarerModule> getModuleBaseClass() {
        return AbstractFlagFarerModule.class;
    }
}
