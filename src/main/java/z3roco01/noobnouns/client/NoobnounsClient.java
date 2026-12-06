package z3roco01.noobnouns.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import z3roco01.noobnouns.Noobnouns;
import z3roco01.noobnouns.client.network.NoobnounsClientNetworking;
import z3roco01.noobnouns.network.NoobnounsPackets;
import z3roco01.noobnouns.network.ServerboundRequestNouns;

public class NoobnounsClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(Noobnouns.MOD_ID+"_client");
    public static final ClientNounStore nounStore = new ClientNounStore();
    @Nullable
    public static Minecraft client = null;

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((ClientPacketListener listener, PacketSender sender, Minecraft client1) -> {
            // send request packet so we can request it
            sender.sendPacket(sender.createPacket(new ServerboundRequestNouns()));
            client = client1;
        });

        ClientPlayConnectionEvents.DISCONNECT.register((ClientPacketListener listener, Minecraft client) -> {
            nounStore.empty();
            client = null;
        });
        NoobnounsClientNetworking.register();
    }
}
