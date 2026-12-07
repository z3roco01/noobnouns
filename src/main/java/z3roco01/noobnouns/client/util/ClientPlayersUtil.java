package z3roco01.noobnouns.client.util;

import net.minecraft.server.players.NameAndId;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import z3roco01.noobnouns.Noobnouns;
import z3roco01.noobnouns.client.NoobnounsClient;

import java.util.UUID;

public class ClientPlayersUtil {
    public static String getUsername(UUID uuid) {
        if(NoobnounsClient.client == null || NoobnounsClient.client.player == null || NoobnounsClient.client.player.level() == null) {
            return "";
        }

        Level level = NoobnounsClient.client.player.level();
        Player player = level.getPlayerByUUID(uuid);
        if(player == null) {
            return "";
        }

        return player.getGameProfile().name();
    }
}
