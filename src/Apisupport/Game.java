package Apisupport;

import java.awt.image.BufferedImage;

/**
 * Represents a game instance for the banana game,
 * holding an image of the game and its corresponding solution.
 */
public class Game {
    BufferedImage image = null; 	
    int solution = -1;
    
    /**
     * Constructs a Game object with a specified image and solution.
     * 
     * @param image    The BufferedImage representing the game's image.
     * @param solution The numeric solution associated with the game.
     */
    public Game(BufferedImage image, int solution) {
        super();
        this.image = image;
        this.solution = solution;
    }
    
    /**
     * Returns the image associated with this game.
     * 
     * @return The BufferedImage of the game.
     */
    public BufferedImage getImage() {
        return image;
    }

    /**
     * Returns the solution for the game.
     * 
     * @return The game's solution as an integer.
     */
    public int getSolution() {
        return solution;
    }
}
