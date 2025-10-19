package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Delete extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public Delete() {
        setTitle("Delete Account");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new GridLayout(5, 4, 5, 8)); 

        // Back button at the top left corner
        JButton backButton = new JButton("Back");
        backButton.setBackground(Color.yellow);
        backButton.setForeground(Color.red);
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setPreferredSize(new Dimension(10, 30));
        add(backButton, BorderLayout.NORTH);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                new Profile();
                dispose(); 
            }
        });

       
        JLabel instructionLabel = new JLabel("Delete your account:", SwingConstants.CENTER);
        add(instructionLabel);

        
        usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder("Username"));
        add(usernameField);

        
        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));
        add(passwordField);

        
        JButton deleteButton = new JButton("Delete Account");
        deleteButton.setBackground(Color.red);
        deleteButton.setForeground(Color.white);
        add(deleteButton);

        
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAccount();
            }
        });

        setVisible(true);
    }

    // Method to delete account
    private void deleteAccount() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Both fields are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234");

            
            PreparedStatement checkStmt = con.prepareStatement("SELECT * FROM players WHERE username = ? AND password = ?");
            checkStmt.setString(1, username);
            checkStmt.setString(2, password);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                
                PreparedStatement deleteScores = con.prepareStatement("DELETE FROM scores WHERE username = ?");
                deleteScores.setString(1, username);
                deleteScores.executeUpdate();

                PreparedStatement deleteUser = con.prepareStatement("DELETE FROM players WHERE username = ?");
                deleteUser.setString(1, username);
                int rowsAffected = deleteUser.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Account deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    new Profile();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Deletion failed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
            con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Delete::new);
    }
}

