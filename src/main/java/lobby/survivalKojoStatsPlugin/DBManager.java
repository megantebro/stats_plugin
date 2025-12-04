package lobby.survivalKojoStatsPlugin;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.sql.*;
import java.util.UUID;

public class DBManager {
    private Connection connection;
    private final String url;

    public DBManager(String filePath){
        this.url = "jdbc:sqlite:" + filePath;
    }

    public void connect() throws SQLException {
        if(connection != null && !connection.isClosed()) return;
        connection = DriverManager.getConnection(url);
    }

    public void disconnect() throws SQLException {
        if(connection != null && !connection.isClosed()){
            connection.close();
        }
    }

    public Connection getConnection(){
        return connection;
    }

    public void incrementStat(Player player, String column) {
        UUID uuid = player.getUniqueId();
        String sql = """
        INSERT INTO player_data (uuid,player_name,kill,death,win,lose)
        VALUES (?, ?, 0, 0, 0, 0)
        ON CONFLICT(uuid) DO UPDATE SET %s = %s + 1
        """.formatted(column, column);

        try (PreparedStatement ps = this.getConnection().prepareStatement(sql)) {
            ps.setString(1, uuid.toString());
            ps.setString(2,player.getName());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PlayerData getPlayerData(Player player){
        UUID uuid = player.getUniqueId();
        String sql = """
                SELECT * FROM player_data
                WHERE uuid = ?
                """;
        try(PreparedStatement ps = this.getConnection().prepareStatement(sql)){
            ps.setString(1,uuid.toString());
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                player = Bukkit.getPlayer(uuid);
                Integer win = rs.getInt("win");
                Integer lose = rs.getInt("lose");
                Integer kill = rs.getInt("kill");
                Integer death = rs.getInt("death");
                return new PlayerData(player,kill,death,win,lose);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }



}
