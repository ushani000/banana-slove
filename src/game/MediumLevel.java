package game;

//import Apisupport.Game;
//import Apisupport.Game;
import Apisupport.GameEngine;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import javax.swing.border.EmptyBorder;
import game.ScorePage;


public class MediumLevel extends JFrame implements ActionListener {
	

    private static final long serialVersionUID = 1L;
    private JLabel[] scoreLabels = new JLabel[6];
	private JPanel[] scoreBoxes = new JPanel[6]; // Panels for background change effect
	private Timer blinkTimer;
	private boolean isRed = false; 
    private JPanel contentPane;
    private JLabel questArea;
    private JTextArea infoArea;
    private GameEngine myGame;
    private int currentGameIndex = 0;
    private int totalScore = 0;
    private int[] questionScores = new int[5];
    private int answerAttempts = 0;
    private Timer gameTimer;
    private Clip musicClip;
    private Clip winClip;
    private Clip lostClip;
    private int gameNumber;
    private int attemptNumber;
    private int timeLeft = 50; 
    
    private void updateGameInfo() {
        gameNumber = currentGameIndex + 1;  // Update instance variable
        attemptNumber = answerAttempts + 0; // Update instance variable
        infoArea.setText("Problem: " + gameNumber + "  |  Attempt: " + attemptNumber +
                         "  |  What is the value of the banana?  |  Score: " + totalScore + 
                         "  |  Time Left: " + timeLeft);
    }

    public MediumLevel() {
    	loadSounds();
        setTitle("Medium Level");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        contentPane = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image background = new ImageIcon("images/gamegui.jpg").getImage();
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(contentPane);

        myGame = new GameEngine();
        loadNextGame();

        if (Settings.isMusicEnabled()) {
            playMusic();
        }

        setVisible(true);
    }
//new
    private void loadNextGame() {
        if (currentGameIndex >= 5) {
        	updateGameInfo();
        	myGame.nextGame(); // Load the next game
            answerAttempts = 0; // Reset attempt number for the new game
            gameTimer.restart();
            endLevel();
            return;
        }

        contentPane.removeAll();
        contentPane.setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // Align to left
        topPanel.setOpaque(false); // Transparent background 

        // Back Button at Top Left
        ImageIcon backIcon = new ImageIcon("images/menuback1.jpg");
        JButton backButton = new JButton(backIcon);
        backButton.setPreferredSize(new Dimension(50, 50));
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);
        backButton.addActionListener(_ -> {
        	stopMusic(); 
            new MenuPage();
            dispose();
        });

        topPanel.add(backButton);
        contentPane.add(topPanel, BorderLayout.NORTH);
        
