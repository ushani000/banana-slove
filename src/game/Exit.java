package game;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Exit extends JFrame {
    private static final long serialVersionUID = 1L;

    public Exit() {
        setTitle("Exit");
        setSize(750, 415);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Background color for the main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 0, 750, 415);
        mainPanel.setBackground(new Color(34, 139, 34)); // Dark Green
        add(mainPanel);

        // Load custom font
        Font fugazFont = loadFugazFont(30);

        // Title Label: "Level is Completed"
        JLabel titleLabel = new JLabel("Level is Completed!", JLabel.CENTER);
        titleLabel.setFont(fugazFont.deriveFont(Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(150, 20, 450, 50);
        mainPanel.add(titleLabel);

        // Button Panel (transparent)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(175, 100, 400, 250);
        mainPanel.add(buttonPanel);

        // Buttons
        JButton replayButton = createStyledButton("REPLAY", fugazFont);
        JButton scoreButton = createStyledButton("SCORE", fugazFont);
        JButton exitButton = createStyledButton("EXIT", fugazFont);

        // Set button positions
        replayButton.setBounds(75, 10, 250, 60);
        scoreButton.setBounds(75, 90, 250, 60);
        exitButton.setBounds(75, 170, 250, 60);

        // Add buttons to panel
        buttonPanel.add(replayButton);
        buttonPanel.add(scoreButton);
        buttonPanel.add(exitButton);

        // ActionListeners for buttons
        replayButton.addActionListener(e -> {
            new LevelsPage();
            dispose();
        });

        scoreButton.addActionListener(e -> {
            new ScorePage();
            dispose();
        });

        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        setVisible(true);
    }

    // Method to create styled buttons with a gradient effect
    private JButton createStyledButton(String text, Font font) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, new Color(78, 199, 62), // Green (top)
                        0, getHeight(), new Color(255, 223, 0)); // Yellow (bottom)
                g2.setPaint(gradient);
                g2.fillRect(0, 0, getWidth(), getHeight());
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

    // Load custom font
    private Font loadFugazFont(int size) {
        try {
            File fontFile = new File("fonts/FugazOne-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Exit::new);
    }
}
