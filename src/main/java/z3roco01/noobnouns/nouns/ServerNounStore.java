package z3roco01.noobnouns.nouns;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.level.ServerPlayer;
import z3roco01.noobnouns.ModdedPlayerList;
import z3roco01.noobnouns.Noobnouns;
import z3roco01.noobnouns.util.PlayerListUtil;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.util.Map;
import java.util.UUID;

/**
 * Holds the pronouns for all players
 */
public class ServerNounStore extends NounStore {
    private final File jsonFile = new File("./pronouns.json");

    @Override
    public void setPronouns(ServerPlayer player, String pronouns) {
        getOrCreate(player).pronouns = pronouns;
        PlayerListUtil.updateName(player);
        ModdedPlayerList.sendUpdate(player);
    }

    @Override
    public void setName(ServerPlayer player, String name) {
        getOrCreate(player).name = name;
        PlayerListUtil.updateName(player);
        ModdedPlayerList.sendUpdate(player);
    }

    @Override
    protected String getUsername(UUID player) {
        if(Noobnouns.server == null) {
            return "";
        }

        ServerPlayer playerObj = Noobnouns.server.getPlayerList().getPlayer(player);
        if(playerObj == null) {
            return "";
        }
        return playerObj.getGameProfile().name();
    }

    @Override
    protected String getFormat() {
        return Noobnouns.CONFIG.formattingString;
    }

    @Override
    protected String getPlayerListFormat() {
        return Noobnouns.CONFIG.playerListFormat;
    }

    /**
     * Regsiters events to save/load the file per world
     */
    public void registerFileEvents() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            try {
                // ensure the file exists
                if(createIfNotPresent()) {
                    // if it needed to be created, write empty json
                    saveToFile();
                }
                // then read from it
                loadFromFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            try {
                saveToFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    /**
     * Creates the json file if it does not exist
     */
    private boolean createIfNotPresent() throws IOException {
        // create any parent directories if needed
        jsonFile.toPath().getParent().toFile().mkdirs();

        if(!jsonFile.exists())
            return jsonFile.createNewFile();
        return false;
    }

    /**
     * Saves the pronouns to the file
     */
    private void saveToFile() throws IOException {
        FileWriter writer = new FileWriter(jsonFile);
        // write it then save it
        writer.write(new Gson().toJson(nounMap));

        writer.close();
    }

    /**
     * Loads the pronouns from the file
     */
    private void loadFromFile() throws IOException {
        // read in the contetns, kinda scuffed way but whatever
        String contents = new String(Files.readAllBytes(jsonFile.toPath()));

        // type needed for parsing json maps
        Type type = new TypeToken<Map<UUID, Nouns>>(){}.getType();
        nounMap.clear();
        nounMap.putAll(new Gson().fromJson(contents, type));
    }
}
