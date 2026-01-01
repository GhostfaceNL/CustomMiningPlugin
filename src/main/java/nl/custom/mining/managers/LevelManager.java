package nl.custom.mining.managers;

import nl.custom.mining.CustomMining;
import org.bukkit.Material;

public class LevelManager {
    
    private final CustomMining plugin;
    
    public LevelManager(CustomMining plugin) {
        this.plugin = plugin;
    }
    
    /**
     * Calculate XP required for a specific level
     * Uses exponential curve to make level 99 take a long time
     * Formula: XP = 100 * level^2.5
     */
    public long getXpForLevel(int level) {
        if (level <= 1) return 0;
        return (long) (100 * Math.pow(level, 2.5));
    }
    
    /**
     * Get total XP required to reach a level from level 1
     */
    public long getTotalXpForLevel(int level) {
        long total = 0;
        for (int i = 2; i <= level; i++) {
            total += getXpForLevel(i);
        }
        return total;
    }
    
    /**
     * Calculate what level a player should be based on their total XP
     */
    public int calculateLevel(long totalXp) {
        int level = 1;
        long xpAccumulated = 0;
        
        while (level < 99) {
            long xpForNextLevel = getXpForLevel(level + 1);
            if (xpAccumulated + xpForNextLevel > totalXp) {
                break;
            }
            xpAccumulated += xpForNextLevel;
            level++;
        }
        
        return level;
    }
    
    /**
     * Get XP value for mining a specific block
     */
    public int getXpForBlock(Material material) {
        String path = "xp-values." + material.name();
        return plugin.getConfig().getInt(path, 0);
    }
    
    /**
     * Get required mining level for a block
     */
    public int getRequiredLevel(Material material) {
        String path = "level-requirements." + material.name();
        return plugin.getConfig().getInt(path, 1);
    }
    
    /**
     * Check if player has sufficient level to mine a block
     */
    public boolean canMineBlock(int playerLevel, Material material) {
        int requiredLevel = getRequiredLevel(material);
        return playerLevel >= requiredLevel;
    }
    
    /**
     * Get XP needed for player's next level
     */
    public long getXpForNextLevel(int currentLevel) {
        if (currentLevel >= 99) return 0;
        return getXpForLevel(currentLevel + 1);
    }
    
    /**
     * Get current XP progress towards next level
     */
    public long getCurrentLevelXp(long totalXp, int currentLevel) {
        long xpForCurrentLevel = getTotalXpForLevel(currentLevel);
        return totalXp - xpForCurrentLevel;
    }
}
