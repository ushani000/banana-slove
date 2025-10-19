package game;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Help extends JFrame {
    private static final long serialVersionUID = 1L;

    public Help() {
        setTitle("Help");
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        
        ImageIcon backgroundIcon = new ImageIcon("images/helpback1.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage));
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);
        
        
        JLayeredPane layeredPane = getLayeredPane();
        layeredPane.add(backgroundLabel, Integer.valueOf(0)); 
        
        
        JPanel mainPanel = new JPanel(null);
        mainPanel.setOpaque(false);
        mainPanel.setBounds(0, 0, screenWidth, screenHeight);
        layeredPane.add(mainPanel, Integer.valueOf(1)); 

        // Back Button (top-left)
        JButton backButton = new JButton(new ImageIcon("5467806.png"));
        backButton.setBounds(20, 20, 50, 50);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(true);
        backButton.setFocusPainted(true);
        backButton.addActionListener(e -> {
            new MenuPage();
            dispose();
        });
        mainPanel.add(backButton);

       
        JLabel swagLabel = new JLabel(new ImageIcon("swag.png"));
        swagLabel.setBounds(screenWidth - 70, 20, 50, 50);
        mainPanel.add(swagLabel);

        
        RoundedPanel helpTitlePanel = new RoundedPanel(30);
        helpTitlePanel.setBackground(Color.RED);
        helpTitlePanel.setLayout(new BorderLayout());
        helpTitlePanel.setBounds(screenWidth / 2 - 100, 20, 200, 50);
        mainPanel.add(helpTitlePanel);

        JLabel helpTitleLabel = new JLabel("Help", SwingConstants.CENTER);
        helpTitleLabel.setForeground(Color.WHITE);
        helpTitleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        helpTitlePanel.add(helpTitleLabel, BorderLayout.CENTER);

        
        RoundedPanel yellowPanel = new RoundedPanel(40);
        yellowPanel.setBackground(Color.YELLOW);
        yellowPanel.setLayout(null);
        int yellowWidth = 1000;
        int yellowHeight = 500;
        yellowPanel.setBounds((screenWidth - yellowWidth) / 2, (screenHeight - yellowHeight) / 2, yellowWidth, yellowHeight);
        mainPanel.add(yellowPanel);

        
        RoundedPanel lightGreenPanel = new RoundedPanel(30);
        lightGreenPanel.setBackground(new Color(0x90, 0xEE, 0x90));
        lightGreenPanel.setLayout(new GridBagLayout());
        lightGreenPanel.setBounds(50, 50, yellowWidth - 100, yellowHeight - 100);
        yellowPanel.add(lightGreenPanel);

        
        JTextArea helpTextArea = new JTextArea();
        helpTextArea.setText(
        		"📌 Solve the given mathematical problems correctly within the time limit.\n\n" +
                        "📌 The game has Easy, Medium, and Hard levels.\n\n" +
                        "📌 Each level consists of 5 math questions: Addition, Subtraction, Division, and Multiplication.\n\n" +
                        "📌 Time Limits:\n" +
                        "   - 🟢 Easy Level: 50 seconds per question\n" +
                        "   - 🟠 Medium Level: 40 seconds per question\n" +
                        "   - 🔴 Hard Level: 30 seconds per question\n\n" +
                        "📌 Select the correct answer before the timer runs out.\n\n" +
                        "📌 You will get 5 attempts to solve a single question.\n\n" +
                        "📌 You will get points based on the number of attempts you make to solve the question.\n\n" +
                        "📌 If you manage to give the correct answer within 5 attempts, you will get points.If not, you will not get points.\n\n" +
                        "📌 Scoring System:\n" +
                        "   - ✅ Maximum score: 10 points per question\n" +
                        "   - ❌ 2 points deducted for each wrong attempt\n" +
                        "   - ➖ No points deducted for skipping a question\n\n" 
                        
                );


        // Set text area properties
        helpTextArea.setFont(new Font("SansSerif", Font.BOLD, 18));
        helpTextArea.setEditable(true);
        helpTextArea.setOpaque(true);
        helpTextArea.setWrapStyleWord(false);
        helpTextArea.setLineWrap(false);

        // Wrap the text area inside a scroll pane
        JScrollPane scrollPane = new JScrollPane(helpTextArea);
        scrollPane.setPreferredSize(new Dimension(700, 400));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Set layout and position
        lightGreenPanel.setLayout(new BorderLayout());
        lightGreenPanel.add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // Moved the RoundedPanel class outside the constructor
    static class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private int cornerRadius;

        public RoundedPanel(int cornerRadius) {
            super(null);
            this.cornerRadius = cornerRadius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Load custom font method
    private Font loadFugazFont(int size) {
        try {
            File fontFile = new File("fonts/FugazOne-Regular.ttf");
            return Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(Font.BOLD, size);
        } catch (FontFormatException | IOException e) {
            return new Font("SansSerif", Font.BOLD, size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Help::new);
    }
}
