package Apisupport;

import java.awt.image.BufferedImage;

/**
 * The GameEngine class manages the interaction between the UI
 * and the API via the Server class. It holds the current Game
 * and provides methods to fetch a new one and validate answers.
 */
public class GameEngine {

    private Server server;       // For fetching games from the API
    private Game currentGame;    // The currently active game

    /**
     * Constructs a GameEngine and initializes the Server.
     */
    public GameEngine() {
        server = new Server();
    }

    /**
     * Fetches a new random game from the API using the Server,
     * stores it as the current game, and returns the game's image.
     *
     * @return The BufferedImage for the newly fetched game,
     *         or null if fetching failed.
     */
    public BufferedImage nextGame() {
        currentGame = server.getRandomGame();
        if (currentGame != null) {
            return currentGame.getImage();
        }
        return null;
    }

    /**
     * Returns the currently active Game object.
     *
     * @return The current Game, or null if none is loaded.
     */
    public Game getCurrentGame() {
        return currentGame;
    }

    /**
     * Checks if the given guess matches the solution of the current game.
     *
     * @param guess The user's guessed solution (integer).
     * @return True if the guess matches the current game's solution,
     *         false otherwise or if no current game is loaded.
     */
    public boolean checkSolution(int guess) {
        if (currentGame == null) {
            return false;
        }
        return guess == currentGame.getSolution();
    }
}

