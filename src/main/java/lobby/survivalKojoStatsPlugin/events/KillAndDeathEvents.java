package lobby.survivalKojoStatsPlugin.events;

import lobby.survivalKojoStatsPlugin.DBManager;
import lobby.survivalKojoStatsPlugin.SurvivalKojoStatsPlugin;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class KillAndDeathEvents implements Listener {
    DBManager db;

    public KillAndDeathEvents(SurvivalKojoStatsPlugin plugin){
        this.db = plugin.getDBManager();
    }
    @EventHandler
    public void onPlayerDeathEvent(PlayerDeathEvent event){
        Player dead = event.getEntity();
        Player killer = dead.getKiller();

        db.incrementStat(dead,"death");
        if(killer == null) return;
        db.incrementStat(killer,"kill");
    }
}
