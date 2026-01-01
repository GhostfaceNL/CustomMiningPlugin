package nl.custom.mining.listeners;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import nl.custom.mining.CustomMining;
import nl.custom.mining.PlayerData;
import nl.custom.mining.managers.DataManager;
import nl.custom.mining.managers.LevelManager;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class BlockBreakListener implements Listener {
    
    private final CustomMining plugin;
    private final DataManager dataManager;
    private final LevelManager levelManager;
    
    public BlockBreakListener(CustomMining plugin) {
        this.plugin = plugin;
        this.dataManager = plugin.getDataManager();
        this.levelManager = plugin.getLevelManager();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Material blockType = event.getBlock().getType();
        
        // Load player data
        PlayerData data = dataManager.getPlayerData(player);
        int playerLevel = data.getLevel();
        
        // Check if player can mine this block
        int requiredLevel = levelManager.getRequiredLevel(blockType);
        
        if (!levelManager.canMineBlock(playerLevel, blockType)) {
            // Cancel the event - block won't break
            event.setCancelled(true);
            
            // Send actionbar message
            if (plugin.getConfig().getBoolean("actionbar.enabled", true)) {
                String message = plugin.getConfig().getString("messages.insufficient-level", 
                    "&cYou need Mining Level %required% to mine this block!");
                message = ChatColor.translateAlternateColorCodes('&', message)
                    .replace("%required%", String.valueOf(requiredLevel))
                    .replace("%current%", String.valueOf(playerLevel));
                
                player.spigot().sendMessage(ChatMessageType.ACTION_BAR, 
                    new TextComponent(message));
            }
            
            return;
        }
        
        // Get XP for this block
        int xpGain = levelManager.getXpForBlock(blockType);
        
        if (xpGain > 0) {
            long oldXp = data.getXp();
            int oldLevel = data.getLevel();
            
            // Add XP
            data.addXp(xpGain);
            
            // Calculate new level
            int newLevel = levelManager.calculateLevel(data.getXp());
            
            // Check for level up
            if (newLevel > oldLevel && newLevel <= 99) {
                data.setLevel(newLevel);
                handleLevelUp(player, newLevel);
            }
            
            // Show XP gain in actionbar
            if (plugin.getConfig().getBoolean("actionbar.show-xp-gain", true)) {
                long currentLevelXp = levelManager.getCurrentLevelXp(data.getXp(), data.getLevel());
                long xpForNextLevel = levelManager.getXpForNextLevel(data.getLevel());
                
                String xpMessage = ChatColor.GREEN + "+" + xpGain + " XP " + 
                    ChatColor.GRAY + "(" + currentLevelXp + "/" + xpForNextLevel + ")";
                
                player.spigot().sendMessage(ChatMessageType.ACTION_BAR, 
                    new TextComponent(xpMessage));
            }
        }
    }
    
    /**
     * Handle level up effects and messages
     */
    private void handleLevelUp(Player player, int newLevel) {
        // Send level up message
        String message = plugin.getConfig().getString("messages.level-up", 
            "&6&lMINING LEVEL UP! &e%level%");
        message = ChatColor.translateAlternateColorCodes('&', message)
            .replace("%level%", String.valueOf(newLevel));
        
        player.sendMessage(message);
        
        // Broadcast if enabled
        if (plugin.getConfig().getBoolean("levelup.broadcast", false)) {
            String broadcastMsg = ChatColor.GOLD + player.getName() + 
                ChatColor.YELLOW + " reached Mining Level " + 
                ChatColor.GOLD + newLevel + ChatColor.YELLOW + "!";
            plugin.getServer().broadcastMessage(broadcastMsg);
        }
        
        // Play sound
        if (plugin.getConfig().getBoolean("levelup.sound", true)) {
            String soundName = plugin.getConfig().getString("levelup.sound-type", "ENTITY_PLAYER_LEVELUP");
            try {
                Sound sound = Sound.valueOf(soundName);
                player.playSound(player.getLocation(), sound, 1.0f, 1.0f);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid sound type in config: " + soundName);
            }
        }
        
        // Spawn particles
        if (plugin.getConfig().getBoolean("levelup.particles", true)) {
            String particleName = plugin.getConfig().getString("levelup.particle-type", "VILLAGER_HAPPY");
            try {
                Particle particle = Particle.valueOf(particleName);
                player.getWorld().spawnParticle(particle, player.getLocation().add(0, 1, 0), 50, 0.5, 0.5, 0.5);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid particle type in config: " + particleName);
            }
        }
    }
    
    /**
     * Load player data when they join
     */
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        dataManager.loadPlayerData(event.getPlayer().getUniqueId());
    }
    
    /**
     * Save and unload player data when they quit
     */
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        dataManager.unloadPlayerData(event.getPlayer().getUniqueId());
    }
}
