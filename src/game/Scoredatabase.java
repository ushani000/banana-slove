package game;
import javax.swing.JOptionPane;
//import game.EasyLevel;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class Scoredatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/bananagame";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    // Save or update easy_score
    public static void saveEasyScore(String username, int score) {
        if (username == null || username.isEmpty()) {
            System.out.println("Error: No user is logged in.");
            return;
        }

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            // Check if user exists
            String checkUserQuery = "SELECT COUNT(*) FROM scores WHERE username = ?";
            try (PreparedStatement checkStmt = con.prepareStatement(checkUserQuery)) {
                checkStmt.setString(1, username);
                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                int count = rs.getInt(1);

                if (count > 0) {
                    // Update existing score
                    String updateQuery = "UPDATE scores SET easy_score = ? WHERE username = ?";
                    try (PreparedStatement updateStmt = con.prepareStatement(updateQuery)) {
                        updateStmt.setInt(1, score);
                        updateStmt.setString(2, username);
                        updateStmt.executeUpdate();
                    }
                } else {
                    // Insert new record
                    String insertQuery = "INSERT INTO scores (username, easy_score) VALUES (?, ?)";
                    try (PreparedStatement insertStmt = con.prepareStatement(insertQuery)) {
                        insertStmt.setString(1, username);
                        insertStmt.setInt(2, score);
                        insertStmt.executeUpdate();
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to save score: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

