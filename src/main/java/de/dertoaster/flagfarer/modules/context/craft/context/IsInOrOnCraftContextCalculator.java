package de.dertoaster.flagfarer.modules.context.craft.context;

import de.dertoaster.flagfarer.modules.context.AbstractCraftContextCalculator;
import net.luckperms.api.context.ContextConsumer;
import net.luckperms.api.context.ContextSet;
import net.luckperms.api.context.ImmutableContextSet;
import org.bukkit.entity.Player;
import org.checkerframework.checker.nullness.qual.NonNull;

public class IsInOrOnCraftContextCalculator extends AbstractCraftContextCalculator {

    private static final String CONTEXT_KEY = "is-in-or-on-craft";

    public IsInOrOnCraftContextCalculator() {
        super(false, false, true);
    }

    @Override
    public void calculate(@NonNull Player player, @NonNull ContextConsumer contextConsumer) {
        contextConsumer.accept(CONTEXT_KEY, String.valueOf(this.getCraft(player) != null));
    }

    @Override
    public @NonNull ContextSet estimatePotentialContexts() {
        ImmutableContextSet.Builder builder = ImmutableContextSet.builder();

        // Provide all possible values for the web editor autocomplete functionality
        builder.add(CONTEXT_KEY, String.valueOf(true));
        builder.add(CONTEXT_KEY, String.valueOf(false));

        return builder.build();
    }

}
