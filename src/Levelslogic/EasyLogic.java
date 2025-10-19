package Levelslogic;


import javax.swing.JOptionPane;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import Apisupport.GameEngine;



public class EasyLogic {
    private GameEngine myGame;
    private int totalScore = 0;
    private int numGames = 5; // Number of games to play

    public EasyLogic() {
        myGame = new GameEngine();
        playGame();
    }

    private void playGame() {
        for (int i = 0; i < numGames; i++) {
            int numIncorrectAnswers = 0;
            boolean correct = false;

            // Load a new game
            myGame.nextGame();
            if (myGame.getCurrentGame() == null) {
                JOptionPane.showMessageDialog(null, "Error: Failed to load game.");
                return;
            }

            int correctAnswer = myGame.getCurrentGame().getSolution();

            while (!correct) {
                String input = JOptionPane.showInputDialog(null, 
                    "What is the value of the banana?", "Game Question", 
                    JOptionPane.QUESTION_MESSAGE);
                
                if (input == null) {
                    int confirmExit = JOptionPane.showConfirmDialog(null, 
                        "Are you sure you want to exit?", "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION);
                    if (confirmExit == JOptionPane.YES_OPTION) {
                        JOptionPane.showMessageDialog(null, "Game exited.");
                        return;
                    }
                    continue;
                }

                try {
                    int answer = Integer.parseInt(input);
                    if (answer == correctAnswer) {
                        correct = true;
                    } else {
                        numIncorrectAnswers++;
                        JOptionPane.showMessageDialog(null, "Incorrect! Try again.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.");
                }
            }

            int score = updateScore(numIncorrectAnswers);
            totalScore += score;
            JOptionPane.showMessageDialog(null, "Correct! You scored " + score + " points.");
        }

        JOptionPane.showMessageDialog(null, "Game Over! Total Score: " + totalScore);
    }

    private int updateScore(int numIncorrectAnswers) {
        return Math.max(0, 10 - (numIncorrectAnswers * 2));
    }

    public static void main(String[] args) {
        new EasyLogic();
    }
}