        JPanel overlayPanel = new JPanel(new GridBagLayout());
        overlayPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 40, 10, 10);
     
        gbc.gridx = 6;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(8, 8, 8, 8); // Increased left padding
        infoArea = new JTextArea(5, 50);
        infoArea.setBackground(new Color(10, 10, 10, 180));
        infoArea.setForeground(Color.WHITE);
        infoArea.setFont(new Font("SansSerif", Font.BOLD, 20));
        infoArea.setEditable(false);
        infoArea.setText("Problem:  Attempt:   What is the value of the banana?   Score: 0   Time Left: 40");
        overlayPanel.add(infoArea, gbc);
        
       // Question Image
        BufferedImage gameImage = myGame.nextGame();
        gbc.gridy = 1;
        gbc.gridx = 6;
        if (gameImage != null) {
            Image scaledImage = gameImage.getScaledInstance(700, 450, Image.SCALE_SMOOTH);
            questArea = new JLabel(new ImageIcon(scaledImage));
        } else {
            questArea = new JLabel("Failed to load image from API.");
        }
        questArea.setHorizontalAlignment(SwingConstants.CENTER);
        questArea.setHorizontalAlignment(SwingConstants.LEFT);
        overlayPanel.add(questArea, gbc);

        gbc.gridy = 2;
        JButton checkScoreButton = new JButton("Check Score");
        checkScoreButton.setBackground(Color.BLACK);
        checkScoreButton.setForeground(Color.WHITE);
        checkScoreButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        checkScoreButton.addActionListener(_ -> {
            new ScorePage();
            dispose();
        });
        overlayPanel.add(checkScoreButton, gbc);

        gbc.gridy = 3;
        JPanel buttonPanel = new JPanel(new GridLayout(2, 5, 10, 10)); // Increased Size
        buttonPanel.setOpaque(false);
        for (int j = 0; j < 10; j++) {
            JButton btn = new JButton(String.valueOf(j));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }
        overlayPanel.add(buttonPanel, gbc);

        contentPane.add(overlayPanel, BorderLayout.CENTER);
        addScoreImages();
     
        gameTimer = new Timer(1000, new ActionListener() {
            int timeLeft = 40;
            @Override
            public void actionPerformed(ActionEvent e) {
                timeLeft--;
                updateGameInfo(); // Update the time in the info area

                infoArea.setText("Problem: " + gameNumber + "  |  Attempt: " + attemptNumber +
                        "  |  What is the value of the banana?  |  Score: " + totalScore +
                        "  |  Time Left: " + timeLeft);
                if (timeLeft == 0) {
                    gameTimer.stop();
                    handleTimeout();
                }
            }
        });
        
        gameTimer.start();

        answerAttempts = 0;
        contentPane.revalidate();
        contentPane.repaint();
    }
    
    private void addScoreImages() {
        
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setOpaque(false);
        outerPanel.setBorder(new EmptyBorder(10, 0, 10, 20)); 

        
        JPanel scorePanel = new JPanel(new GridLayout(6, 2, 10, 10)); 
        scorePanel.setOpaque(false);

        int[] scores = {10, 8, 6, 4, 2, 0};
        String[] imageFiles = {"images/image10.png", "images/image8.png", "images/image6.png",
                "images/image4.png", "images/image2.png", "images/image0.png"};
        String[] attemptTexts = {"1st Attempt", "2nd Attempt", "3rd Attempt", 
                                 "4th Attempt", "5th Attempt", "You Lost"};

        for (int i = 0; i < 6; i++) {
            // Attempt Label (Left side)
            JLabel attemptLabel = new JLabel(attemptTexts[i]);
            attemptLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
            attemptLabel.setForeground(Color.BLACK);
            attemptLabel.setHorizontalAlignment(JLabel.RIGHT); 
            attemptLabel.setBorder(new EmptyBorder(10, 0, 10, 10)); 
            
         // **Apply white background for better visibility**
            attemptLabel.setOpaque(false);
            attemptLabel.setBackground(Color.WHITE);
            attemptLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1), 
                new EmptyBorder(5, 10, 5, 10) 
            ));

            // Score Box Panel (Right side)
            scoreBoxes[i] = new JPanel(new BorderLayout()); 
            scoreBoxes[i].setPreferredSize(new Dimension(130, 100));
            scoreBoxes[i].setBackground(Color.WHITE); 
            scoreBoxes[i].setBorder(BorderFactory.createLineBorder(Color.YELLOW, 4)); 

            // Load and scale the image
            ImageIcon icon = new ImageIcon(imageFiles[i]);
            Image scaledImage = icon.getImage().getScaledInstance(45, 50, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
            imageLabel.setHorizontalAlignment(JLabel.CENTER);

            // Create score label
            scoreLabels[i] = new JLabel(String.valueOf(scores[i]));
            scoreLabels[i].setFont(new Font("SansSerif", Font.BOLD, 35));
            scoreLabels[i].setForeground(Color.BLACK);
            scoreLabels[i].setHorizontalAlignment(JLabel.CENTER);

            // Add components to the panel
            scoreBoxes[i].add(imageLabel, BorderLayout.SOUTH);
            scoreBoxes[i].add(scoreLabels[i], BorderLayout.CENTER);

           
            scorePanel.add(attemptLabel); 
            scorePanel.add(scoreBoxes[i]); 
        }

        
        outerPanel.add(scorePanel, BorderLayout.NORTH);
        contentPane.add(outerPanel, BorderLayout.EAST);
        
        setVisible(true);
    }

	private void startBlinkEffect(int index, boolean isCorrect) {
		stopBlinkEffect();
	   
        Color blinkColor = isCorrect ? Color.GREEN : Color.RED;
	    isRed = true; 
	    
	    blinkTimer = new Timer(300, _ -> {
	        isRed = !isRed; 
	        scoreBoxes[index].setBackground(isRed ? blinkColor : Color.WHITE);
	    });

	    blinkTimer.start();
	}
	
	private void stopBlinkEffect() {
	    if (blinkTimer != null && blinkTimer.isRunning()) {
	        blinkTimer.stop();
	    }
	     
	    for (JPanel box : scoreBoxes) {
	        box.setBackground(Color.WHITE);
	   }
	}

	private void updateScoreLabels(boolean wasCorrect) {
		
	    for (int i = 0; i < 6; i++) {
	        scoreLabels[i].setForeground(Color.BLACK);
	        scoreBoxes[i].setBackground(Color.WHITE);
	    }

	    int blinkIndex = -1;
	    boolean isCorrect = wasCorrect; // Use the parameter to determine correctness

	    if (wasCorrect) {
	        switch (answerAttempts) {
	            case 1: blinkIndex = 0; break; 
	            case 2: blinkIndex = 1; break; 
	            case 3: blinkIndex = 2; break; 
	            case 4: blinkIndex = 3; break; 
	            case 5: blinkIndex = 4; break; 
	        }
	    } else {
	        blinkIndex = 5; 
	        isCorrect = false;
	    }

	    if (blinkIndex != -1) {
	        startBlinkEffect(blinkIndex, isCorrect);
	    }
	}
