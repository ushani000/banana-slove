package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.*;
import java.util.prefs.Preferences;

public class Settings extends JFrame {
	private Image backgroundImage;
    private static final long serialVersionUID = 1L;
    private static final Preferences prefs = Preferences.userNodeForPackage(Settings.class);
    
    // Define colors
    
    private static final Color MAIN_BACKGROUND = new Color(0x32, 0x72, 0x41); // #327241
    private static final Color SETTINGS_BG = new Color(0xE8, 0x4B, 0x20);     // #E84B20
    private static final Color SETTINGS_TEXT = new Color(0xFA, 0xDC, 0x32);   // #FADC32
    private static final Color TOGGLE_BG = new Color(0x90, 0xEE, 0x90);       // Light green
    private static final Color TOGGLE_TEXT = new Color(0x00, 0x64, 0x00);     // Dark green
    private static final Color DARK_ORANGE = new Color(0xFF, 0x8C, 0x00);     // #FF8C00
    private static final Color RED_BUTTON = Color.RED;
    private static final Color WHITE_TEXT = Color.WHITE;
    private static final Color BLACK = Color.BLACK;
    
    private boolean musicOn;

    public Settings() {
        setTitle("Settings");
        setSize(1500, 832);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
// 1. Main Background Panel
        JPanel mainPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                try {
                    // Set the background image
                    Image background = javax.imageio.ImageIO.read(new File("images/settingsback1.jpg"));
                   
                    // Scale the image to fill the entire panel
                    g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        getContentPane().add(mainPanel);
        

        // Added mainPanel1 to mainPanel
        JPanel mainPanel1 = new JPanel(null);
        mainPanel1.setBounds(0, 0, 1500, 832);
        mainPanel1.setOpaque(false); 
        mainPanel.add(mainPanel1);
        

 
        JButton backButton = new JButton(new ImageIcon("5467806.png"));
        backButton.setBounds(20, 20, 50, 50);

        
        backButton.setBackground(Color.BLACK);
        backButton.setOpaque(true);
        backButton.setContentAreaFilled(true);
        backButton.setBorderPainted(true);
        backButton.setFocusPainted(true);

        // Action: go to MenuPage
        backButton.addActionListener(e -> {
            new MenuPage();
            dispose();
        });

        // Add the button to your main panel or frame
        mainPanel1.add(backButton);

        JLabel settingsLabel = new JLabel("Settings", SwingConstants.CENTER);
        settingsLabel.setOpaque(true);
        settingsLabel.setBackground(SETTINGS_BG);
        settingsLabel.setForeground(SETTINGS_TEXT);
        settingsLabel.setFont(new Font("SansSerif", Font.BOLD, 40));
        settingsLabel.setBounds(520, 50, 200, 50);
        mainPanel1.add(settingsLabel);

        // Yellow Panel
        JPanel yellowPanel = new JPanel(new GridBagLayout());
        yellowPanel.setBounds(390, 200, 500, 300);
        yellowPanel.setBackground(SETTINGS_TEXT); 
        yellowPanel.setOpaque(true); 
        mainPanel1.add(yellowPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 15);
        

        JLabel soundLabel = new JLabel("Sound:");
        soundLabel.setFont(new Font("SansSerif", Font.BOLD, 50));
        soundLabel.setForeground(SETTINGS_BG); // #E84B20

        RoundedToggleButton soundOn = new RoundedToggleButton("ON", 20);
        RoundedToggleButton soundOff = new RoundedToggleButton("OFF", 20);
        addToggleBehavior(soundOn, soundOff);
        
        
        boolean soundEffectsOn = Settings.isSoundEffectsEnabled(); // Load saved preference

        if (soundEffectsOn) {
            soundOn.setSelected(true);
        } else {
            soundOff.setSelected(true);
        }

        soundOn.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                Settings.setSoundEffectsEnabled(true); 
            }
        });

        soundOff.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                Settings.setSoundEffectsEnabled(false); 
            }
        });
       
        gbc.gridx = 0;
        gbc.gridy = 0;
        yellowPanel.add(soundLabel, gbc);
        gbc.gridx = 1;
        yellowPanel.add(soundOn, gbc);
        gbc.gridx = 2;
        yellowPanel.add(soundOff, gbc);
        
        
        soundEffectsOn = isSoundEffectsEnabled();
        if (soundEffectsOn) {
            soundOn.setSelected(true);
        } else {
            soundOff.setSelected(true);
        }

        soundOn.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                setSoundEffectsEnabled(true);
            }
        });

        soundOff.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                setSoundEffectsEnabled(false);
            }
        });

        JLabel musicLabel = new JLabel("Music:");
        musicLabel.setFont(new Font("SansSerif", Font.BOLD, 50));
        musicLabel.setForeground(SETTINGS_BG);

        RoundedToggleButton musicOnButton = new RoundedToggleButton("ON", 20);
        RoundedToggleButton musicOffButton = new RoundedToggleButton("OFF", 20);
        addToggleBehavior(musicOnButton, musicOffButton);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        yellowPanel.add(musicLabel, gbc);
        
        gbc.gridx = 1;
        yellowPanel.add(musicOnButton, gbc);
        
        gbc.gridx = 2;
        yellowPanel.add(musicOffButton, gbc);
        
        musicOn = isMusicEnabled();
        if (musicOn) {
            musicOnButton.setSelected(true);
        } else {
            musicOffButton.setSelected(true);
        }

        musicOnButton.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                setMusicEnabled(true);
                playMusic();
            }
        });

        musicOffButton.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                setMusicEnabled(false);
                stopMusic();
            }
        });
        
        setVisible(true);
    }
    //so
 // Preferences for Sound Effects
    public static boolean isSoundEffectsEnabled() {
        return prefs.getBoolean("soundEffectsEnabled", true);
    }

    public static void setSoundEffectsEnabled(boolean enabled) {
        prefs.putBoolean("soundEffectsEnabled", enabled);
    }
    //so

    public static boolean isMusicEnabled() {
        return prefs.getBoolean("musicEnabled", true);
    }

    public static void setMusicEnabled(boolean enabled) {
        prefs.putBoolean("musicEnabled", enabled);
    }
    
    private static Clip musicClip;
    
    private void playMusic() {
        if (musicOn) {
            try {
                File musicFile = new File("sounds/loop6.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void stopMusic() {
        try {
            Clip clip = AudioSystem.getClip();
            if (clip.isRunning()) {
                clip.stop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //so
 // Play Sound Effects (Win & Lost)
    public static void playWinSound() {
        if (isSoundEffectsEnabled()) {
            playSound("sounds/win.wav");
        }
    }

    public static void playLostSound() {
        if (isSoundEffectsEnabled()) {
            playSound("sounds/lost.wav");
        }
    }

    private static void playSound(String soundFile) {
        try {
            File file = new File(soundFile);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //so
    private void addToggleBehavior(RoundedToggleButton btn1, RoundedToggleButton btn2) {
        btn1.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                btn1.setBackground(DARK_ORANGE);
                btn2.setSelected(false);
                btn2.setBackground(TOGGLE_BG);
            }
        });

        btn2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                btn2.setBackground(DARK_ORANGE);
                btn1.setSelected(false);
                btn1.setBackground(TOGGLE_BG);
            }
        });
    }
    
    /**
     * A custom JPanel that draws itself with rounded corners.
     */
    class RoundedPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private int cornerRadius;

        public RoundedPanel(int cornerRadius) {
            super(null); // We'll set a custom layout later
            this.cornerRadius = cornerRadius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            // Draw a round rectangle with the panel's background color
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * A custom JButton that draws itself with rounded corners.
     */
    class RoundedButton extends JButton {
        private static final long serialVersionUID = 1L;
        private int cornerRadius;

        public RoundedButton(String text, int cornerRadius) {
            super(text);
            this.cornerRadius = cornerRadius;
            setContentAreaFilled(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Fill background with a rounded rectangle
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

            super.paintComponent(g2);
            g2.dispose();
        }
    }

   
    
class RoundedToggleButton extends JToggleButton {
    private static final long serialVersionUID = 1L;
    private int cornerRadius;
    
    public RoundedToggleButton(String text, int cornerRadius) {
        super(text);
        this.cornerRadius = cornerRadius;
        setBackground(new Color(0x90, 0xEE, 0x90));
        setForeground(new Color(0x00, 0x64, 0x00));
        setFont(new Font("SansSerif", Font.BOLD, 25));
        setContentAreaFilled(false);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        super.paintComponent(g2);
        g2.dispose();
    }
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(Settings::new);
}
}

