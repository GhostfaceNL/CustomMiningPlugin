package nl.custom.mining.commands;

import nl.custom.mining.CustomMining;
import nl.custom.mining.PlayerData;
import nl.custom.mining.managers.DataManager;
import nl.custom.mining.managers.LevelManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MiningLevelCommand implements CommandExecutor {
    
    private final CustomMining plugin;
    private final DataManager dataManager;
    private final LevelManager levelManager;
    
    public MiningLevelCommand(CustomMining plugin) {
        this.plugin = plugin;
        this.dataManager = plugin.getDataManager();
        this.levelManager = plugin.getLevelManager();
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        // Check other player's level
        if (args.length == 1) {
            Player target = Bukkit.getPlayer(args[0]);
            
            if (target == null) {
                String message = plugin.getConfig().getString("messages.player-not-found", "&cPlayer not found!");
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
                return true;
            }
            
            PlayerData data = dataManager.getPlayerData(target);
            long currentLevelXp = levelManager.getCurrentLevelXp(data.getXp(), data.getLevel());
            long xpForNextLevel = levelManager.getXpForNextLevel(data.getLevel());
            
            String message = plugin.getConfig().getString("messages.check-other", 
                "&6%player%'s Mining Level: &e%level% &7(%xp%/%required_xp% XP)");
            message = ChatColor.translateAlternateColorCodes('&', message)
                .replace("%player%", target.getName())
                .replace("%level%", String.valueOf(data.getLevel()))
                .replace("%xp%", String.valueOf(currentLevelXp))
                .replace("%required_xp%", String.valueOf(xpForNextLevel));
            
            sender.sendMessage(message);
            return true;
        }
        
        // Check own level
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only players can use this command!");
            return true;
        }
        
        Player player = (Player) sender;
        PlayerData data = dataManager.getPlayerData(player);
        
        long currentLevelXp = levelManager.getCurrentLevelXp(data.getXp(), data.getLevel());
        long xpForNextLevel = levelManager.getXpForNextLevel(data.getLevel());
        
        String message = plugin.getConfig().getString("messages.check-level", 
            "&6Mining Level: &e%level% &7(%xp%/%required_xp% XP)");
        message = ChatColor.translateAlternateColorCodes('&', message)
            .replace("%level%", String.valueOf(data.getLevel()))
            .replace("%xp%", String.valueOf(currentLevelXp))
            .replace("%required_xp%", String.valueOf(xpForNextLevel));
        
        player.sendMessage(message);
        
        // Show some helpful info
        if (data.getLevel() < 99) {
            player.sendMessage(ChatColor.GRAY + "Total XP: " + ChatColor.WHITE + data.getXp());
            player.sendMessage(ChatColor.GRAY + "XP to next level: " + ChatColor.WHITE + 
                (xpForNextLevel - currentLevelXp));
        } else {
            player.sendMessage(ChatColor.GOLD + "You've reached max level!");
        }
        
        return true;
    }
}
