package z3roco01.noobnouns.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import z3roco01.noobnouns.ModdedPlayerList;
import z3roco01.noobnouns.Noobnouns;

public class NoobnounsPackets {
    public static void register() {
        PayloadTypeRegistry.clientboundPlay().register(ClientboundFormatStrings.TYPE, ClientboundFormatStrings.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(ClientboundUpdatePlayerNouns.TYPE, ClientboundUpdatePlayerNouns.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(ServerboundRequestNouns.TYPE, ServerboundRequestNouns.CODEC);

        registerReceivers();
    }

    private static void registerReceivers() {
        ServerPlayNetworking.registerGlobalReceiver(ServerboundRequestNouns.TYPE, (payload, ctx) -> {
            ServerPlayer player = ctx.player();

            Noobnouns.LOGGER.info(player.getGameProfile().name() + " has noobnouns, adding to list...");
            // server knows they have the mod now, so add them to the list
            ModdedPlayerList.addPlayer(player);

            // send over formats
            ServerPlayNetworking.send(player, new ClientboundFormatStrings());

            // send update packet for all currently online playrs
            for(ServerPlayer listPlayer : Noobnouns.server.getPlayerList().getPlayers()){
                ServerPlayNetworking.send(player, new ClientboundUpdatePlayerNouns(listPlayer.getUUID()));
            }
        });
    }
}
