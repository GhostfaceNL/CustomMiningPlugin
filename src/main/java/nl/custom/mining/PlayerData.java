package nl.custom.mining;

import java.util.UUID;

public class PlayerData {
    
    private final UUID uuid;
    private int level;
    private long xp;
    
    public PlayerData(UUID uuid) {
        this.uuid = uuid;
        this.level = 1;
        this.xp = 0;
    }
    
    public PlayerData(UUID uuid, int level, long xp) {
        this.uuid = uuid;
        this.level = level;
        this.xp = xp;
    }
    
    public UUID getUuid() {
        return uuid;
    }
    
    public int getLevel() {
        return level;
    }
    
    public void setLevel(int level) {
        this.level = Math.min(level, 99); // Cap at level 99
    }
    
    public long getXp() {
        return xp;
    }
    
    public void setXp(long xp) {
        this.xp = xp;
    }
    
    public void addXp(long amount) {
        this.xp += amount;
    }
}
