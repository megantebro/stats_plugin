package lobby.survivalKojoStatsPlugin;

import org.bukkit.entity.Player;

import java.util.UUID;

public class PlayerData {
    public String name;
    public UUID uuid;
    public Integer killCount;
    public Integer deathCount;
    public Integer winCount;
    public Integer loseCount;

    public PlayerData(Player player,Integer killCount,Integer deathCount,Integer winCount, Integer loseCount){
        this.name = player.getName();
        this.uuid = player.getUniqueId();
        this.killCount = killCount;
        this.loseCount = loseCount;
        this.deathCount = deathCount;
        this.winCount = winCount;
    }
}
