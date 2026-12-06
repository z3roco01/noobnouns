package z3roco01.noobnouns.client.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import z3roco01.noobnouns.client.NoobnounsClient;
import z3roco01.noobnouns.network.ClientboundFormatStrings;
import z3roco01.noobnouns.network.ClientboundUpdatePlayerNouns;

public class NoobnounsClientNetworking {
    public static void register() {

        registerReceivers();
    }

    private static void registerReceivers() {
        ClientPlayNetworking.registerGlobalReceiver(ClientboundFormatStrings.TYPE, (payload, ctx) -> {
            NoobnounsClient.nounStore.formattingString = payload.formattingString();
            NoobnounsClient.nounStore.playerListFormat = payload.playerListFormat();
        });

        ClientPlayNetworking.registerGlobalReceiver(ClientboundUpdatePlayerNouns.TYPE, (payload, ctx) -> {
            NoobnounsClient.nounStore.setName(payload.playerUUID(), payload.name());
            NoobnounsClient.nounStore.setPronouns(payload.playerUUID(), payload.pronouns());
        });
    }
}
