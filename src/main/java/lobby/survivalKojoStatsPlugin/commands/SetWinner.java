package lobby.survivalKojoStatsPlugin.commands;

import lobby.survivalKojoStatsPlugin.DBManager;
import lobby.survivalKojoStatsPlugin.SurvivalKojoStatsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;


public class SetWinner implements CommandExecutor {

    DBManager db;
    public SetWinner(SurvivalKojoStatsPlugin plugin){
        this.db = plugin.getDBManager();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if(command.getName().equals("setWinner")){
            if(args.length == 0)return false;
            ScoreboardManager scoreboardManager = Bukkit.getScoreboardManager();
            Scoreboard scoreboard = scoreboardManager.getMainScoreboard();

            Team winnerTeam = scoreboard.getTeam(args[0]);

            if(winnerTeam == null)return false;
            for(Player player : Bukkit.getOnlinePlayers()){
                Team team = player.getScoreboard().getPlayerTeam(player);
                if(team != null && team.equals(winnerTeam)){
                    db.incrementStat(player,"win");
                }else if (team != null){
                        db.incrementStat(player,"lose");
                }
            }
            return true;
        }
        return false;
    }
}
