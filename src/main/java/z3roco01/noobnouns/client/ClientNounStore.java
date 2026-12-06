package z3roco01.noobnouns.client;

import z3roco01.noobnouns.client.util.ClientPlayersUtil;
import z3roco01.noobnouns.nouns.NounStore;

import java.util.UUID;

public class ClientNounStore extends NounStore {
    public String formattingString = "";
    public String playerListFormat = "";

    @Override
    protected String getUsername(UUID player) {
        return ClientPlayersUtil.getUsername(player);
    }

    @Override
    protected String getFormat() {
        return formattingString;
    }

    @Override
    protected String getPlayerListFormat() {
        return playerListFormat;
    }

    public void empty() {
        nounMap.clear();
    }
}
