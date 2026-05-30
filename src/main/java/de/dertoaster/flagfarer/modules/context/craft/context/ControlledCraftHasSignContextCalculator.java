package de.dertoaster.flagfarer.modules.context.craft.context;

import de.dertoaster.flagfarer.modules.context.AbstractCraftContextCalculator;
import net.countercraft.movecraft.craft.Craft;
import net.countercraft.movecraft.sign.AbstractMovecraftSign;
import net.countercraft.movecraft.sign.CraftSignManager;
import net.luckperms.api.context.ContextConsumer;
import net.luckperms.api.context.ImmutableContextSet;
import org.bukkit.entity.Player;
import org.checkerframework.checker.nullness.qual.NonNull;

public class ControlledCraftHasSignContextCalculator extends AbstractCraftContextCalculator {

    private static final String CONTEXT_KEY = "controlled-craft-has-sign";

    public ControlledCraftHasSignContextCalculator() {
        super(true, true, false);
    }

    @Override
    public void calculate(@NonNull Player player, @NonNull ContextConsumer contextConsumer) {
        final Craft craft = this.getCraft(player);
        if (craft == null) {
            contextConsumer.accept(CONTEXT_KEY, "");
            return;
        }

        final CraftSignManager signManager = CraftSignManager.of(craft);
        if (signManager == null) {
            contextConsumer.accept(CONTEXT_KEY, "");
            return;
        }

        final ImmutableContextSet.Builder builder = ImmutableContextSet.builder();
        for (Class<? extends AbstractMovecraftSign> signClass : signManager.getSignTypes()) {
            builder.add(CONTEXT_KEY, signClass.getName());
        }
        contextConsumer.accept(builder.build());
    }
}
