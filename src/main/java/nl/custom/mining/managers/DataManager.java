package nl.custom.mining.managers;

import nl.custom.mining.CustomMining;
import nl.custom.mining.PlayerData;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DataManager {
    
    private final CustomMining plugin;
    private final Map<UUID, PlayerData> playerDataMap;
    private final File dataFolder;
    
    public DataManager(CustomMining plugin) {
        this.plugin = plugin;
        this.playerDataMap = new HashMap<>();
        this.dataFolder = new File(plugin.getDataFolder(), "playerdata");
        
        // Create playerdata folder if it doesn't exist
        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }
    }
    
    /**
     * Load player data from file
     */
    public PlayerData loadPlayerData(UUID uuid) {
        // Check if already loaded in memory
        if (playerDataMap.containsKey(uuid)) {
            return playerDataMap.get(uuid);
        }
        
        File playerFile = new File(dataFolder, uuid.toString() + ".yml");
        
        if (!playerFile.exists()) {
            // Create new player data
            PlayerData data = new PlayerData(uuid);
            playerDataMap.put(uuid, data);
            return data;
        }
        
        FileConfiguration config = YamlConfiguration.loadConfiguration(playerFile);
        int level = config.getInt("level", 1);
        long xp = config.getLong("xp", 0);
        
        PlayerData data = new PlayerData(uuid, level, xp);
        playerDataMap.put(uuid, data);
        
        return data;
    }
    
    /**
     * Save player data to file
     */
    public void savePlayerData(UUID uuid) {
        PlayerData data = playerDataMap.get(uuid);
        if (data == null) return;
        
        File playerFile = new File(dataFolder, uuid.toString() + ".yml");
        FileConfiguration config = new YamlConfiguration();
        
        config.set("level", data.getLevel());
        config.set("xp", data.getXp());
        
        try {
            config.save(playerFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save data for player " + uuid);
            e.printStackTrace();
        }
    }
    
    /**
     * Save all loaded player data
     */
    public void saveAllPlayers() {
        for (UUID uuid : playerDataMap.keySet()) {
            savePlayerData(uuid);
        }
    }
    
    /**
     * Get player data (loads if not already loaded)
     */
    public PlayerData getPlayerData(Player player) {
        return loadPlayerData(player.getUniqueId());
    }
    
    /**
     * Get player data by UUID
     */
    public PlayerData getPlayerData(UUID uuid) {
        return loadPlayerData(uuid);
    }
    
    /**
     * Unload player data from memory (saves first)
     */
    public void unloadPlayerData(UUID uuid) {
        savePlayerData(uuid);
        playerDataMap.remove(uuid);
    }
}
