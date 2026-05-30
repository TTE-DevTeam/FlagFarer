package de.dertoaster.flagfarer.modules.context;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.context.ContextCalculator;
import net.luckperms.api.context.ContextManager;

public class LuckPermsHelper {

    private final LuckPerms luckPerms = LuckPermsProvider.get();
    private final ContextManager contextManager = this.luckPerms.getContextManager();

    public void registerContext(final ContextCalculator<?> context) {
        contextManager.registerCalculator(context);
    }

}
