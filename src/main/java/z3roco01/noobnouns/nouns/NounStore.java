package z3roco01.noobnouns.nouns;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.UUID;

public abstract class NounStore {
    /**
     * Maps a players UUID tho their pronouns
     */
    protected final HashMap<UUID, Nouns> nounMap = new HashMap<>();

    /**
     * Gets or creates a new Nouns object for this player
     */
    protected Nouns getOrCreate(UUID player) {
        if(!nounMap.containsKey(player))
            nounMap.put(player, new Nouns(getUsername(player), ""));

        return nounMap.get(player);
    }

    protected Nouns getOrCreate(Player player) {
        UUID uuid = player.getUUID();
        return getOrCreate(uuid);
    }

    /**
     * Sets a players pronouns with the player object instead of raw uuid
     */
    public void setPronouns(UUID player, String pronouns) {
        getOrCreate(player).pronouns = pronouns;
    }

    public void setPronouns(ServerPlayer player, String pronouns) {
        setPronouns(player.getUUID(), pronouns);
    }

    /**
     * Gets a players pronouns with the player object
     */
    public String getPronouns(UUID player) {
        return getOrCreate(player).pronouns;
    }

    public String getPronouns(ServerPlayer player) {
        return getPronouns(player.getUUID());
    }

    /**
     * Sets a players name with the player object instead of raw uuid
     */
    public void setName(UUID player, String name) {
        getOrCreate(player).name = name;
    }

    public void setName(ServerPlayer player, String name) {
        setName(player.getUUID(), name);
    }

    abstract protected String getUsername(UUID player);

    /**
     * Gets a players name with the player object
     */
    public String getName(UUID player) {
        String name = getOrCreate(player).name;
        // if there name would be empty, return their accounts name
        if(name.isBlank()) {
            String username = getUsername(player);
            setName(player, username);
            return username;
        }

        return name;
    }

    public String getName(ServerPlayer player) {
        return getName(player.getUUID());
    }

    protected abstract String getFormat();
    protected abstract String getPlayerListFormat();

    /**
     * Applies formatting for different nouns, replaces certain string in the original string
     */
    public String applyFormat(FormatType type, UUID player) {
        String formatted = "";
        switch(type) {
            case FORMAT -> formatted = getFormat();
            case PLAYER_LIST_FORMAT -> formatted = getPlayerListFormat();
        }

        formatted = formatted.replace("%n", getName(player));
        // add in their pronouns
        formatted = formatted.replace("%p", getPronouns(player));
        // add in their userformatting if wanted
        formatted = formatted.replace("%u", getUsername(player));

        return formatted;
    }
    public String applyFormat(FormatType type, ServerPlayer player) {
        return applyFormat(type, player.getUUID());
    }

    public enum FormatType {
        FORMAT,
        PLAYER_LIST_FORMAT,
    }
}
