package game;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MenuPage extends JFrame {
    private static final long serialVersionUID = 1L;

    public MenuPage() {
        setTitle("Menu Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Load background image
        ImageIcon backgroundIcon = new ImageIcon("images/menuback1.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        
        //
        JLabel backgroundLabel = new JLabel(backgroundIcon);        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // Fully transparent
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(400, 250, 400, 350);

       
        // Load custom font
        Font fugazFont = loadFugazFont(30);

        // Create Buttons
        JButton startButton = createStyledButton("START", fugazFont);
        JButton helpButton = createStyledButton("HELP", fugazFont);
        JButton settingsButton = createStyledButton("SETTINGS", fugazFont);

        // Set bounds for each button manually
        startButton.setBounds(125, 10, 250, 60); 
        helpButton.setBounds(125, 120, 250, 60);  
        settingsButton.setBounds(125, 230, 250, 60); 

        // Add Buttons to Panel
        buttonPanel.add(startButton);
        buttonPanel.add(helpButton);
        buttonPanel.add(settingsButton);

        startButton.addActionListener(e -> {
            new LevelsPage();
            dispose(); 
        });

       
        helpButton.addActionListener(e -> {
            new Help();
            dispose(); 
        });

        
        settingsButton.addActionListener(e -> {
            new Settings();
            dispose(); 
        });

       
        JLabel titleLabel = new JLabel("MENU", JLabel.CENTER);
        titleLabel.setFont(loadNosiferFont(60));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBounds(60, 120, 1162, 70); // Top center position
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        ImageIcon backIcon = new ImageIcon("images/back_.png");
        JButton backButton = new JButton(backIcon);
        backButton.setBounds(10, 10, 50, 50); 
        backButton.setContentAreaFilled(true); 
        backButton.setBorderPainted(true);
        backButton.setFocusPainted(true);

       
        backButton.addActionListener(e -> {
            new RegisterPage();
            dispose();
        });
        
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setLayout(null); 
        layeredPane.setBounds(0, 0, 800, 600);
        layeredPane.add(backgroundLabel, Integer.valueOf(1));
        layeredPane.add(buttonPanel, Integer.valueOf(2));
        layeredPane.add(titleLabel, Integer.valueOf(3));
        layeredPane.add(backButton, Integer.valueOf(4)); 

        setContentPane(layeredPane);
        setVisible(true);
    }
    
    
    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                if (getModel().isArmed()) {
                    g.setColor(new Color(255, 223, 0)); 
                } else {
                    Graphics2D g2 = (Graphics2D) g;
                    GradientPaint gradient = new GradientPaint(0, 0, new Color(78, 199, 62), // Green (top)
                                                               0, getHeight(), new Color(255, 223, 0)); // Yellow (bottom)
                    g2.setPaint(gradient);
                    g2.fillRect(0, 0, getWidth(), getHeight());
                }
                super.paintComponent(g);
            }
        };
        button.setFont(font);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false); 
        return button;
    }

    // Load custom font method (you can modify this according to your font preference)
    private Font loadFugazFont(int size) {
        try {
            File fontFile = new File("fonts/FugazOne-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    // Load Nosifer font
    private Font loadNosiferFont(int size) {
        try {
            File fontFile = new File("fonts/NosiferCaps-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuPage::new);
    }
}



