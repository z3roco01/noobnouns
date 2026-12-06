package z3roco01.noobnouns;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import z3roco01.noobnouns.network.ClientboundUpdatePlayerNouns;

import java.util.ArrayList;

/**
 * Keeps track of what players have the mod, so the server can send updates to the correct players
 */
public class ModdedPlayerList {
    private static final ArrayList<ServerPlayer> moddedPlayers = new ArrayList<>();

    public static void addPlayer(ServerPlayer player) {
        if(moddedPlayers.contains(player))
            return;

        moddedPlayers.add(player);
    }

    public static void removePlayer(ServerPlayer player) {
        moddedPlayers.remove(player);
    }

    /**
     * Sends an update of updated player's nouns to all modded player
     */
    public static void sendUpdate(ServerPlayer updated) {
        sendPacket(new ClientboundUpdatePlayerNouns(updated.getUUID(), Noobnouns.nounStore.getName(updated),
                Noobnouns.nounStore.getPronouns(updated)));
    }

    private static void sendPacket(CustomPacketPayload payload) {
        for(ServerPlayer player : moddedPlayers) {
            ServerPlayNetworking.send(player, payload);
        }
    }
}
