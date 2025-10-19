package game;

import javax.swing.*;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.io.IOException;

public class HomePage extends JFrame {
    private static final long serialVersionUID = 1L;
    private JLabel titleLabel;
    private JButton startButton;
    private JPanel backgroundPanel;

    public HomePage() {
        setTitle("Banana Slove");
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setUndecorated(true);

        
        backgroundPanel = new JPanel() {
            private Image backgroundImage = new ImageIcon("images/bananamain.png").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);

        // Title Label
        titleLabel = new JLabel("Banana Slove", JLabel.CENTER);
        titleLabel.setFont(loadNosiferFont(60)); 
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setBounds(0, 100, getWidth(), 100); 

        
        startButton = new JButton("START") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(2, 2, getWidth(), getHeight(), 30, 30));

                g2.setColor(Color.BLACK);
                g2.setStroke(new BasicStroke(20));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 30, 30));

                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                
            }
        };
     
        startButton.setFont(new Font("SansSerif", Font.BOLD, 24));
        startButton.setForeground(Color.BLACK);
        startButton.setBackground(new Color(0xD1E54E));
        startButton.setFocusPainted(true);
        startButton.setBorder(BorderFactory.createEmptyBorder());

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginPage(); 
                dispose(); 
            }
        });

        
        backgroundPanel.add(titleLabel);
        backgroundPanel.add(startButton);

        
        setContentPane(backgroundPanel);
        setVisible(true);

        
        SwingUtilities.invokeLater(this::centerComponents);
    }

    private void centerComponents() {
        int frameWidth = getWidth();
        int frameHeight = getHeight();

        
        titleLabel.setBounds((frameWidth - 800) / 2, frameHeight / 4, 800, 100);
        startButton.setBounds((frameWidth - 200) / 2, (int) (frameHeight * 0.6), 200, 50);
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
        SwingUtilities.invokeLater(() -> new HomePage());
    }
}
