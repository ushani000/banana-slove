package game;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class LevelsPage extends JFrame {
    private static final long serialVersionUID = 1L;

    public LevelsPage() {
        setTitle("Levels Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Load background image
        ImageIcon backgroundIcon = new ImageIcon("images/helpback1.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);
        
        
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);
        
        JLabel titleLabel = new JLabel("Levels");
        
        titleLabel.setFont(loadNosiferFont(60));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBounds(60, 80, 1162, 70); // Top center position
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        

        ImageIcon backIcon = new ImageIcon("images/back_.png");
        JButton backButton = new JButton(backIcon);
        backButton.setBounds(10, 10, 50, 50);
        backButton.setContentAreaFilled(true); 
        backButton.setBorderPainted(true);
        backButton.setFocusPainted(true);

        // Add action listener to go back to MenuPage
        backButton.addActionListener(e -> {
            new MenuPage();
            dispose();
        });
        
        JPanel buttonPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                
                // Enable anti-aliasing for smooth shadow edges
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                
                int shadowSize = 10; 
                g2.setColor(new Color(0, 0, 0, 80)); 
                g2.fillRoundRect(shadowSize, shadowSize, getWidth() - shadowSize, getHeight() - shadowSize, 30, 30);
            }
        };
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(400, 250, 400, 350);

        //
        buttonPanel.setLayout(null);
        buttonPanel.setOpaque(false);
        buttonPanel.setBounds(310, 150, 650, 435); 

        // Load hero image and place on left side
        ImageIcon heroIcon = new ImageIcon("images/hero.png");
        JLabel heroLabel = new JLabel(heroIcon);
        heroLabel.setBounds(30, 25, 350, 400); 
        buttonPanel.add(heroLabel);

        // Load font for buttons
        Font buttonFont = loadFugazFont(25);

        // Create Buttons
        JButton easyButton = createStyledButton("EASY", buttonFont);
        JButton mediumButton = createStyledButton("MEDIUM", buttonFont);
        JButton highButton = createStyledButton("HIGH", buttonFont);

        // Adjust button positions (Right side of yellow panel)
        easyButton.setBounds(400, 100, 200, 70);
        mediumButton.setBounds(400, 200, 200, 70);
        highButton.setBounds(400, 300, 200, 70);

        // Add buttons to yellow panel
        buttonPanel.add(easyButton);
        buttonPanel.add(mediumButton);
        buttonPanel.add(highButton);

        // Button Actions
        easyButton.addActionListener(e -> {
            setVisible(false);
            EasyLevel easy = new EasyLevel();
            easy.setVisible(true);
        });
        mediumButton.addActionListener(e -> {
            setVisible(false);
            MediumLevel medium = new MediumLevel();
            medium.setVisible(true);
        });
        highButton.addActionListener(e -> {
            setVisible(false);
            HardLevel hard = new HardLevel();
            hard.setVisible(true);
        });

        
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);
        layeredPane.setBounds(0, 0, 800, 600);
        layeredPane.add(backgroundLabel, Integer.valueOf(1)); 
        layeredPane.add(titleLabel, Integer.valueOf(2)); 
        layeredPane.add(buttonPanel, Integer.valueOf(3));
        layeredPane.add(backButton, Integer.valueOf(4)); // BACK BUTTON ADDED ON TOP

        setContentPane(layeredPane);
        setVisible(true);
    }

 // Create styled button with a red-to-yellow gradient
    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, Color.RED, // Red (top)
                                                           20, getHeight(), Color.YELLOW); // Yellow (bottom)
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());

                super.paintComponent(g);
            }
        };
        button.setFont(font);
        button.setForeground(Color.RED);
        button.setFocusPainted(true);
        button.setBorderPainted(true);
        button.setContentAreaFilled(false); // Disables default background painting
        return button;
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

    // Load Fugaz font for buttons
    private Font loadFugazFont(int size) {
        try {
            File fontFile = new File("fonts/FugazOne-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    // Load Sigmar font for title
    private Font loadSigmarFont(int size) {
        try {
            File fontFile = new File("fonts/SigmarOne-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LevelsPage::new);
    }
}
