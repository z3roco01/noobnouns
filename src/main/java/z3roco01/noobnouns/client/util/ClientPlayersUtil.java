package z3roco01.noobnouns.client.util;

import net.minecraft.server.players.NameAndId;
import z3roco01.noobnouns.client.NoobnounsClient;

import java.util.UUID;

public class ClientPlayersUtil {
    public static String getUsername(UUID uuid) {
        String userName = "";
        if(NoobnounsClient.client.hasSingleplayerServer()) {
            userName = NoobnounsClient.client.getSingleplayerServer().getPlayerList().getPlayer(uuid).getGameProfile().name();
        }else if(NoobnounsClient.client.isMultiplayerServer()){
            for(NameAndId nameAndId : NoobnounsClient.client.getCurrentServer().players.sample()) {
                if(nameAndId.id().equals(uuid))
                    userName = nameAndId.name();
            }
        }
        return userName;
    }
}
