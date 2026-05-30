package de.dertoaster.flagfarer.modules.context;

import de.dertoaster.flagfarer.util.CraftUtil;
import net.countercraft.movecraft.MovecraftLocation;
import net.countercraft.movecraft.craft.Craft;
import net.countercraft.movecraft.craft.CraftManager;
import net.countercraft.movecraft.craft.PilotedCraft;
import net.countercraft.movecraft.craft.PlayerCraft;
import net.countercraft.movecraft.craft.controller.directControl.HelmsManManager;
import net.luckperms.api.context.ContextCalculator;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import javax.annotation.Nullable;

public abstract class AbstractCraftContextCalculator implements ContextCalculator<Player> {

    protected enum PLAYER_TO_CRAFT_RELATIONSHIP {
        OWNER,
        HELMSMAN,
        PASSENGER,
        NONE
    }

    protected final boolean checkByOwnership;
    protected final boolean checkByHelmsman;
    protected final boolean checkByPosition;

    public AbstractCraftContextCalculator(boolean checkByOwnership, boolean checkByHelmsman, boolean checkByPosition) {
        this.checkByOwnership = checkByOwnership;
        this.checkByHelmsman = checkByHelmsman;
        this.checkByPosition = checkByPosition;
    }

    @Nullable
    protected Craft getCraft(final Player player) {
        Craft result = null;

        // 1) Check fown owned crafts
        if (result == null && this.checkByOwnership) {
            result = CraftManager.getInstance().getCraftByEntity(player);
        }
        // 2) Check by Helmsman
        if (result == null && this.checkByHelmsman) {
            result = CraftManager.getInstance().getCraftByHelmsMan(player);
        }
        // 3) Check by position
        if (result == null && this.checkByPosition) {
            result = CraftUtil.fastFindCraftAt(new MovecraftLocation(player.getLocation()), player.getWorld().getUID(), !Bukkit.isPrimaryThread());
        }

        return result;
    }

    protected static PLAYER_TO_CRAFT_RELATIONSHIP getRelationShip(Player player, Craft craft) {
        if (!(craft == null || player == null)) {
            // Owner
            if (craft instanceof PilotedCraft pilotedCraft) {
                if (pilotedCraft.getPilotUUID().equals(player.getUniqueId())) {
                    return PLAYER_TO_CRAFT_RELATIONSHIP.OWNER;
                }
            }
            // Helmsman
            if (craft instanceof PlayerCraft && HelmsManManager.getHelmsMan(craft) == player) {
                return PLAYER_TO_CRAFT_RELATIONSHIP.HELMSMAN;
            }
            // Passenger
            final MovecraftLocation playerLocation = new MovecraftLocation(player.getLocation());
            if (craft.getWorld().getUID().equals(player.getWorld().getUID()) && craft.getHitBox().inBounds(playerLocation) && craft.getHitBox().contains(playerLocation)) {
                return PLAYER_TO_CRAFT_RELATIONSHIP.PASSENGER;
            }
        }
        return PLAYER_TO_CRAFT_RELATIONSHIP.NONE;
    }

}
