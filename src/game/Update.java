package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update extends JFrame {
    private JTextField currentPasswordField;
    private JTextField newPasswordField;
    private JTextField confirmPasswordField;

    public Update() {
        setTitle("Update Password");
        setSize(400, 300);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(0xFFD700)); 

        // Topic label
        JLabel topicLabel = new JLabel("Update Your Password");
        topicLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        topicLabel.setBounds(100, 10, 200, 30);
        add(topicLabel);

        // Current Password label & field
        JLabel currentPasswordLabel = new JLabel("Current Password:");
        currentPasswordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        currentPasswordLabel.setBounds(50, 50, 150, 30);
        add(currentPasswordLabel);

        currentPasswordField = new JPasswordField();
        currentPasswordField.setBounds(180, 50, 150, 30);
        add(currentPasswordField);

        // New Password label & field
        JLabel newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        newPasswordLabel.setBounds(50, 100, 150, 30);
        add(newPasswordLabel);

        newPasswordField = new JPasswordField();
        newPasswordField.setBounds(180, 100, 150, 30);
        add(newPasswordField);

        // Confirm Password label & field
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        confirmPasswordLabel.setBounds(50, 150, 150, 30);
        add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(180, 150, 150, 30);
        add(confirmPasswordField);

        // OK button
        JButton okButton = new JButton("OK");
        okButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        okButton.setBounds(130, 200, 120, 40);
        okButton.setBackground(Color.GREEN);
        add(okButton);

        // Add ActionListener to update password
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updatePassword();
            }
        });

        // Back button
        ImageIcon backIcon = new ImageIcon("images/back_.png");
        JButton backButton = new JButton(backIcon);         backButton.setBounds(10, 10, 40, 40); 
        backButton.setBackground(new Color(0xFFD700)); 
        backButton.setBorderPainted(false); 
        backButton.setFocusPainted(false); 
        add(backButton);

        // Add action listener for back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goBackToProfilePage(); 
            }
        });

        setVisible(true);
    }



    //private void updatePassword() {
       // String currentPassword = new String(currentPasswordField.getPassword());
        //String newPassword = new String(newPasswordField.getPassword());
        //String confirmPassword = new String(confirmPasswordField.getPassword());

        if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "New Password and Confirm Password do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Simulate checking the current password (replace this with database check logic)
        boolean isCurrentPasswordCorrect = true; // Placeholder, change logic to check against stored password

        if (isCurrentPasswordCorrect) {
            // Update the password in the database (replace with your actual DB update logic)
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234");
                     PreparedStatement stmt = con.prepareStatement("UPDATE players SET password = ? WHERE password = ?")) {

                    //stmt.setString(1, newPassword);
                    //stmt.setString(2, currentPassword); // Assuming current password is the correct one
                    int rowsAffected = stmt.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "Password updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        dispose(); // Close the update page
                    } else {
                        JOptionPane.showMessageDialog(this, "Error updating password. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Current password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //private void goBackToProfilePage() {
        Profile profilePage = new Profile(); 
        profilePage.setVisible(true);
        dispose(); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Update::new);
    }
}


