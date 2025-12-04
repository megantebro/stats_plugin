package lobby.survivalKojoStatsPlugin;

import lobby.survivalKojoStatsPlugin.commands.SetWinner;
import lobby.survivalKojoStatsPlugin.commands.StatsCommand;
import lobby.survivalKojoStatsPlugin.events.KillAndDeathEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public final class SurvivalKojoStatsPlugin extends JavaPlugin {

    private DBManager db;

    @Override
    public void onEnable() {
        // Plugin startup logic
        File dbFile = new File(getDataFolder(),"data.db");
        if(!dbFile.getParentFile().exists()) dbFile.getParentFile().mkdirs();

        db = new DBManager(dbFile.getAbsolutePath());
        try {
            db.connect();
            getLogger().info("SQLiteに接続しました");
            createTables();
        } catch (Exception e) {
           e.printStackTrace();
        }
        getServer().getPluginCommand("setWinner").setExecutor(new SetWinner(this));
        getServer().getPluginCommand("stats").setExecutor(new StatsCommand(this));
        getServer().getPluginManager().registerEvents(new KillAndDeathEvents(this),this);
    }

    private void createTables(){
        String sql = "CREATE TABLE IF NOT EXISTS player_data (" +
                     "player_name TEXT," +
                     "uuid TEXT PRIMARY KEY," +
                     "kill INTEGER," +
                     "death INTEGER," +
                     "win INTEGER," +
                     "lose INTEGER" +
                     ");";

        try(PreparedStatement ps = db.getConnection().prepareStatement(sql)){
            ps.executeUpdate();
            getLogger().info("テーブル作成完了");
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        try {
            db.disconnect();
        } catch (Exception ignored) {}
    }

    public DBManager getDBManager(){
        return db;
    }



}
