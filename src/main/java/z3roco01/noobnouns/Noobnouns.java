package z3roco01.noobnouns;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import z3roco01.composed.file.ConfigFile;
import z3roco01.noobnouns.command.NoobnounsCommands;
import z3roco01.noobnouns.network.NoobnounsPackets;
import z3roco01.noobnouns.network.NoobnounsServerReceivers;
import z3roco01.noobnouns.nouns.ServerNounStore;

import java.io.IOException;

public class Noobnouns implements ModInitializer {
	public static final String MOD_ID = "noobnouns";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final NoobnounConfig CONFIG = new NoobnounConfig();
    public static MinecraftServer server = null;
    public static ServerNounStore nounStore = new ServerNounStore();

	@Override
	public void onInitialize() {
		LOGGER.info("noob vs pro vs hacker vs god nouns battle");

        // load up small config
        try {
            ConfigFile.load("./config/noobnouns.conf", CONFIG);
        } catch (IOException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        // register event to get access to the server object
        ServerLifecycleEvents.SERVER_STARTING.register(server -> Noobnouns.server = server);

        // null the server reference once the server is stopped
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> Noobnouns.server = null);

        ServerPlayConnectionEvents.JOIN.register((ServerGamePacketListenerImpl listener, PacketSender sender, MinecraftServer server) -> {
            ModdedPlayerList.sendUpdate(listener.player);
        });

        ServerPlayConnectionEvents.DISCONNECT.register((listener, server1) -> {
            // if the player is in the modded players list they will be removed
            ModdedPlayerList.removePlayer(listener.player);
        });

        nounStore.registerFileEvents();
        NoobnounsCommands.register();
        NoobnounsPackets.register();
        NoobnounsServerReceivers.registerReceivers();
	}

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }
}