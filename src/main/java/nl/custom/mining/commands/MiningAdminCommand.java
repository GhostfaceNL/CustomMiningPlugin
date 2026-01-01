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

public class MiningAdminCommand implements CommandExecutor {
    
    private final CustomMining plugin;
    private final DataManager dataManager;
    private final LevelManager levelManager;
    
    public MiningAdminCommand(CustomMining plugin) {
        this.plugin = plugin;
        this.dataManager = plugin.getDataManager();
        this.levelManager = plugin.getLevelManager();
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        if (!sender.hasPermission("custommining.admin")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
            return true;
        }
        
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /miningadmin <set|add|reset> <player> [amount]");
            return true;
        }
        
        String action = args[0].toLowerCase();
        Player target = Bukkit.getPlayer(args[1]);
        
        if (target == null) {
            String message = plugin.getConfig().getString("messages.player-not-found", "&cPlayer not found!");
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
            return true;
        }
        
        PlayerData data = dataManager.getPlayerData(target);
        
        switch (action) {
            case "set":
                if (args.length < 3) {
                    sender.sendMessage(ChatColor.RED + "Usage: /miningadmin set <player> <level>");
                    return true;
                }
                
                try {
                    int level = Integer.parseInt(args[2]);
                    if (level < 1 || level > 99) {
                        sender.sendMessage(ChatColor.RED + "Level must be between 1 and 99!");
                        return true;
                    }
                    
                    data.setLevel(level);
                    data.setXp(levelManager.getTotalXpForLevel(level));
                    dataManager.savePlayerData(target.getUniqueId());
                    
                    String message = plugin.getConfig().getString("messages.level-set", 
                        "&aSet %player%'s mining level to %level%");
                    message = ChatColor.translateAlternateColorCodes('&', message)
                        .replace("%player%", target.getName())
                        .replace("%level%", String.valueOf(level));
                    
                    sender.sendMessage(message);
                    target.sendMessage(ChatColor.GREEN + "Your mining level has been set to " + level);
                    
                } catch (NumberFormatException e) {
                    sender.sendMessage(ChatColor.RED + "Invalid level number!");
                }
                break;
                
            case "add":
                if (args.length < 3) {
                    sender.sendMessage(ChatColor.RED + "Usage: /miningadmin add <player> <xp>");
                    return true;
                }
                
                try {
                    long xp = Long.parseLong(args[2]);
                    int oldLevel = data.getLevel();
                    
                    data.addXp(xp);
                    int newLevel = levelManager.calculateLevel(data.getXp());
                    data.setLevel(newLevel);
                    
                    dataManager.savePlayerData(target.getUniqueId());
                    
                    String message = plugin.getConfig().getString("messages.xp-added", 
                        "&aAdded %amount% XP to %player%");
                    message = ChatColor.translateAlternateColorCodes('&', message)
                        .replace("%player%", target.getName())
                        .replace("%amount%", String.valueOf(xp));
                    
                    sender.sendMessage(message);
                    
                    if (newLevel > oldLevel) {
                        sender.sendMessage(ChatColor.YELLOW + target.getName() + 
                            " leveled up to level " + newLevel + "!");
                        target.sendMessage(ChatColor.GREEN + "You gained " + xp + 
                            " XP and are now level " + newLevel + "!");
                    } else {
                        target.sendMessage(ChatColor.GREEN + "You gained " + xp + " mining XP!");
                    }
                    
                } catch (NumberFormatException e) {
                    sender.sendMessage(ChatColor.RED + "Invalid XP amount!");
                }
                break;
                
            case "reset":
                data.setLevel(1);
                data.setXp(0);
                dataManager.savePlayerData(target.getUniqueId());
                
                String message = plugin.getConfig().getString("messages.reset-success", 
                    "&aReset %player%'s mining level");
                message = ChatColor.translateAlternateColorCodes('&', message)
                    .replace("%player%", target.getName());
                
                sender.sendMessage(message);
                target.sendMessage(ChatColor.YELLOW + "Your mining level has been reset!");
                break;
                
            default:
                sender.sendMessage(ChatColor.RED + "Usage: /miningadmin <set|add|reset> <player> [amount]");
                break;
        }
        
        return true;
    }
}
