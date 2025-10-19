package game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Profile extends JFrame {
    private static final long serialVersionUID = 1L;
    private String username; 

    // Constructor to accept and display the username
    public Profile(String username) {
        this.username = username;}

    public Profile() {
        setTitle("Profile Page");
        setSize(400, 400); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        getContentPane().setBackground(Color.YELLOW); 
        setLayout(null); 
        
        // Load and resize the user icon
        ImageIcon profileIcon = new ImageIcon("images/user.png");
        Image profileImage = profileIcon.getImage();
        Image resizedImage = profileImage.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        profileIcon = new ImageIcon(resizedImage);

        // Create JLabel with resized icon and position it
        JLabel profileImageLabel = new JLabel(profileIcon);
        profileImageLabel.setBounds(150, 20, 100, 100); 
        add(profileImageLabel);

        // Create and position the user name label below the icon
        JLabel userNameLabel = new JLabel(username); 
        userNameLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        userNameLabel.setForeground(Color.WHITE); 
        userNameLabel.setBounds(150, 130, 100, 30);
        add(userNameLabel);
        
        // Create and position the "Update" button
        JButton updateButton = new JButton("Update");
        updateButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        updateButton.setBounds(50, 200, 120, 40);
        updateButton.setBackground(new Color(0xFFD700)); 
        add(updateButton);

        // Add action listener to open the Update page
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openUpdatePage(); 
            }
        });

        // Create and position the "Delete" button
        JButton deleteButton = new JButton("Delete");
        deleteButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        deleteButton.setBounds(230, 200, 120, 40);
        deleteButton.setBackground(new Color(0xFFD700)); 
        add(deleteButton);
        
        // Add action listener for delete button
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openDeletePage(); 
            }
        });

        // Create and position the "Back" button at the top-left with image
        ImageIcon backIcon = new ImageIcon("images/back_.png");
        JButton backButton = new JButton(backIcon);  
        backButton.setBounds(10, 10, 40, 40);
        backButton.setBackground(new Color(0xFFD700)); 
        backButton.setBorderPainted(false); 
        backButton.setFocusPainted(false); 
        add(backButton);
        
        // Add action listener for back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                goBackToScorePage(); 
            }
        });

        setVisible(true); // Display the Profile page
    }

    private void goBackToScorePage() {
        ScorePage scorePage = new ScorePage(); 
        scorePage.setVisible(true); 
        dispose(); 
    }

    private void openUpdatePage() {
        Update updatePage = new Update(); // Create an instance of Update.java
        updatePage.setVisible(true); // Show Update page
        dispose(); 
    }
    
    private void openDeletePage() {
        Delete deletePage = new Delete(); // Open the Delete account page
        deletePage.setVisible(true); 
        dispose(); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Profile::new);
    }
}
