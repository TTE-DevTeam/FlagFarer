package de.dertoaster.flagfarer.modules.context.craft.context;

import de.dertoaster.flagfarer.modules.context.AbstractCraftContextCalculator;
import net.countercraft.movecraft.craft.Craft;
import net.countercraft.movecraft.craft.CraftManager;
import net.countercraft.movecraft.craft.type.TypeSafeCraftType;
import net.luckperms.api.context.ContextConsumer;
import net.luckperms.api.context.ContextSet;
import net.luckperms.api.context.ImmutableContextSet;
import org.bukkit.entity.Player;
import org.checkerframework.checker.nullness.qual.NonNull;

public class ControlsCraftOfTypeContextCalculator extends AbstractCraftContextCalculator {

    private static final String CONTEXT_KEY = "controls-craft-of-type";

    public ControlsCraftOfTypeContextCalculator() {
        super(false, false, false);
    }

    @Override
    public void calculate(@NonNull Player player, @NonNull ContextConsumer contextConsumer) {
        final Craft craft = this.getCraft(player);
        if (craft == null) {
            contextConsumer.accept(CONTEXT_KEY, "");
        } else {
            final TypeSafeCraftType type = craft.getCraftProperties();
            contextConsumer.accept(CONTEXT_KEY, type.getName());
        }
    }

    @Override
    public @NonNull ContextSet estimatePotentialContexts() {
        ImmutableContextSet.Builder builder = ImmutableContextSet.builder();

        // Provide all possible values for the web editor autocomplete functionality
        for (TypeSafeCraftType typeSafeCraftType : CraftManager.getInstance().getTypesafeCraftTypes()) {
            builder.add(CONTEXT_KEY, typeSafeCraftType.getName());
        }

        return builder.build();
    }
}
