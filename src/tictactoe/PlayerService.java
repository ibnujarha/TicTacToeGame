package tictactoe;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class PlayerService {
    public Player login(String username, String password) {
        String sql = "SELECT * FROM players WHERE username = ? AND password = ?";
        
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                int id = rs.getInt("id");
                String uname = rs.getString("username");
                int wins = rs.getInt("wins");
                int losses = rs.getInt("losses");
                int draws = rs.getInt("draws");
                int score = rs.getInt("score");
                
                return new Player(id, uname, wins, losses, draws, score);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return null;
    }

    public void updateStatistics(Player player, String result) {
        System.out.println("MASUK updateStatistics");
        int additionalScore = 0;
        String sql = "";

        if (result.equalsIgnoreCase("WIN")) {
            additionalScore = 10;
            sql = "UPDATE players SET wins = wins + 1, score = score + ? WHERE id = ?";
        
        } else if (result.equalsIgnoreCase("LOSE")) {
            additionalScore = 0;
            sql = "UPDATE players SET losses = losses + 1, score = score + ? WHERE id = ?";
        
        } else if (result.equalsIgnoreCase("DRAW")) {
            additionalScore = 3;
            sql = "UPDATE players SET draws = draws + 1, score = score + ? WHERE id = ?";
        }

        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
        
            stmt.setInt(1, additionalScore);
            stmt.setInt(2, player.getId());
        
            int rows = stmt.executeUpdate();
            
            if (result.equalsIgnoreCase("WIN")) {
                player.setWins(player.getWins() + 1);
                player.setScore(player.getScore() + 10);
                
            } else if (result.equalsIgnoreCase("LOSE")) {
                player.setLosses(player.getLosses() + 1);
                
            } else if (result.equalsIgnoreCase("DRAW")) {
                player.setDraws(player.getDraws() + 1);
                player.setScore(player.getScore() + 3);
            }
            
            System.out.println("Rows Update = " + rows);
            System.out.println("Player ID = " + player.getId());
            System.out.println("Username = " + player.getUsername());
            System.out.println("Result = " + result);
        
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Player> getTopFiveScorers() {
        ArrayList<Player> player = new ArrayList<>();
        String sql = "SELECT * FROM players ORDER BY score DESC, wins DESC LIMIT 5";
    
        try {
            Connection conn = DatabaseManager.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
        
            while (rs.next()) {
                player.add(new Player(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getInt("wins"),
                    rs.getInt("losses"),
                    rs.getInt("draws"),
                    rs.getInt("score")
                ));    
            }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return player;
    }
}
