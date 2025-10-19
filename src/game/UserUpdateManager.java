package game;


import javax.swing.*;
import java.sql.*;

public class UserUpdateManager {
    public static boolean updateUser(String currentUsername, String newUsername, String newPassword) {
        if (newUsername.isEmpty() || newPassword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Fields cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validate username and password
        if (!newUsername.matches("^[A-Za-z0-9]{6,10}$")) {
            JOptionPane.showMessageDialog(null, "Username must be 6-10 characters long and include only letters and numbers.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (!newPassword.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,8}$")) {
            JOptionPane.showMessageDialog(null, "Password must be 6-8 characters long and include at least one lowercase letter, one uppercase letter, one number, and one special character (@#$%^&+=!).", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234")) {
                // Check if new username already exists
                PreparedStatement checkStmt = con.prepareStatement("SELECT COUNT(*) FROM players WHERE username = ?");
                checkStmt.setString(1, newUsername);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(null, "Username already taken. Choose another username.", "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }

                // Begin transaction
                con.setAutoCommit(false);

                // Update players table
                PreparedStatement updatePlayers = con.prepareStatement("UPDATE players SET username = ?, password = ? WHERE username = ?");
                updatePlayers.setString(1, newUsername);
                updatePlayers.setString(2, newPassword);
                updatePlayers.setString(3, currentUsername);
                updatePlayers.executeUpdate();

                // Update login_history table
                PreparedStatement updateLoginHistory = con.prepareStatement("UPDATE login_history SET username = ? WHERE username = ?");
                updateLoginHistory.setString(1, newUsername);
                updateLoginHistory.setString(2, currentUsername);
                updateLoginHistory.executeUpdate();

                // Update scores table
                PreparedStatement updateScores = con.prepareStatement("UPDATE scores SET username = ? WHERE username = ?");
                updateScores.setString(1, newUsername);
                updateScores.setString(2, currentUsername);
                updateScores.executeUpdate();

                // Commit transaction
                con.commit();
                con.setAutoCommit(true);

                JOptionPane.showMessageDialog(null, "User info updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
                return true;  // Update successful
            }
        } catch (ClassNotFoundException | SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Update failed due to an error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}

