package game;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;


public class ScorePage extends JFrame {
	 private static DefaultTableModel tableModel;
    private static final long serialVersionUID = 1L;
    private JTable scoreTable;
    

    public ScorePage() {
        setTitle("Score Board");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Get screen dimensions
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        // Create a layered pane
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(screenWidth, screenHeight));
        setContentPane(layeredPane);

        // Load and scale background image
        ImageIcon backgroundIcon = new ImageIcon("images/scoreimg.jpg");
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        backgroundIcon = new ImageIcon(backgroundImage);

        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, screenWidth, screenHeight);
        layeredPane.add(backgroundLabel, JLayeredPane.DEFAULT_LAYER);
        
        //profile
     // Profile Icon setup
        ImageIcon profileIcon = new ImageIcon("images/user.png"); 
        
     // Resize the icon (e.g., set to width = 50 and height = 50)
        Image profileImage = profileIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH); // Adjust the width and height as needed
        profileIcon = new ImageIcon(profileImage);  

        JLabel profileLabel = new JLabel(profileIcon);
        profileLabel.setBounds(30, 40, profileIcon.getIconWidth(), profileIcon.getIconHeight()); // Positioning icon
        
        // Profile text next to the icon
        JLabel profileText = new JLabel("Profile");
        profileText.setFont(new Font("SansSerif", Font.BOLD, 25));
        profileText.setForeground(Color.WHITE);
        profileText.setBounds(profileLabel.getX() + profileLabel.getWidth() + 20, 50, 100, 30); // Position text next to icon
        
        // Add icon and text to layeredPane
        layeredPane.add(profileLabel, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(profileText, JLayeredPane.PALETTE_LAYER);

        profileLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openProfilePage();
            }
        });

       // Score Panel setup
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(null);
        scorePanel.setBounds((screenWidth - 700) / 2, (screenHeight - 600) / 2, 700, 500);
        scorePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xFFD700), 3),
                BorderFactory.createEmptyBorder(15, 15, 50, 50)
        ));
        scorePanel.setBackground(new Color(255, 255, 250, 200));

        JLabel titleLabel = new JLabel("Score Board", JLabel.CENTER);
        titleLabel.setFont(loadNosiferFont(30));
        titleLabel.setForeground(new Color(0x2E8B00));
        titleLabel.setBounds(100, 10, 500, 50);
        titleLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        scorePanel.add(titleLabel);

        // Table setup
        String[] columnNames = {"Username", "Easy Score", "Medium Score", "High Score"};
        tableModel = new DefaultTableModel(columnNames, 0);
        scoreTable = new JTable(tableModel);
        scoreTable.setFont(new Font("SansSerif", Font.BOLD, 16));
        scoreTable.setRowHeight(30);
        scoreTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 18));
        scoreTable.getTableHeader().setBackground(new Color(0xFFD700));
        scoreTable.getTableHeader().setForeground(Color.BLACK);
        scoreTable.setGridColor(Color.BLACK);
        scoreTable.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(scoreTable);
        scrollPane.setBounds(50, 80, 600, 350);
        scorePanel.add(scrollPane);

        layeredPane.add(scorePanel, JLayeredPane.PALETTE_LAYER);

        updateScoreTable();
        setVisible(true);
    }
    

    public static void updateScoreTable() {
        String url = "jdbc:mysql://localhost:3306/bananagame";
        String user = "root";
        String password = "1234";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = con.prepareStatement("SELECT username, easy_score, medium_score, high_score FROM scores ORDER BY easy_score DESC, medium_score DESC, high_score DESC");
             ResultSet rs = stmt.executeQuery()) {

            tableModel.setRowCount(0);
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getString("username"),
                        rs.getInt("easy_score"),
                        rs.getInt("medium_score"),
                        rs.getInt("high_score")
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to load scores: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openProfilePage() {
        
        Profile profilePage = new Profile();
        profilePage.setVisible(true);
        this.setVisible(false);  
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
        SwingUtilities.invokeLater(ScorePage::new);
    }
}