////	
	private void endLevel() {
	    if (gameTimer != null && gameTimer.isRunning()) {
	        gameTimer.stop();
	    }

	    StringBuilder scoreText = new StringBuilder("Level completed!\nQuestion Scores:\n");
	    for (int i = 0; i < 5; i++) {
	        scoreText.append("Question ").append(i + 1).append(": ").append(questionScores[i]).append("\n");
	    }
	    scoreText.append("Total Score: ").append(totalScore);

	    JOptionPane.showMessageDialog(this, scoreText.toString());

	    // Save score to database using DatabaseHelper
	    Scoredatabase.saveEasyScore(LoginPage.loggedInUser, totalScore);

	    // Refresh the Score Page table
	    ScorePage.updateScoreTable();

	    
	    new Exit();
	    dispose();
	}

////
    @Override
    public void actionPerformed(ActionEvent e) {
        answerAttempts++;
        updateGameInfo(); // Update attempt number in UI

        JButton button = (JButton) e.getSource();
        int answer = Integer.parseInt(button.getText());

        boolean correct = myGame.checkSolution(answer);
        //so
        if (correct) {
            playWinSound();
        } else {
            playLostSound();
        }
        //so
        if (correct || answerAttempts >= 5) {
            int correctAnswer = myGame.getCurrentGame().getSolution();
            infoArea.setText("Correct answer is: " + correctAnswer + ". Score: " + totalScore);
            
            questionScores[currentGameIndex] = correct ? calculateScore() : 0;
            totalScore += questionScores[currentGameIndex];

            updateScoreLabels(correct); // Pass correct/incorrect status
            currentGameIndex++;

            gameTimer.stop();
            
            Timer delayTimer = new Timer(5000, _ -> {
                stopBlinkEffect(); 
                loadNextGame();
            });
            delayTimer.setRepeats(false);
            delayTimer.start();
            
            
        }
    }

     private void handleTimeout() {
        if (myGame.getCurrentGame() != null) {
            int correctAnswer = myGame.getCurrentGame().getSolution();
            infoArea.setText("Time Over! Correct answer is: " + correctAnswer + ". Score: " + totalScore);
        } else {
            infoArea.setText("Time Over! No game loaded.");
        }
        
        questionScores[currentGameIndex] = 0;
        totalScore += questionScores[currentGameIndex];

        // Ensure scorebox 0 blinks red on timeout
        updateScoreLabels(false);
        
        currentGameIndex++;
        
        Timer delayTimer = new Timer(5000, _ -> loadNextGame()); 
        delayTimer.setRepeats(false); 
        delayTimer.start();
        
     }
    

    private int calculateScore() {
        switch (answerAttempts) {
            case 1: return 10;
            case 2: return 8;
            case 3: return 6;
            case 4: return 4;
            case 5: return 2;
            default: return 0;
        }
    }
    
    @Override
    public void dispose() {
        stopMusic(); 
        super.dispose();
    }
    private void playMusic() {
        if (Settings.isMusicEnabled()) {
            try {
                if (musicClip != null && musicClip.isRunning()) {
                    return;
                }
                File musicFile = new File("sounds/loop6.wav");
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
                musicClip = AudioSystem.getClip();
                musicClip.open(audioStream);
                musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
                ex.printStackTrace();
            }
        } else {
            stopMusic();
        }
    }

    private void stopMusic() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
            musicClip.close();
        }
    }
    
    private void loadSounds() {
        try {
            File winFile = new File("sounds/win.wav");
            AudioInputStream winStream = AudioSystem.getAudioInputStream(winFile);
            winClip = AudioSystem.getClip();
            winClip.open(winStream);
            
            File lostFile = new File("sounds/lost.wav");
            AudioInputStream lostStream = AudioSystem.getAudioInputStream(lostFile);
            lostClip = AudioSystem.getClip();
            lostClip.open(lostStream);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    
    private void playWinSound() {
        if (Settings.isSoundEffectsEnabled()) {
            if (winClip != null) {
                winClip.setFramePosition(0); 
                winClip.start();
            }
        }
    }
    
    private void playLostSound() {
        if (Settings.isSoundEffectsEnabled()) {
            if (lostClip != null) {
                lostClip.setFramePosition(0); 
                lostClip.start();
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MediumLevel::new);
    }
}



