package nl.custom.mining;

import nl.custom.mining.commands.MiningAdminCommand;
import nl.custom.mining.commands.MiningLevelCommand;
import nl.custom.mining.listeners.BlockBreakListener;
import nl.custom.mining.managers.DataManager;
import nl.custom.mining.managers.LevelManager;
import org.bukkit.plugin.java.JavaPlugin;

public class CustomMining extends JavaPlugin {
    
    private DataManager dataManager;
    private LevelManager levelManager;
    
    @Override
    public void onEnable() {
        // Save default config
        saveDefaultConfig();
        
        // Initialize managers
        dataManager = new DataManager(this);
        levelManager = new LevelManager(this);
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new BlockBreakListener(this), this);
        
        // Register commands
        getCommand("mininglevel").setExecutor(new MiningLevelCommand(this));
        getCommand("miningadmin").setExecutor(new MiningAdminCommand(this));
        
        getLogger().info("CustomMining plugin enabled!");
    }
    
    @Override
    public void onDisable() {
        // Save all player data
        if (dataManager != null) {
            dataManager.saveAllPlayers();
        }
        
        getLogger().info("CustomMining plugin disabled!");
    }
    
    public DataManager getDataManager() {
        return dataManager;
    }
    
    public LevelManager getLevelManager() {
        return levelManager;
    }
}
