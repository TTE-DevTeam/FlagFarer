package de.dertoaster.flagfarer.modules.context.craft;

import de.dertoaster.flagfarer.AbstractFlagFarerModule;
import de.dertoaster.flagfarer.modules.context.LuckPermsHelper;
import de.dertoaster.flagfarer.modules.context.craft.context.*;
import de.dertoaster.modulecore.AbstractModularPlugin;

public class CraftContextModule extends AbstractFlagFarerModule {
    @Override
    public String getModuleName() {
        return "CraftContext";
    }

    @Override
    public void onInit(AbstractModularPlugin<?> modularPlugin) {

    }

    @Override
    public void onLoad(AbstractModularPlugin<?> modularPlugin) {

    }

    @Override
    public void onEnable(AbstractModularPlugin<?> modularPlugin) {
        final LuckPermsHelper helper = new LuckPermsHelper();

        helper.registerContext(new ControlledCraftHasSignContextCalculator());
        helper.registerContext(new ControlsCraftOfTypeContextCalculator());
        helper.registerContext(new HasCraftContextCalculator());
        helper.registerContext(new IsHelmsManContextCalculator());
        helper.registerContext(new IsInOrOnCraftContextCalculator());
    }

    @Override
    public void onDisable(AbstractModularPlugin<?> modularPlugin) {

    }
}
