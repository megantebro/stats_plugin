package lobby.survivalKojoStatsPlugin.commands;

import lobby.survivalKojoStatsPlugin.DBManager;
import lobby.survivalKojoStatsPlugin.PlayerData;
import lobby.survivalKojoStatsPlugin.SurvivalKojoStatsPlugin;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;


public class StatsCommand implements CommandExecutor {
    DBManager db;

    public StatsCommand(SurvivalKojoStatsPlugin plugin){
        this.db = plugin.getDBManager();
    }


    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if(command.getName().equals("stats")){
            if(args.length == 0){
                if(!(commandSender instanceof Player player))return false;
                PlayerData playerData = db.getPlayerData(player);
                sendMessage(playerData,commandSender);
                return true;
            }else {
                Player player = Bukkit.getPlayer(args[0]);
                if(player == null)return false;

                PlayerData playerData = db.getPlayerData(player);
                sendMessage(playerData,commandSender);
            }
        }
        return false;
    }

    public void sendMessage(PlayerData playerData,CommandSender commandSender){
        Integer kpd;
        Integer winRate;
        if(playerData.deathCount == 0 ){
            kpd = playerData.killCount;
        }else{
            kpd = playerData.killCount / playerData.deathCount;
        }

        if(playerData.loseCount == 0){
            winRate = playerData.winCount;
        }else{
            winRate = playerData.winCount / playerData.loseCount;
        }
        commandSender.sendMessage(String.format(
                """
                --- Stats ---
                キル数: %d
                死亡数: %d
                K/D  : %d
                勝利数: %d
                敗北数: %d
                勝率 : %d
                """,
                playerData.killCount,
                playerData.deathCount,
                kpd,
                playerData.winCount,
                playerData.loseCount,
                winRate

        ));
    }
}
