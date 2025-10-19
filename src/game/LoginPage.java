package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.FontFormatException;

public class LoginPage extends JFrame {
	public static String currentUser; 
    public static String loggedInUser = null; 
    private static final long serialVersionUID = 1L;
    private JTextField userTextField;
    private JPasswordField passTextField;
    
    public LoginPage() {
        setTitle("Login Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Load and scale background image
        ImageIcon backgroundIcon = new ImageIcon("images/floginback1.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);

        // JLabel for background image
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);

        // Login Panel setup
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setOpaque(true);
        loginPanel.setBounds(388, 180, 500, 350);
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xFFD700), 3), // Yellow border
                BorderFactory.createEmptyBorder(15, 15, 15, 15) // Padding
        ));
        loginPanel.setBackground(new Color(255, 255, 204, 180)); // Transparent Yellowish color (RGBA)

        // Title Label with Black Outline
        JLabel titleLabel = new JLabel("LOGIN", JLabel.CENTER);
        titleLabel.setFont(loadNosiferFont(40));
        titleLabel.setForeground(new Color(0x2E8B00)); // Dark Green
        titleLabel.setBounds(150, 10, 200, 50);
        titleLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        loginPanel.add(titleLabel);

        // Username Label & Field
        JLabel userLabel = new JLabel("User Name:");
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        userLabel.setForeground(Color.BLACK);
        userLabel.setBounds(50, 80, 150, 30);
        loginPanel.add(userLabel);

        userTextField = new JTextField();
        userTextField.setBounds(200, 80, 230, 30);
        loginPanel.add(userTextField);

        // Password Label & Field
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        passLabel.setForeground(Color.BLACK);
        passLabel.setBounds(50, 140, 150, 30);
        loginPanel.add(passLabel);

        passTextField = new JPasswordField();
        passTextField.setBounds(200, 140, 230, 30);
        loginPanel.add(passTextField);

        // Login Button
        JButton loginButton = new JButton("Login");
        styleButton(loginButton);
        loginButton.setBounds(150, 200, 200, 50);
        loginPanel.add(loginButton);

        // Register Button
        JButton registerButton = new JButton("Register");
        styleButton(registerButton);
        registerButton.setBounds(150, 270, 200, 50);
        loginPanel.add(registerButton);

        // Action for Login Button
        loginButton.addActionListener(e -> loginUser(userTextField.getText().trim(), new String(passTextField.getPassword())));

        // Action for Register Button
        registerButton.addActionListener(e -> {
            new RegisterPage(); 
            dispose(); 
        });

        // Layered Pane
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(screenWidth, screenHeight));
        layeredPane.add(backgroundLabel, Integer.valueOf(0));
        layeredPane.add(loginPanel, Integer.valueOf(1));
        setContentPane(layeredPane);
        pack();
        setVisible(true);
    }

    private void loginUser(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234")) {
                String query = "SELECT * FROM players WHERE username = ? AND password = ?";
                try (PreparedStatement stmt = con.prepareStatement(query)) {
                    stmt.setString(1, username);
                    stmt.setString(2, password);
                    try (ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(this, "Login Successful!");
                            currentUser = username; // Store the logged-in username globally
                            loggedInUser = username; 
                            logLoginAttempt(username, "Successful");
                            new MenuPage(); 
                            dispose(); 
                        } else {
                            JOptionPane.showMessageDialog(this, "Invalid credentials! If you are not registered, register first.", "Error", JOptionPane.ERROR_MESSAGE);
                            logLoginAttempt(username, "Failed");
                        }
                    }
                }
            }
        } catch (ClassNotFoundException | SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Login failed due to an error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void logLoginAttempt(String username, String status) {
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234")) {
            String insertLog = "INSERT INTO login_history (username, status) VALUES (?, ?)";
            try (PreparedStatement logStmt = con.prepareStatement(insertLog)) {
                logStmt.setString(1, username);
                logStmt.setString(2, status);
                logStmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 20));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0x4CAF50));
        button.setBorder(BorderFactory.createLineBorder(new Color(0xFFD700), 3));
        button.setFocusPainted(false);
    }

    private Font loadNosiferFont(int size) {
        try {
            File fontFile = new File("fonts/NosiferCaps-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}

 
