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
import java.sql.SQLException;

public class RegisterPage extends JFrame {
    private static final long serialVersionUID = 1L;

    public RegisterPage() {
        setTitle("Register Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Load background image
        ImageIcon backgroundIcon = new ImageIcon("images/floginback1.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        
        //
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);

        // Centered Semi-transparent Panel
        JPanel registerPanel = new JPanel();
        registerPanel.setLayout(null);
        registerPanel.setBackground(new Color(255, 255, 204, 120));
        registerPanel.setBounds((int) (screenWidth * 0.3), (int) (screenHeight * 0.2), (int) (screenWidth * 0.44), (int) (screenHeight * 0.6));
        
        // Rounded border for panel
        registerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xFFD700), 3), 
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Title Label
        JLabel titleLabel = new JLabel("SIGNUP", JLabel.CENTER);
        titleLabel.setFont(loadNosiferFont(40));
        titleLabel.setForeground(new Color(0x2E8B00)); 
        titleLabel.setBounds((int) (registerPanel.getWidth() * 0.29), 10, 230, 50);
        registerPanel.add(titleLabel);

        // User Name Field
        JLabel userLabel = new JLabel("User Name:");
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        userLabel.setBounds(50, 80, 150, 30);
        registerPanel.add(userLabel);

        JTextField userTextField = new JTextField();
        userTextField.setBounds(280, 80, 230, 30);
        registerPanel.add(userTextField);
        
     
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        emailLabel.setBounds(50, 130, 150, 30);
        registerPanel.add(emailLabel);

        JTextField emailTextField = new JTextField();
        emailTextField.setBounds(280, 130, 230, 30);
        registerPanel.add(emailTextField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        passLabel.setBounds(50, 180, 150, 30);
        registerPanel.add(passLabel);

        JPasswordField passTextField = new JPasswordField();
        passTextField.setBounds(280, 180, 230, 30);
        registerPanel.add(passTextField);

        // Confirm Password Label & Field
        JLabel confirmPassLabel = new JLabel("Confirm Password:");
        confirmPassLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        confirmPassLabel.setBounds(50, 230, 230, 30);
        registerPanel.add(confirmPassLabel);

        JPasswordField confirmPassTextField = new JPasswordField();
        confirmPassTextField.setBounds(280, 230, 230, 30);
        registerPanel.add(confirmPassTextField);


        // Register Button
        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBackground(new Color(0x4CAF50)); // Green
        registerButton.setBounds(182, 300, 200, 50);
        registerPanel.add(registerButton);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userTextField.getText().trim();
                String email = emailTextField.getText().trim();
                String password = new String(passTextField.getPassword());
                String confirmPassword = new String(confirmPassTextField.getPassword());

                StringBuilder errors = new StringBuilder();

                
                if (!username.matches("^[A-Za-z0-9]{6,10}$")) {
                    errors.append("Username must be 6-10 characters long and include only letters and numbers.\n");
                }

                
                if (email.length() > 30 || !email.endsWith("@gmail.com")) {
                    errors.append("Email must be at most 30 characters and end with '@gmail.com'.\n");
                }

                
                if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,8}$")) {
                    errors.append("Password must be 6-8 characters long and include at least one lowercase letter, one uppercase letter, one number, and one special character (@#$%^&+=!).\n");
                }

                
                if (!password.equals(confirmPassword)) {
                    errors.append("Confirm Password must match the Password.\n");
                    
                }

                //message box
                if (errors.length() > 0) {
                    JOptionPane.showMessageDialog(null, errors.toString(), "Validation Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    
                    try {
                        
                        Class.forName("com.mysql.cj.jdbc.Driver");

                        
                        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bananagame", "root", "1234");
                             PreparedStatement stmt = con.prepareStatement("INSERT INTO players (username, email, password) VALUES (?, ?, ?)")) {

                            stmt.setString(1, username);
                            stmt.setString(2, email);
                            stmt.setString(3, password);  

                            int rowsAffected = stmt.executeUpdate();
                            if (rowsAffected > 0) {
                                JOptionPane.showMessageDialog(null, "Registered Successfully!");
                                new LoginPage(); 
                                dispose(); 
                            } else {
                                JOptionPane.showMessageDialog(null, "Registration failed. Please try again.");
                            }
                        }
                    } catch (ClassNotFoundException | SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Registration failed due to an error: " + ex.getMessage());
                    }
                }
            }
        });

        
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 800, 600);
        layeredPane.add(backgroundLabel, Integer.valueOf(1));
        layeredPane.add(registerPanel, Integer.valueOf(2));

        
        JButton backButton = new JButton(new ImageIcon("images.jpeg"));
        backButton.setBounds(20, 20, 50, 50);
        backButton.setBorderPainted(true);
        backButton.setContentAreaFilled(true);
        backButton.setFocusPainted(true);
        
        backButton.addActionListener(e -> {
            new LoginPage();
            dispose();
        });
        layeredPane.add(backButton, Integer.valueOf(3));
        

        setContentPane(layeredPane);
        setVisible(true);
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
        SwingUtilities.invokeLater(() -> new RegisterPage());
    }
}

